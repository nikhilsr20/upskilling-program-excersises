USE community_event_portal;

SELECT
  speaker_name,
  COUNT(session_id) AS session_count,
  COUNT(DISTINCT event_id) AS event_count
FROM sessions
GROUP BY speaker_name
HAVING COUNT(session_id) > 1
ORDER BY session_count DESC;
