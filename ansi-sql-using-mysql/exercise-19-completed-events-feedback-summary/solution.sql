USE community_event_portal;

SELECT
  e.event_id,
  e.title,
  COUNT(DISTINCT r.registration_id) AS total_registrations,
  ROUND(AVG(f.rating), 2) AS average_feedback_rating
FROM events AS e
LEFT JOIN registrations AS r ON r.event_id = e.event_id
LEFT JOIN feedback AS f ON f.event_id = e.event_id
WHERE e.status = 'completed'
GROUP BY e.event_id, e.title;
