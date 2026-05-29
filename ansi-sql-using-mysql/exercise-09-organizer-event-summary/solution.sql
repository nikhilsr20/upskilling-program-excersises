USE community_event_portal;

SELECT
  u.user_id AS organizer_id,
  u.full_name AS organizer_name,
  COUNT(e.event_id) AS total_events_created,
  SUM(CASE WHEN e.status = 'upcoming' THEN 1 ELSE 0 END) AS upcoming_events,
  SUM(CASE WHEN e.status = 'completed' THEN 1 ELSE 0 END) AS completed_events,
  SUM(CASE WHEN e.status = 'cancelled' THEN 1 ELSE 0 END) AS cancelled_events
FROM users AS u
LEFT JOIN events AS e ON e.organizer_id = u.user_id
GROUP BY u.user_id, u.full_name
HAVING COUNT(e.event_id) > 0
ORDER BY total_events_created DESC;
