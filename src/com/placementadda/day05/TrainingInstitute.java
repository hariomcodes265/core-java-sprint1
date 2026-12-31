package com.placementadda.day05;

import java.util.ArrayList;
import java.util.List;

public class TrainingInstitute {

    private List<Teacher> staff = new ArrayList<>();

    public void addStaff(Teacher teacher) {
        staff.add(teacher);
    }

    public void runAllSessions() {

        double totalPay = 0;

        for (Teacher teacher : staff) {

            teacher.conductSession();

            double pay = teacher.calculatePay();

            System.out.printf("Pay: Rs. %.2f%n%n", pay);

            totalPay = totalPay + pay;
        }

        System.out.printf("Total Staff Pay: Rs. %.2f%n", totalPay);
    }
}