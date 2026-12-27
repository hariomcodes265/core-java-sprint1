package com.placementadda.day02;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class TaxSlabCalculator {

    enum TaxRegime {
        NEW, OLD
    }

    public static BigDecimal calculateTax(
            TaxRegime regime, BigDecimal annualIncome) {

        if (regime == null || annualIncome == null
                || annualIncome.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid Input");
        }

        BigDecimal rate = switch (regime) {

            case NEW -> {
                if (annualIncome.compareTo(new BigDecimal("700000")) <= 0)
                    yield BigDecimal.ZERO;

                else if (annualIncome.compareTo(new BigDecimal("1000000")) <= 0)
                    yield new BigDecimal("0.10");

                else
                    yield new BigDecimal("0.15");
            }

            case OLD -> annualIncome.compareTo(new BigDecimal("500000")) > 0
                    ? new BigDecimal("0.20")
                    : BigDecimal.ZERO;
        };

        BigDecimal tax = annualIncome.multiply(rate);

        BigDecimal cess = tax.multiply(new BigDecimal("0.04"));

        BigDecimal finalTax = tax.add(cess);

        return finalTax.setScale(2, RoundingMode.HALF_EVEN);
    }

    public static void main(String[] args) {

        BigDecimal[] annualIncome = {
                new BigDecimal("650000"),
                new BigDecimal("850000"),
                new BigDecimal("1100000"),
                new BigDecimal("750000")
        };

        TaxRegime[] regimes = {
                TaxRegime.NEW,
                TaxRegime.NEW,
                TaxRegime.NEW,
                TaxRegime.OLD
        };

        for (int i = 0; i < annualIncome.length; i++) {

            BigDecimal tax = calculateTax(regimes[i], annualIncome[i]);

            System.out.printf(
                    "%s | annualIncome=%,.2f | Tax=%,.2f%n",
                    regimes[i], annualIncome[i], tax
            );
        }

        System.out.println(
                "\"10.0\".equals(\"10.00\"): "
                        + "10.0".equals("10.00")
        );

        System.out.println(
                "compareTo(): "
                        + new BigDecimal("10.0").compareTo(
                        new BigDecimal("10.00"))
        );
    }
}
