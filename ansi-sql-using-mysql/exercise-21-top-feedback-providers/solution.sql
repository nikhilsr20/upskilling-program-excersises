USE community_event_portal;

SELECT
  u.user_id,
  u.full_name,
  COUNT(f.feedback_id) AS feedback_count
FROM users AS u
JOIN feedback AS f ON f.user_id = u.user_id
GROUP BY u.user_id, u.full_name
ORDER BY feedback_count DESC
LIMIT 5;
