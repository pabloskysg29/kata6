CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    gender TEXT NOT NULL,
    age INTEGER NOT NULL CHECK (age >= 0)
);

INSERT OR REPLACE INTO users VALUES
       (1, 'Alba', 'female', 26),
       (2, 'Bruno', 'male', 26),
       (3, 'Carla', 'female', 26),
       (4, 'Diego', 'male', 26);