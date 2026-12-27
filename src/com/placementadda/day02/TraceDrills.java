package com.placementadda.day02;
import java.math.BigDecimal;
import java.math.RoundingMode;
class Day02TraceDrills {

    public static String approveStudentScholarship(
            boolean docsOk,
            int attendance,
            double cgpa,
            boolean feePaid) {

        if (!docsOk) {
            return "Rejected: Documents incomplete";
        }

        if (attendance < 75) {
            return "Rejected: Attendance below 75%";
        }

        if (cgpa < 6.0) {
            return "Rejected: CGPA below 6.0";
        }

        if (!feePaid) {
            return "Rejected: Fees not paid";
        }

        return "Scholarship Approved";
    }

    public static void main(String[] args) {

        System.out.println("===== SCHOLARSHIP RESULT =====");

        System.out.println(
                approveStudentScholarship(
                        true, 85, 8.0, true));

        System.out.println(
                approveStudentScholarship(
                        true, 60, 8.0, true));

        System.out.println(
                approveStudentScholarship(
                        false, 90, 8.5, true));
        System.out.println("\n===== OUTPUT DRILLS =====");
        System.out.println(
                new BigDecimal("5.5").setScale(
                        0, RoundingMode.HALF_EVEN));
        System.out.println(
                new BigDecimal("4.5").setScale(
                        0, RoundingMode.HALF_EVEN));
        BigDecimal p = new BigDecimal("50");
        p.add(BigDecimal.TEN);
        System.out.println(p);
        int r = 1 | 4;
        System.out.println((r & 4) == 1);
        int x = 5;
        boolean b = (x > 10 && ++x > 0);
        System.out.println(x);
        int result = switch ("B") {
            case "A" -> 1;
            case "B", "C" -> {
                yield 9;
            }
            default -> 0;
        };

        System.out.println(result);
    }
}