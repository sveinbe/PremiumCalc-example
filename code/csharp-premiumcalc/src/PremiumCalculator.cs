namespace PremiumCalc;

public static class PremiumCalculator
{
    // Calculates annual premium in NOK
    public static int CalculatePremium(int driverAge, int yearsNoClaimBonus, int annualMileageKm)
    {
        if (driverAge < 16) throw new ArgumentException("driverAge");
        yearsNoClaimBonus = Math.Max(0, yearsNoClaimBonus);
        annualMileageKm = Math.Max(0, annualMileageKm);

        var basePremium = 5000;

        if (driverAge < 25) basePremium += 3000;
        else if (driverAge < 30) basePremium += 1500;

        if (annualMileageKm > 20000) basePremium += 2000;
        else if (annualMileageKm > 12000) basePremium += 1000;

        var discount = Math.Min(yearsNoClaimBonus * 0.05, 0.70);
        var premium = (int)Math.Round(basePremium * (1.0 - discount));

        return Math.Max(premium, 1200);
    }
}
