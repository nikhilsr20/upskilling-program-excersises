USE community_event_portal;

SELECT
  u.user_id,
  u.full_name,
  u.email,
  u.city
FROM users AS u
WHERE NOT EXISTS (
  SELECT 1
  FROM registrations AS r
  WHERE r.user_id = u.user_id
    AND r.registration_date >= CURDATE() - INTERVAL 90 DAY
);
