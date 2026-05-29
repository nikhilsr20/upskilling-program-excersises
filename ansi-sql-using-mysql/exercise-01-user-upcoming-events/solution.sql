USE community_event_portal;

SET @target_user_id = 1;

SELECT
  u.full_name,
  e.title,
  e.city,
  e.start_date,
  e.end_date
FROM users AS u
JOIN registrations AS r ON r.user_id = u.user_id
JOIN events AS e ON e.event_id = r.event_id
WHERE u.user_id = @target_user_id
  AND e.status = 'upcoming'
  AND e.city = u.city
ORDER BY e.start_date;
