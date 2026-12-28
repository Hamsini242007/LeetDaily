-- SELECT u.name AS NAME, SUM(t.amount) AS BALANCE
-- FROM users u
-- JOIN transactions t
-- ON u.account=t.account
-- GROUP BY u.account
-- HAVING SUM(t.amount)>10000;
SELECT u.name AS NAME, t.balance AS BALANCE
FROM users u
JOIN(
    SELECT account, SUM(amount) AS balance
    FROM transactions
    GROUP BY account
    HAVING SUM(amount)>10000
) t
ON u.account=t.account;