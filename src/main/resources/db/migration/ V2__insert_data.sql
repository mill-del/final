INSERT INTO t_permission (t_name)
VALUES
    ('ROLE_ADMIN'),
    ('ROLE_USER');

INSERT INTO journalists (first_name, last_name) VALUES
                                                    ('Malika', 'Adeeva'),
                                                    ('Zhaniya', 'Abuova');

INSERT INTO users (username, email, password) VALUES
                                                  ('admin', 'admin@example.com', '$2a$12$exampleHashedPasswordAdmin'),
                                                  ('reader', 'reader@example.com', '$2a$12$exampleHashedPasswordReader');

INSERT INTO t_user_permissions (user_id, permissions_id)
SELECT u.user_id, p.permission_id
FROM users u, t_permission p
WHERE u.username IN ('admin_journ', 'journalist1', 'journalist2')
  AND p.t_name IN ('ROLE_JOURNALIST', 'ROLE_USER');

INSERT INTO t_user_permissions (user_id, permissions_id)
SELECT u.user_id, p.permission_id
FROM users u, t_permission p
WHERE u.username IN ('simple_user', 'reader')
  AND p.t_name = 'ROLE_USER';


INSERT INTO posts (title, content, journalist_id) VALUES
                                                      ('Первая новость дня', 'Сегодня произошло важное событие в мире технологий...', 1),
                                                      ('Интервью с экспертом', 'Мы поговорили с ведущим специалистом в области ИИ...', 1),
                                                      ('Спорт: итоги матча', 'Наша команда одержала уверенную победу со счётом 3:1', 2);