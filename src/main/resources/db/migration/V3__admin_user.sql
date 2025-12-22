INSERT INTO t_user_permissions (user_id, permissions_id)
SELECT u.user_id, p.permission_id
FROM users u, t_permission p
WHERE u.username = 'admin'
  AND p.t_name = 'ROLE_ADMIN';