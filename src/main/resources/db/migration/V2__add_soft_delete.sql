ALTER TABLE feature_requests ADD COLUMN deleted BOOLEAN NOT NULL DEFAULT FALSE;
ALTER TABLE feature_requests ADD COLUMN deleted_at TIMESTAMP;
ALTER TABLE feature_requests ADD COLUMN deleted_by VARCHAR(255);

ALTER TABLE feature_requests DROP COLUMN IF EXISTS vote_count;
ALTER TABLE feature_requests DROP COLUMN IF EXISTS voted_by_current_user;