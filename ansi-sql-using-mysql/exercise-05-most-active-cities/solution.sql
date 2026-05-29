USE community_event_portal;

SELECT
  u.city,
  COUNT(DISTINCT r.user_id) AS distinct_registered_users
FROM users AS u
JOIN registrations AS r ON r.user_id = u.user_id
GROUP BY u.city
ORDER BY distinct_registered_users DESC
LIMIT 5;
