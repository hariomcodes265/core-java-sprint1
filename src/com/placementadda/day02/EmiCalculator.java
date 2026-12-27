package com.placementadda.day02;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
public class EmiCalculator {
    public static BigDecimal calculateEmi(
            BigDecimal principal,
            BigDecimal annualRatePct,
            int months) {
        if (principal == null
                || principal.compareTo(BigDecimal.ZERO) <= 0
                || annualRatePct == null
                || annualRatePct.compareTo(BigDecimal.ZERO) <= 0
                || months <= 0) {

            throw new IllegalArgumentException(
                    "Invalid loan details");
        }
        MathContext mc = MathContext.DECIMAL128;
        BigDecimal r = annualRatePct.divide(
                new BigDecimal("1200"),
                10,
                RoundingMode.HALF_EVEN);
        BigDecimal onePlusR = BigDecimal.ONE.add(r);
        BigDecimal power = onePlusR.pow(months, mc);
        BigDecimal numerator = principal
                .multiply(r, mc)
                .multiply(power, mc);
        BigDecimal denominator =
                power.subtract(BigDecimal.ONE, mc);
        return numerator.divide(
                denominator,
                2,
                RoundingMode.HALF_EVEN);
    }

    public static void main(String[] args) {

        BigDecimal principal =
                new BigDecimal("500000");

        BigDecimal annualRate =
                new BigDecimal("10.5");

        int months = 24;

        BigDecimal emi = calculateEmi(
                principal,
                annualRate,
                months);

        BigDecimal totalPayment = emi.multiply(
                BigDecimal.valueOf(months));

        BigDecimal totalInterest =
                totalPayment.subtract(principal);

        System.out.println(
                "======================================");

        System.out.println(
                "PLACEMENT ADDA - LOAN EMI SUMMARY");

        System.out.println(
                "======================================");

        System.out.printf(
                "Loan Principal : Rs %,.2f%n",
                principal);

        System.out.printf(
                "Annual Interest: %,.2f %% %n",
                annualRate);

        System.out.println(
                "Tenure         : " + months + " months");

        System.out.println(
                "--------------------------------------");

        System.out.printf(
                "Monthly EMI    : Rs %,.2f%n", emi);

        System.out.printf(
                "Total Payable  : Rs %,.2f%n",
                totalPayment);

        System.out.printf(
                "Total Interest : Rs %,.2f%n",
                totalInterest);

        System.out.println(
                "======================================");
    }
}