ALTER TABLE repaircaseevents
    ADD COLUMN spare_part_changes JSONB NOT NULL DEFAULT '[]'::jsonb;