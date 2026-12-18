SELECT * 
FROM patients
WHERE CONCAT(' ',conditions,' ') LIKE "% DIAB1%";