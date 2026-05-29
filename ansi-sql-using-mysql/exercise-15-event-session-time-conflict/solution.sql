USE community_event_portal;

SELECT
  e.title AS event_name,
  s1.session_id AS first_session_id,
  s1.title AS first_session_title,
  s1.start_time AS first_start_time,
  s1.end_time AS first_end_time,
  s2.session_id AS second_session_id,
  s2.title AS second_session_title,
  s2.start_time AS second_start_time,
  s2.end_time AS second_end_time
FROM sessions AS s1
JOIN sessions AS s2
  ON s1.event_id = s2.event_id
  AND s1.session_id < s2.session_id
  AND s1.start_time < s2.end_time
  AND s2.start_time < s1.end_time
JOIN events AS e ON e.event_id = s1.event_id
ORDER BY e.title, s1.start_time;
