USE community_event_portal;

SELECT
  u.user_id,
  u.full_name,
  COUNT(DISTINCT r.event_id) AS events_attended,
  COUNT(DISTINCT f.feedback_id) AS feedbacks_submitted
FROM users AS u
LEFT JOIN registrations AS r ON r.user_id = u.user_id
LEFT JOIN feedback AS f ON f.user_id = u.user_id
GROUP BY u.user_id, u.full_name
ORDER BY events_attended DESC, feedbacks_submitted DESC;
