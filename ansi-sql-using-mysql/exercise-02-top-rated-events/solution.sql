USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  ROUND(AVG(f.rating), 2) AS average_rating,
  COUNT(f.feedback_id) AS feedback_count
FROM events AS e
JOIN feedback AS f ON f.event_id = e.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(f.feedback_id) >= 10
ORDER BY average_rating DESC;
