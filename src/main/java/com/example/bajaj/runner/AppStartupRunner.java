private String chooseSqlQueryForReg(String regNo) {
    String digits = regNo.replaceAll("\\D+", "");
    int lastTwo = 0;
    try {
        if (digits.length() >= 2) {
            lastTwo = Integer.parseInt(digits.substring(digits.length() - 2));
        } else if (digits.length() == 1) {
            lastTwo = Integer.parseInt(digits);
        }
    } catch (NumberFormatException e) {
        lastTwo = 0;
    }

    if (lastTwo % 2 == 1) {
       return "/* QUESTION 1 placeholder */ SELECT 1;";
    } else {
        return "/* QUESTION 2: Final SQL */\n" +
               "SELECT p.AMOUNT AS SALARY, " +
               "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, " +
               "TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, " +
               "d.DEPARTMENT_NAME " +
               "FROM PAYMENTS p " +
               "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
               "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
               "WHERE DAY(p.PAYMENT_TIME) <> 1 " +
               "ORDER BY p.AMOUNT DESC " +
               "LIMIT 1;";
        
    }
}
