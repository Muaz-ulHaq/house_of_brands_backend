CREATE TABLE products (
    product_id    serial         NOT NULL PRIMARY KEY,
    product_name  varchar        NOT NULL,
    brand_name    varchar        NOT NULL,
    image_url     varchar,
    current_price int,
    is_available  boolean        NOT NULL DEFAULT TRUE,
    row_creation  timestamptz(0) NOT NULL DEFAULT NOW(),
    last_updated  timestamptz(0)
);

CREATE TABLE products_event_log (
    event_id      serial         NOT NULL PRIMARY KEY,
    event_time    timestamptz(0) NOT NULL DEFAULT NOW(),
    event_type    varchar(1)     NOT NULL,
    product_id    varchar,
    product_name  varchar,
    brand_name    varchar,
    image_url     varchar,
    current_price int,
    is_available  boolean
);

CREATE FUNCTION product_insert_update_function() RETURNS TRIGGER
AS
$$
BEGIN
    IF (tg_op = 'INSERT') THEN
        INSERT INTO products_event_log (event_type, product_id, product_name, brand_name, image_url, current_price,
                                        is_available)
        SELECT 'I',
               new.product_id,
               new.product_name,
               new.brand_name,
               new.image_url,
               new.current_price,
               new.is_available;
    END IF;

    IF (tg_op = 'UPDATE') THEN
        INSERT INTO products_event_log (event_type, product_id, product_name, brand_name, image_url, current_price,
                                        is_available)
        SELECT 'U',
               old.product_id,
               old.product_name,
               old.brand_name,
               old.image_url,
               old.current_price,
               old.is_available;
    END IF;

    IF (tg_op = 'DELETE') THEN
        INSERT INTO products_event_log (event_type, product_id, product_name, brand_name, image_url, current_price,
                                        is_available)
        SELECT 'D',
               old.product_id,
               old.product_name,
               old.brand_name,
               old.image_url,
               old.current_price,
               old.is_available;
        RETURN old;
    END IF;

    RETURN new;

END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER product_insert_update_trigger
    AFTER INSERT OR UPDATE OR DELETE
    ON products
EXECUTE PROCEDURE product_insert_update_function();