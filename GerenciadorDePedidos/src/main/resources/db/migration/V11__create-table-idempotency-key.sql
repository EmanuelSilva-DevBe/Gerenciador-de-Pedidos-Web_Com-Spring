CREATE TABLE idempotency_key (
                                 idem_key      VARCHAR(128) PRIMARY KEY,
                                 status        status_idempotency NOT NULL DEFAULT 'IN_PROGRESS',
                                 request_hash  CHAR(64) NULL,
                                 response_json jsonb NULL,
                                 created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                 updated_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP

);