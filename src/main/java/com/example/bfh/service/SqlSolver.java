package com.example.bfh.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SqlSolver {
    private static final Logger log = LoggerFactory.getLogger(SqlSolver.class);

    public String chooseQuestionUrl(String regNo) {
        int lastTwo = extractLastTwoDigits(regNo);
        boolean isOdd = (lastTwo % 2 != 0);
        String q1 = "https://drive.google.com/file/d/1IeSI6l6KoS_QAFfRihIT9tEDICtoz-G_/view?usp=sharing";
        String q2 = "https://drive.google.com/file/d/143MR5cLFrlNEuHzzWJ5RHnEW_uijuM9X/view?usp=sharing";
        String url = isOdd ? q1 : q2;
        log.info("regNo={} -> lastTwo={} -> {} question: {}", regNo, lastTwo, isOdd ? "ODD (Q1)" : "EVEN (Q2)", url);
        return url;
    }

    public String solveSql(String questionUrl) {
        return "SELECT p.AMOUNT as SALARY, CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) as NAME, "
                + "FLOOR(DATEDIFF(CURDATE(), e.DOB) / 365.25) as AGE, d.DEPARTMENT_NAME "
                + "FROM PAYMENTS p JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID "
                + "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID "
                + "WHERE DAY(p.PAYMENT_TIME) != 1 "
                + "ORDER BY p.AMOUNT DESC LIMIT 1";
    }

    private int extractLastTwoDigits(String regNo) {
        if (regNo == null)
            return 0;
        String digits = regNo.replaceAll("\\D+", "");
        if (digits.length() >= 2) {
            String lastTwoStr = digits.substring(digits.length() - 2);
            try {
                return Integer.parseInt(lastTwoStr);
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        if (digits.length() == 1) {
            try {
                return Integer.parseInt(digits);
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        return 0;
    }
}
