CREATE DATABASE ValExpressDB;
GO
USE ValExpressDB;
GO
CREATE TABLE envio (id INT IDENTITY PRIMARY KEY,
codigo VARCHAR(30) NOT NULL UNIQUE,
remitente VARCHAR(100) NOT NULL,
destinatario VARCHAR(100) NOT NULL,
documento VARCHAR(20) NOT NULL,
telefono VARCHAR(20) NULL,
peso DECIMAL(10,2) NOT NULL,
tipoServicio VARCHAR(30) NOT NULL,
departamento VARCHAR(60) NOT NULL,
provincia VARCHAR(60) NOT NULL,
distrito VARCHAR(60) NOT NULL,
direccion VARCHAR(200) NOT NULL,
estadoEnvio VARCHAR(20) NOT NULL,
fechaRegistro DATETIME2 NOT NULL DEFAULT SYSDATETIME(), activo BIT NOT NULL DEFAULT 1, CHECK(peso>0), CHECK(estadoEnvio IN ('Pendiente','En tránsito','Entregado','Cancelado')), CHECK(documento NOT LIKE '%[^0-9]%' AND LEN(documento) BETWEEN 8 AND 12));
CREATE TABLE seguimiento(id INT IDENTITY PRIMARY KEY, envio_id INT NOT NULL REFERENCES envio(id), detalle VARCHAR(200) NOT NULL, fecha DATETIME2 DEFAULT SYSDATETIME());
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0001',N'Remitente 1',N'Destinatario 1',N'10000001',N'987654001',N'1.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 1',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0002',N'Remitente 2',N'Destinatario 2',N'10000002',N'987654002',N'2.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 2',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0003',N'Remitente 3',N'Destinatario 3',N'10000003',N'987654003',N'3.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 3',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0004',N'Remitente 4',N'Destinatario 4',N'10000004',N'987654004',N'4.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 4',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0005',N'Remitente 5',N'Destinatario 5',N'10000005',N'987654005',N'5.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 5',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0006',N'Remitente 6',N'Destinatario 6',N'10000006',N'987654006',N'6.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 6',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0007',N'Remitente 7',N'Destinatario 7',N'10000007',N'987654007',N'7.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 7',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0008',N'Remitente 8',N'Destinatario 8',N'10000008',N'987654008',N'8.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 8',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0009',N'Remitente 9',N'Destinatario 9',N'10000009',N'987654009',N'9.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 9',N'Pendiente');
INSERT INTO envio (codigo,remitente,destinatario,documento,telefono,peso,tipoServicio,departamento,provincia,distrito,direccion,estadoEnvio) VALUES (N'VE0010',N'Remitente 10',N'Destinatario 10',N'10000010',N'987654010',N'10.5',N'Normal',N'Lima',N'Cañete',N'Imperial',N'Av. Principal 10',N'Pendiente');
INSERT INTO seguimiento(envio_id,detalle) SELECT id,'Registrado' FROM envio;
GO
CREATE VIEW vw_seguimiento AS SELECT e.codigo,e.destinatario,e.estadoEnvio,s.detalle,s.fecha FROM envio e JOIN seguimiento s ON e.id=s.envio_id;
GO
