-- Inserción de usuarios con contraseñas bcrypt (ejemplos, reemplaza por tus hashes reales)
INSERT INTO usuario (id_usuario, username, password, rol, enabled) VALUES
                                                                       (1, 'admin', '123456', 'ADMIN', true),
                                                                       (2, 'mozo', '123456', 'MOZO', true),
                                                                       (3, 'cajero', '123456', 'CAJERO', true),
                                                                       (4, 'cocinero', '123456', 'COCINERO', true);

-- Inserción de mesas
INSERT INTO mesa (numero, capacidad, estado) VALUES
                                                 (1, 4, 'disponible'),
                                                 (2, 6, 'disponible');


INSERT INTO cliente (dni, nombres, apellidos, telefono, correo, activo) VALUES
    ('12345678', 'Juan', 'Perez', '999111222', 'juan@mail.com', true);


INSERT INTO plato (nombre, tipo, precio, descripcion, activo) VALUES
    ('Lomo Saltado', 'fondo', 35.00, 'Delicioso', true);

INSERT INTO insumo (nombre, unidad_medida, stock, stock_minimo, precio_compra, activo) VALUES
    ('Carne', 'kg', 10, 2, 20.0, true);
