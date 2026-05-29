USE community_event_portal;

SELECT
  u.full_name,
  u.email,
  e.title AS event_name,
  f.rating,
  f.comments,
  f.feedback_date
FROM feedback AS f
JOIN users AS u ON u.user_id = f.user_id
JOIN events AS e ON e.event_id = f.event_id
WHERE f.rating < 3
ORDER BY f.feedback_date DESC;
