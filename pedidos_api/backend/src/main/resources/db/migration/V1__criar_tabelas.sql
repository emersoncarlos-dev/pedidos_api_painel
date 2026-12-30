CREATE TABLE IF NOT EXISTS comercios (
    id UUID PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL UNIQUE,
    telefone VARCHAR(255),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE IF NOT EXISTS produtos (
    id UUID PRIMARY KEY,
    comercio_id UUID NOT NULL REFERENCES comercios(id),
    nome VARCHAR(255) NOT NULL,
    descricao VARCHAR(255),
    preco NUMERIC(12,2) NOT NULL,
    disponivel BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE IF NOT EXISTS pedidos (
    id UUID PRIMARY KEY,
    comercio_id UUID NOT NULL REFERENCES comercios(id),
    nome_cliente VARCHAR(255) NOT NULL,
    telefone_cliente VARCHAR(255),
    status VARCHAR(255) NOT NULL,
    total NUMERIC(12,2) NOT NULL,
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE IF NOT EXISTS itens_pedido (
    id UUID PRIMARY KEY,
    pedido_id UUID NOT NULL REFERENCES pedidos(id),
    produto_id UUID NOT NULL REFERENCES produtos(id),
    quantidade INTEGER NOT NULL,
    preco_unitario NUMERIC(12,2) NOT NULL
);
