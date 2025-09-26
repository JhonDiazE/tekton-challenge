CREATE TABLE call_history (
  id VARCHAR(255) PRIMARY KEY,
  timestamp TIMESTAMP(6) WITH TIME ZONE NOT NULL,
  endpoint VARCHAR(255),
  request_payload TEXT,
  response_payload TEXT,
  success BOOLEAN NOT NULL
);
