USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  ROUND(AVG(TIMESTAMPDIFF(MINUTE, s.start_time, s.end_time)), 2) AS average_duration_minutes
FROM events AS e
JOIN sessions AS s ON s.event_id = e.event_id
GROUP BY e.event_id, e.title
ORDER BY e.event_id;
