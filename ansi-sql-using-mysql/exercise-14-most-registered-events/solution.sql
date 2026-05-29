USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  COUNT(r.registration_id) AS total_registrations
FROM events AS e
LEFT JOIN registrations AS r ON r.event_id = e.event_id
GROUP BY e.event_id, e.title
ORDER BY total_registrations DESC
LIMIT 3;
