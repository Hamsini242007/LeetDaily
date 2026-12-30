SELECT
    a.machine_id,
    ROUND(AVG(b.timestamp - a.timestamp), 3) AS processing_time
FROM activity a
JOIN activity b
    ON a.machine_id = b.machine_id
   AND a.process_id = b.process_id
   AND a.activity_type = 'start'
   AND b.activity_type = 'end'
-- SELECT machine_id,
--     ROUND(
--         2*AVG(
--             CASE
--                 WHEN activity_type='end' THEN timestamp
--                 ELSE -timestamp
--             END
--         ),
--     3) AS processing_time
-- FROM activity
GROUP BY machine_id;