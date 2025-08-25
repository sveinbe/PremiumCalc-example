package com.example.premium;

public class PremiumCalculator {
    // Calculates annual premium in NOK
    public static int calculatePremium(int driverAge, int yearsNoClaimBonus, int annualMileageKm) {
        if (driverAge < 16) throw new IllegalArgumentException("age");
        if (yearsNoClaimBonus < 0) yearsNoClaimBonus = 0;
        if (annualMileageKm < 0) annualMileageKm = 0;

        int base = 5000;
        if (driverAge < 25) base += 3000;
        else if (driverAge < 30) base += 1500;

        if (annualMileageKm > 20000) base += 2000;
        else if (annualMileageKm > 12000) base += 1000;

        double discount = Math.min(yearsNoClaimBonus * 0.05, 0.70);
        int premium = (int)Math.round(base * (1.0 - discount));

        if (premium < 1200) premium = 1200; // Minimum premium
        return premium;
    }
}
