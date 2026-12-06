CREATE TABLE analyses (
    id UUID PRIMARY KEY,
    cv_text TEXT NOT NULL,
    job_description TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT chk_cv_text_length CHECK (char_length(cv_text) BETWEEN 1 AND 30000),
    CONSTRAINT chk_job_description_length CHECK (char_length(job_description) BETWEEN 1 AND 30000)
);