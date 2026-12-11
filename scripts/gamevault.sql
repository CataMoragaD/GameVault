DROP DATABASE IF EXISTS gamevault;
CREATE DATABASE gamevault CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE gamevault;

-- Catálogo de proveedores
CREATE TABLE proveedor (
    codigo_proveedor  VARCHAR(20)   NOT NULL,
    nombre_comercial  VARCHAR(100)  NOT NULL,
    telefono          CHAR(9)       NOT NULL,
    CONSTRAINT pk_proveedor PRIMARY KEY (codigo_proveedor),
    CONSTRAINT uq_proveedor_nombre UNIQUE (nombre_comercial),
    CONSTRAINT ck_proveedor_telefono CHECK (telefono REGEXP '^[0-9]{9}$')
);

-- Registros de videojuegos.
-- edicion y garantia se usan solo para VideojuegoNuevo;
-- condicion y caja_original se usan solo para VideojuegoUsado.
CREATE TABLE videojuego (
    codigo            VARCHAR(7)    NOT NULL,
    titulo            VARCHAR(120)  NOT NULL,
    plataforma        VARCHAR(30)   NOT NULL,
    genero            VARCHAR(40)   NOT NULL,
    precio_base       DOUBLE        NOT NULL,
    caratula          VARCHAR(150)  NULL,
    estado            VARCHAR(20)   NOT NULL DEFAULT 'Disponible',
    codigo_proveedor  VARCHAR(20)   NOT NULL,
    edicion           VARCHAR(30)   NULL,
    garantia          INT           NULL,
    condicion         VARCHAR(30)   NULL,
    caja_original     BOOLEAN       NULL,
    CONSTRAINT pk_videojuego PRIMARY KEY (codigo),
    CONSTRAINT fk_videojuego_proveedor FOREIGN KEY (codigo_proveedor) REFERENCES proveedor (codigo_proveedor),
    CONSTRAINT ck_videojuego_codigo CHECK (codigo REGEXP '^(NEW|USD)-[0-9]{3}$'),
    CONSTRAINT ck_videojuego_precio CHECK (precio_base BETWEEN 1000 AND 200000),
    CONSTRAINT ck_videojuego_garantia CHECK (garantia IS NULL OR garantia BETWEEN 1 AND 12)
);

-- Datos iniciales ficticios de proveedores
INSERT INTO proveedor (codigo_proveedor, nombre_comercial, telefono) VALUES ('PRV-001', 'Sony Interactive Chile', '912345678');
INSERT INTO proveedor (codigo_proveedor, nombre_comercial, telefono) VALUES ('PRV-002', 'Nintendo Latam Distribución', '987654321');
INSERT INTO proveedor (codigo_proveedor, nombre_comercial, telefono) VALUES ('PRV-003', 'Xbox Gaming Store', '955443322');
INSERT INTO proveedor (codigo_proveedor, nombre_comercial, telefono) VALUES ('PRV-004', 'RetroGames Mayorista', '966778899');

-- Datos iniciales de Consola
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-001', 'Need For Speed Unbound', 'PS5', 'Carreras', 79990, 'default.png', 'Disponible', 'PRV-001', 'Coleccionista', 12, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-002', 'Bayonetta 3', 'Nintendo Switch', 'Accion', 54900, 'default.png', 'Disponible', 'PRV-002', 'Estándar', 6, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-003', 'Age of Empires II', 'Xbox Series X', 'Estrategia', 17990, 'default.png', 'Reservado', 'PRV-003', 'Deluxe', 3, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-001', 'The Last of Us Part II', 'PS4', 'Aventura', 35000, 'default.png', 'Disponible', 'PRV-001', NULL, NULL, 'Excelente', TRUE);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-002', 'Team Fortress', 'Xbox One', 'Accion', 25000, 'default.png', 'Disponible', 'PRV-003', NULL, NULL, 'Buena', FALSE);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-004', 'Planet Zoo 2', 'PS4', 'Simulación', 54990, 'default.png', 'Disponible', 'PRV-001', 'Estándar', 6, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-003', 'EA Sports FC 26', 'PS5', 'Deportes', 32000, 'default.png', 'Disponible', 'PRV-001', NULL, NULL, 'Excelente', TRUE);

INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-005', 'The Legend of Zelda: Tears of the Kingdom', 'Nintendo Switch', 'Aventura', 64990, 'default.png', 'Disponible', 'PRV-002', 'Estándar', 6, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-006', 'Spider-Man 2', 'PS5', 'Accion', 69990, 'default.png', 'Disponible', 'PRV-001', 'Deluxe', 12, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-007', 'Halo Infinite', 'Xbox Series X', 'Accion', 49990, 'default.png', 'Disponible', 'PRV-003', 'Coleccionista', 12, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-008', 'Mario Kart 8 Deluxe', 'Nintendo Switch', 'Carreras', 59990, 'default.png', 'Reservado', 'PRV-002', 'Estándar', 6, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-009', 'God of War Ragnarök', 'PS5', 'Aventura', 64990, 'default.png', 'Disponible', 'PRV-001', 'Estándar', 6, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('NEW-010', 'Forza Horizon 5', 'Xbox Series X', 'Carreras', 52990, 'default.png', 'Disponible', 'PRV-003', 'Deluxe', 12, NULL, NULL);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-004', 'Red Dead Redemption 2', 'PS4', 'Aventura', 29990, 'default.png', 'Disponible', 'PRV-001', NULL, NULL, 'Excelente', TRUE);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-005', 'Super Mario Odyssey', 'Nintendo Switch', 'Aventura', 38000, 'default.png', 'Disponible', 'PRV-002', NULL, NULL, 'Buena', TRUE);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-006', 'Gears 5', 'Xbox One', 'Accion', 19990, 'default.png', 'Disponible', 'PRV-003', NULL, NULL, 'Buena', FALSE);
INSERT INTO videojuego (codigo, titulo, plataforma, genero, precio_base, caratula, estado, codigo_proveedor, edicion, garantia, condicion, caja_original) VALUES 
('USD-007', 'Ghost of Tsushima', 'PS4', 'Accion', 34990, 'default.png', 'Reservado', 'PRV-001', NULL, NULL, 'Excelente', TRUE);