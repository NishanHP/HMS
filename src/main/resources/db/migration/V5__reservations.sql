CREATE TABLE reservations (
    id             UUID PRIMARY KEY        DEFAULT gen_random_uuid(),
    user_id        UUID           NOT NULL REFERENCES users (id),
    check_in       DATE           NOT NULL,
    check_out      DATE           NOT NULL,
    room_count     SMALLINT       NOT NULL CHECK ( room_count BETWEEN 1 AND 3),
    status         TEXT           NOT NULL CHECK (status IN (
        'HELD', 'PAYMENT_PENDING', 'CONFIRMED', 'CHECKED_IN', 'COMPLETED', 'EXPIRED',
        'PREEMPTED', 'CANCELLED', 'PAYMENT_FAILED', 'REFUNDED'
    )),
    priority_score INTEGER        not null DEFAULT 0,
    expires_at     TIMESTAMPTZ,
    price_snapshot JSONB          NOT NULL,
    total_amount   NUMERIC(12, 2) NOT NULL CHECK ( total_amount >= 0 ),
    currency       CHAR(3)        NOT NULL,
    version        BIGINT         NOT NULL DEFAULT 0,
    created_at     TIMESTAMPTZ    NOT NULL DEFAULT now(),
    updated_at     TIMESTAMPTZ    NOT NULL DEFAULT now(),

    CONSTRAINT chk_res_dates CHECK ( check_out > check_in ),
    CONSTRAINT chk_res_max_stay CHECK ( check_out - check_in <= 30 ),
    CONSTRAINT chk_res_expiry CHECK ( status NOT IN ('HELD', 'PAYMENT_PENDING') OR expires_at IS NOT NULL )

);

CREATE INDEX idx_rex_expiring ON reservations (expires_at)  WHERE status IN ('HELD', 'PAYMENT_PENDING');

CREATE INDEX idx_res_user ON reservations (user_id, created_at DESC);

CREATE UNIQUE INDEX uq_res_one_in_flight_per_user ON reservations (user_id) WHERE status IN ('HELD', 'PAYMENT_PENDING');
-- this is a partial unique index. it creates an index for user_id column that has status in held or payment pending
-- also it act as a constraint that ensures no user can hold 2 reservations in those status at once.
-- the reason for not using a constraint is that it applies for whole table, rather than specific columns