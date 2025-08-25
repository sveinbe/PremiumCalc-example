using Xunit;
using PremiumCalc;

namespace PremiumCalc.Tests;

public class PremiumCalculatorTests
{
    [Theory]
    [InlineData(24, 0, 10000, 8000)]
    [InlineData(24, 5, 10000, 5500)]
    [InlineData(35, 0, 15000, 6000)]
    [InlineData(35, 10, 15000, 2700)]
    public void CurrentBehaviorSnapshots(int age, int bonusYears, int km, int expected)
    {
        Assert.Equal(expected, PremiumCalculator.CalculatePremium(age, bonusYears, km));
    }

    [Fact]
    public void MinimumPremiumRespected()
    {
        var p = PremiumCalculator.CalculatePremium(55, 20, 0);
        Assert.True(p >= 1200);
    }

    [Fact]
    public void IncreasingBonusNeverIncreasesPremium()
    {
        var p1 = PremiumCalculator.CalculatePremium(30, 1, 10000);
        var p2 = PremiumCalculator.CalculatePremium(30, 5, 10000);
        Assert.True(p2 <= p1);
    }
}
