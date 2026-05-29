USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  COUNT(s.session_id) AS peak_hour_session_count
FROM events AS e
LEFT JOIN sessions AS s
  ON s.event_id = e.event_id
  AND TIME(s.start_time) >= '10:00:00'
  AND TIME(s.start_time) < '12:00:00'
GROUP BY e.event_id, e.title
ORDER BY peak_hour_session_count DESC;
