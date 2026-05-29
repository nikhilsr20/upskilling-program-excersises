USE community_event_portal;

SELECT
  DATE_FORMAT(registration_date, '%Y-%m') AS registration_month,
  COUNT(*) AS registration_count
FROM registrations
WHERE registration_date >= DATE_SUB(CURDATE(), INTERVAL 12 MONTH)
GROUP BY DATE_FORMAT(registration_date, '%Y-%m')
ORDER BY registration_month;
