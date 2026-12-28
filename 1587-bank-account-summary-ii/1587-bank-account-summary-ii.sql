SELECT u.name AS NAME, SUM(t.amount) AS BALANCE
FROM users u
LEFT JOIN transactions t
ON u.account=t.account
GROUP BY t.account
HAVING SUM(t.amount)>10000;
