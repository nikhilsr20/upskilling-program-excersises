USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  COUNT(s.session_id) AS session_count
FROM events AS e
LEFT JOIN sessions AS s ON s.event_id = e.event_id
WHERE e.status = 'upcoming'
GROUP BY e.event_id, e.title
ORDER BY e.start_date;
