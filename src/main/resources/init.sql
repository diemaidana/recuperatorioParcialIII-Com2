CREATE TABLE IF NOT EXISTS premios (
                                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                       nombre_premio VARCHAR(255) NOT NULL,
    puntos_base INT NOT NULL CHECK (puntos_base >= 0),
    stock_unidades INT NOT NULL CHECK (stock_unidades >= 0)
    );

-- Limpieza para asegurar entorno de pruebas controlado
-- TRUNCATE TABLE premios;

-- CATEGORÍA: TECNOLOGÍA Y GADGETS (Puntos altos y stock controlado)
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Auriculares Inalámbricos Bluetooth JBL', 5000, 15);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Smartwatch Deportivo FitBand v4', 8000, 8);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Teclado Mecánico RGB Gamer', 6500, 12);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Mouse Óptico Ergonómico Inalámbrico', 3000, 25);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Parlante Portátil WaterProof 10W', 5500, 0); -- SIN STOCK (Para testear fallos)
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cargador Portátil PowerBank 20000mAh', 4000, 20);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Pendrive Kingstone 128GB USB 3.2', 1500, 50);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Disco Sólido Externo SSD 480GB', 12000, 5);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Tablet Android 10 Pulgadas HD', 25000, 3);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Soporte Articulado para Monitor', 4500, 14);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Hub USB-C 7 en 1 Aluminio', 3500, 18);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Lampara de Escritorio LED Inteligente', 4800, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cámara Web Full HD 1080p con Micrófono', 7000, 10);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Repetidor Wi-Fi Extensor de Rango', 2800, 22);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Auriculares In-Ear Básicos con Cable', 800, 100);

-- CATEGORÍA: CAFETERÍA Y GASTRONOMÍA (Puntos bajos/medios, alta rotación)
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cafetera de Filtro Eléctrica Atma', 9000, 6);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Pava Eléctrica con Corte Mate Corte Automático', 7500, 11);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Molinillo de Café Eléctrico de Acero', 5200, 15);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Espumador de Leche Manual a Pilas', 1200, 40);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Taza Térmica de Acero Inoxidable 400ml', 2500, 30);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Set de 2 Vasos de Vidrio Doble Fondo', 3200, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cafetera Express Embolo Premium', 4500, 14);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Balanza Digital de Cocina de Alta Precisión', 1800, 35);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Mate de Acero Térmico con Bombilla', 3800, 25);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Termo de Acero Inoxidable Tipo Stanley 1L', 15000, 4);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Set de Cuchillos de Cocina Asado x6', 6000, 9);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Tabla de Asado de Madera de Algarrobo', 4200, 16);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Sacacorchos Eléctrico Recargable', 3100, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Tostadora Eléctrica para 2 Rebanadas', 6800, 8);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Sanduchera Eléctrica con Placas Antiadherentes', 7200, 7);

-- CATEGORÍA: HOGAR, DECO Y BIENESTAR
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Almohada Inteligente Viscoelástica', 4500, 20);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Difusor de Aromas Ultrasónico LED', 3500, 15);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Set de Aceites Esenciales Puros x3', 1500, 45);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Manta Polar Soft Cobija Matrimonial', 5800, 12);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Organizador de Escritorio de Bambú', 2200, 25);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Botella Deportiva de Vidrio con Funda', 1900, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Lámpara de Sal del Himalaya Base Madera', 5000, 10);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Set de Herramientas Básico 12 Piezas', 8500, 6);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Llavero de Cuero Legitimo Premium', 600, 60);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Paraguas Reforzado Automático Antiviento', 2900, 18);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Espejo de Maquillaje con Luz LED', 4100, 13);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Organizador de Zapatos Colgante', 2400, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Caja Organizadora Plástica Mediana', 1100, 40);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Portarretratos Múltiple de Pared', 1700, 33);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Perchero de Madera de Pared 4 Ganchos', 2000, 21);

