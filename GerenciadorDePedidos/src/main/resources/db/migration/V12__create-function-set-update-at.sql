CREATE OR REPLACE FUNCTION set_update_at()
RETURNS TRIGGER AS $$
    BEGIN
        new.idempotency_key.updated_at = current_timestamp;
        RETURN new;
    END;
    $$LANGUAGE plpgsql