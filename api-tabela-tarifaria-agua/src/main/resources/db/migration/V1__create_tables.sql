CREATE TABLE IF NOT EXISTS "tabelas_tarifarias" (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_inicio TIMESTAMP NOT NULL,
    data_fim TIMESTAMP NOT NULL,
    ativa BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS "categorias" (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipo VARCHAR(255) NOT NULL,
    id_tabela_tarifaria BIGINT NOT NULL,

    CONSTRAINT fk_tabela_tarifaria FOREIGN KEY (id_tabela_tarifaria) REFERENCES tabelas_tarifarias(id)
    ON DELETE CASCADE,

    CONSTRAINT uk_categoria_por_tabela UNIQUE (tipo, id_tabela_tarifaria)
);

CREATE TABLE IF NOT EXISTS "faixas_consumo" (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    faixa_inicio INT NOT NULL CHECK (faixa_inicio >= 0),
    faixa_fim INT NULL,
    valor DECIMAL(5,2) NOT NULL CHECK (valor >= 0),
    id_categoria BIGINT NOT NULL,

    CONSTRAINT fk_categoria FOREIGN KEY (id_categoria) REFERENCES categorias(id)
    ON DELETE CASCADE
);