-- CATEGORÍA: VOUCHERS Y EXPERIENCIAS (Digitales, stock alto o ilimitado, puntos fijos)
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Voucher Regalo Gastronómico Paseo Aldrey', 10000, 50);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Código de Descuento Combustible Axion $5000', 6000, 100);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Entrada de Cine 2D Cinema Center MDP', 2000, 150);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Combo Cine 2D Grande (Popcorn + Gaseosa)', 1800, 120);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Tarjeta de Regalo Bricco Cafetería Especialidad', 3500, 40);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Suscripción Mensual Plataforma Streaming Premium', 4000, 0); -- SIN STOCK temporal
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Voucher Heladería Artesanal Lucciano 1KG', 5000, 35);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cupón Descuento Librería Cúspide $3000', 4000, 60);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Pase Diario Gimnasio Completo Fitness', 1500, 80);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Voucher Desayuno Completo Confitería Boston', 3000, 25);

-- CATEGORÍA: ENTRETENIMIENTO, JUEGOS Y LIBROS
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Juego de Mesa Carrera de Mente Clásico', 9500, 5);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Juego de Cartas UNO Original Mattel', 1200, 50);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Rompecabezas 1000 Piezas Paisajes Argentinos', 4800, 14);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Libro Best Seller Ficción Literatura Actual', 5500, 20);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Agenda Diaria Cuero Ecológico Anotadora', 2500, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Set de Marcadores de Color Dibujo x24', 3200, 16);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cuaderno Universitario Hojas Rayadas A4', 900, 80);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cartuchera Desplegable Gran Capacidad', 1600, 30);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Juego de Dados General Premium con Vaso', 2100, 22);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Novela Gráfica / Comic Edición Coleccionista', 7500, 0); -- SIN STOCK

-- CATEGORÍA: VIAJES, OUTDOOR Y ACCESORIOS DEPORTIVOS
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Mochila Urbana Porta Notebook Impermeable', 8500, 15);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cinta Elástica de Suspensión Tipo TRX', 4000, 12);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Colchoneta Yoga Mat 6mm Alta Densidad', 3300, 25);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Set de 3 Bandas Elásticas de Látex Circulares', 1400, 40);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Gorra Deportiva Ajustable Running', 2200, 19);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Riñonera Deportiva Impermeable Elastizada', 1800, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Lentes de Sol Deportivos Filtro UV400', 6500, 8);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Linterna de Mano LED de Alta Potencia Recargable', 3000, 14);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Navaja Suiza Multiuso 11 Funciones', 7800, 6);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Almohadilla de Viaje Inflable de Cuello', 1300, 35);

-- CATEGORÍA ACCESORIOS ADICIONALES Y MIXTOS (Completando el lote de testeo)
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Mousepad Gamer Antideslizante Extragrande', 2600, 17);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Protector de Cable Diseños Animados x4', 400, 120);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Luz LED USB Flexible para Teclado', 700, 90);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Soporte de Celular para Mesa Madera', 1100, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Mini Ventilador de Escritorio USB', 2900, 11);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Aro de Luz LED 26cm con Trípode Mesa', 4500, 9);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Pilas Recargables AA x4 Energizer', 3800, 14);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cargador de Pilas Inteligente USB', 4200, 7);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Bolsa Ecológica de Compra Reutilizable Reforzada', 300, 200);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Monedero Billetera de Silicona Infantil', 800, 45);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Organizador de Cables de Viaje Bolso', 2300, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Candado de Combinación Numérica Maleta', 1600, 28);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Tag Identificador de Equipaje Viaje x2', 500, 70);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Esponja de Maquillaje Blender con Soporte', 900, 55);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Cepillo de Pelo Térmico Modelador', 6200, 6);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Masajeador de Cuello Rodillos Manual', 1700, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Estuche Rígido para Gafas Anteojos', 1500, 32);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Ganchos Broches para Cerrar Bolsas Alimentos x10', 600, 110);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Pelota de Goma Antiestrés Ejercitadora Mano', 500, 85);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Pastillero Diario Organizador Semanal', 1000, 40);

-- PREMIUM ITEMS (Puntos muy altos, stock mínimo)
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Consola Retro Mini Portable 400 Juegos', 18000, 3);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Proyector Portátil Home Theater LED', 35000, 2);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Silla de Escritorio Oficina Ergonómica Premium', 45000, 0); -- SIN STOCK
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Sistema de Audio Soundbar Inalámbrico TV', 28000, 4);
INSERT INTO premios (nombre_premio, puntos_base, stock_unidades) VALUES ('Smart TV 32 Pulgadas HD Sistema Operativo Integrado', 60000, 1);