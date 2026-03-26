ALTER TABLE cars ADD COLUMN person_id BIGINT;
ALTER TABLE cars ADD CONSTRAINT fk_person
FOREIGN KEY (person_id)
REFERENCES persons(id);
