USE community_event_portal;

SELECT
  e.city,
  ROUND(AVG(f.rating), 2) AS average_rating
FROM events AS e
JOIN feedback AS f ON f.event_id = e.event_id
GROUP BY e.city
ORDER BY average_rating DESC;
