SELECT machine_id,
    -- ROUND(2*(
    --     SUM(CASE WHEN activity_type='end' THEN timestamp ELSE -timestamp END)
    -- )/COUNT(process_id),3) AS processing_time
    ROUND(2*AVG(CASE WHEN activity_type='end' THEN timestamp ELSE -timestamp END),3) AS processing_time
FROM activity
GROUP BY machine_id;