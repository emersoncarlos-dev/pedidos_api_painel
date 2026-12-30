CREATE TABLE donos (
    id UUID PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    senha_hash VARCHAR(100) NOT NULL,
    comercio_id UUID NOT NULL UNIQUE REFERENCES comercios(id)
);
-- No Supabase, impede a leitura desta tabela pela API pública dele
ALTER TABLE donos ENABLE ROW LEVEL SECURITY;
