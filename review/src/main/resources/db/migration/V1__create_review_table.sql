CREATE TABLE IF NOT EXISTS reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'ID único de la reseña',
    user_id BIGINT NOT NULL COMMENT 'ID del usuario que crea la reseña',
    destination_id BIGINT NOT NULL COMMENT 'ID del destino al que pertenece la reseña',
    rating INT NOT NULL COMMENT 'Calificación del 1 al 5',
    comment TEXT COMMENT 'Comentario sobre el lugar',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de creación',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Fecha de última actualización',
    
    INDEX idx_user_id (user_id),
    INDEX idx_destination_id (destination_id),
    INDEX idx_created_at (created_at),
    
    CONSTRAINT chk_rating CHECK (rating BETWEEN 1 AND 5)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Tabla de reseñas de usuarios';


CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY COMMENT 'ID del usuario (igual que en Login Service)',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT 'Nombre de usuario',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'Correo electrónico',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de registro en caché',
    
    INDEX idx_username (username),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Caché local de usuarios';


CREATE TABLE IF NOT EXISTS destinations (
    id BIGINT PRIMARY KEY COMMENT 'ID del destino (igual que en Destination Service)',
    name VARCHAR(100) NOT NULL COMMENT 'Nombre del destino',
    location VARCHAR(100) NOT NULL COMMENT 'Ubicación del destino',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de registro en caché',
    
    INDEX idx_name (name),
    INDEX idx_location (location)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Caché local de destinos';

