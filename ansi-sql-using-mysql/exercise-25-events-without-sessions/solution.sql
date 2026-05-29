USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  e.status
FROM events AS e
LEFT JOIN sessions AS s ON s.event_id = e.event_id
WHERE s.session_id IS NULL
ORDER BY e.event_id;
