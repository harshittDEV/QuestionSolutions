SELECT ROUND(
  COUNT(DISTINCT b.player_id) / COUNT(DISTINCT a.player_id),
  2
) AS fraction
FROM (
  SELECT player_id, MIN(event_date) AS first_login
  FROM Activity
  GROUP BY player_id
) AS a
LEFT JOIN Activity AS b
  ON b.player_id = a.player_id
 AND b.event_date = DATE_ADD(a.first_login, INTERVAL 1 DAY);