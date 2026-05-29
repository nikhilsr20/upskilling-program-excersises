USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  e.status
FROM events AS e
LEFT JOIN resources AS r ON r.event_id = e.event_id
WHERE r.resource_id IS NULL
ORDER BY e.event_id;
