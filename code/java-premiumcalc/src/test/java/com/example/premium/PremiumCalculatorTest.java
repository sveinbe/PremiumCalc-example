package com.example.premium;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class PremiumCalculatorTest {

    @Test
    void minimumPremiumRespected() {
        int p = PremiumCalculator.calculatePremium(55, 20, 0);
        assertTrue(p >= 1200);
    }

    @ParameterizedTest
    @CsvSource({
        "24,0,10000,8000",
        "24,5,10000,5500",
        "35,0,15000,6000",
        "35,10,15000,2700"
    })
    void currentBehaviorSnapshots(int age, int bonusYears, int km, int expected) {
        assertEquals(expected, PremiumCalculator.calculatePremium(age, bonusYears, km));
    }

    @Test
    void increasingBonusNeverIncreasesPremium() {
        int p1 = PremiumCalculator.calculatePremium(30, 1, 10000);
        int p2 = PremiumCalculator.calculatePremium(30, 5, 10000);
        assertTrue(p2 <= p1);
    }
}
