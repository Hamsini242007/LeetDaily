SELECT u.name AS NAME, SUM(t.amount) AS BALANCE
FROM users u
JOIN transactions t
ON u.account=t.account
GROUP BY u.account
HAVING SUM(t.amount)>10000;
