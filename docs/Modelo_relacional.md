# Modelo relacional GameVault

El diagrama representa el esquema real del script `scripts/gamevault.sql`.

- PROVEEDOR: clave primaria codigo_proveedor; nombre_comercial es único.
- VIDEOJUEGO: clave primaria codigo; codigo_proveedor es clave foránea obligatoria.
- Un proveedor puede suministrar cero o muchos videojuegos; cada videojuego tiene exactamente un proveedor.
- La herencia se representa en una sola tabla: NEW identifica juegos nuevos (edición y garantía); USD identifica usados (condición y caja original).

Normalización: los atributos son atómicos (1FN); las claves primarias son simples, sin dependencias parciales (2FN); los datos del proveedor se guardan aparte y no se duplican en videojuego (3FN, bajo las dependencias del caso modelado). Los atributos opcionales representan los dos subtipos, no tablas adicionales.
