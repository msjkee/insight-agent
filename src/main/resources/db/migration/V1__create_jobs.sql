CREATE TABLE jobs (
    id UUID PRIMARY KEY,
    youtube_url TEXT NOT NULL,
    status VARCHAR(20) NOT NULL,
    result_text TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);