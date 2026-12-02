CREATE TRIGGER trg_set_update_at
    BEFORE UPDATE ON idempotency_key
    FOR EACH ROW
    EXECUTE FUNCTION set_update_at();