SELECT * 
FROM patients
-- WHERE CONCAT(' ',conditions,' ') LIKE "% DIAB1%";
WHERE conditions LIKE "% DIAB1%" OR conditions LIKE "DIAB1%";