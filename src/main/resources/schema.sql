CREATE TABLE IF NOT EXISTS users (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     username VARCHAR(50) UNIQUE,
                                     email VARCHAR(100),
                                     password VARCHAR(200),        -- BCrypt 加密后存储，OAuth2 用户可为空
                                     provider VARCHAR(20),         -- 登录方式: local, github
                                     provider_id VARCHAR(100),     -- OAuth2 返回的唯一 ID
                                     avatar_url VARCHAR(255),
                                     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS messages (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        sender_id BIGINT NOT NULL,
                                        receiver_id BIGINT,           -- NULL 表示群聊消息
                                        room_id VARCHAR(50),          -- 群聊房间 ID
                                        content TEXT NOT NULL,
                                        message_type VARCHAR(20) DEFAULT 'TEXT',  -- TEXT, IMAGE, FILE
                                        is_read BOOLEAN DEFAULT FALSE,
                                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);