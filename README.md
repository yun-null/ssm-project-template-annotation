# 项目数据库文档

本文档整理了项目所需数据库、表结构、字段说明及初始化数据，便于开发与维护。

---

## 1. 数据库初始化

```sql
-- 创建数据库（存在则忽略）
CREATE DATABASE IF NOT EXISTS test 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_general_ci;

-- 切换到数据库
USE test;


CREATE TABLE IF NOT EXISTS user (
    id INT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    email VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COMMENT='用户表';


INSERT INTO user (username, password, email) VALUES
('zhangsan', '123456', 'zhangsan@example.com'),
('lisi', 'abcdef', 'lisi@example.com');