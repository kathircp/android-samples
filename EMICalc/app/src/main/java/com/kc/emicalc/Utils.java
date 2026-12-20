package com.kc.emicalc;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Utils {
//    public static String formatCrore(double crore) {
//
//        double amount = crore * 10000000;
//
//        NumberFormat formatter = NumberFormat.getInstance(
//                new Locale("en", "IN")
//        );
//
//        formatter.setMaximumFractionDigits(0);
//
//        return formatter.format(amount);
//    }
    public static String convertAmount(String input) {

        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String text = input.trim()
                .toUpperCase(Locale.ROOT)
                .replace(" ", "");

        BigDecimal multiplier = BigDecimal.ONE;

        if (text.endsWith("L")) {
            multiplier = new BigDecimal("100000");
        } else if (text.endsWith("C")) {
            multiplier = new BigDecimal("10000000");
        } else if (text.endsWith("T")) {
            multiplier = new BigDecimal("1000000000000");
        } else if (text.endsWith("K")) {
            multiplier = new BigDecimal("1000");
        } else if (text.endsWith("M")) {
            multiplier = new BigDecimal("1000000");
        } else if (text.endsWith("B")) {
            multiplier = new BigDecimal("1000000000");
        } else if (text.endsWith("Y")) {
            multiplier = new BigDecimal("12");
        }

        if (Character.isLetter(text.charAt(text.length() - 1))) {
            text = text.substring(0, text.length() - 1);
        }

        try {
            BigDecimal amount = new BigDecimal(text)
                    .multiply(multiplier)
                    .setScale(0, RoundingMode.HALF_UP);

            return amount.toPlainString();

//            boolean negative = value.startsWith("-");
//            if (negative) value = value.substring(1);
//
//            if (value.length() <= 3) {
//                return negative ? "-" + value : value;
//            }

//            String lastThree = value.substring(value.length() - 3);
//            String remaining = value.substring(0, value.length() - 3);
//
//            StringBuilder result = new StringBuilder(lastThree);
//
//            while (remaining.length() > 2) {
//                int length = remaining.length();
//                result.insert(0, "," + remaining.substring(length - 2));
//                remaining = remaining.substring(0, length - 2);
//            }
//
//            result.insert(0, remaining + ",");
//
//            return negative ? "-" + result : result.toString();

        } catch (NumberFormatException e) {
            return "";
        }
    }
    public static String formatToIndianUnits(double amount) {
        DecimalFormat df = new DecimalFormat("0.##"); // Removes trailing .00

        if (amount >= 10_000_000) {
            double crores = amount / 10_000_000.0;
            return df.format(crores) + (crores == 1 ? " crore" : " crores");
        } else if (amount >= 100_000) {
            double lakhs = amount / 100_000.0;
            return df.format(lakhs) + (lakhs == 1 ? " lakh" : " lakhs");
        } else if (amount >= 1_000) {
            double thousands = amount / 1_000.0;
            return df.format(thousands) + " thousand";
        }
        return df.format(amount);
    }
}
