import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class VipTierCalculatorTest_Bien {
    @ParameterizedTest(name = "TC {index}: spending={0}, visitCount={1}, reviewPoints={2} => expectedTier={3}")
    @CsvSource({
            // TID, spending, visitCount, reviewPoints, expectedVipTier

            // --- Group 1: Biên & Cận biên của spending (visitCount = nom = 25, reviewPoints = nom = 50) ---
            "1.0, 25, 50, 10",   // spending = 1.0 (min)
            "1.1, 25, 50, 10",   // spending = 1.1 (min+)
            "19.9, 25, 50, 10",   // spending = 19.9 (cận biên dưới mốc 20.0)
            "20.0, 25, 50, 10",   // spending = 20.0 (biên trên của khoảng 10%)
            "20.1, 25, 50, 20",   // spending = 20.1 (cận biên trên mốc 20.0)
            "69.9, 25, 50, 20",   // spending = 69.9
            "70.0, 25, 50, 20",   // spending = 70.0 (biên trên của khoảng 20%)
            "70.1, 25, 50, 20",   // spending = 70.1
            "199.9, 25, 50, 20",   // spending = 199.9 (max-)
            "200.0, 25, 50, 20",   // spending = 200.0 (max)

            // --- Group 2: Biên & Cận biên của visitCount (spending = nom = 100.0, reviewPoints = nom = 50) ---
            "100.0,  1, 50, 10",   // visitCount = 1 (min)
            "100.0,  2, 50, 10",   // visitCount = 2 (min+)
            "100.0,  9, 50, 10",   // visitCount = 9
            "100.0, 10, 50, 10",   // visitCount = 10 (biên trên của khoảng 10%)
            "100.0, 11, 50, 20",   // visitCount = 11 (cận biên trên mốc 10)
            "100.0, 24, 50, 20",   // visitCount = 24
            "100.0, 25, 50, 20",   // visitCount = 25 (biên trên của khoảng 20%)
            "100.0, 26, 50, 20",   // visitCount = 26
            "100.0, 49, 50, 20",   // visitCount = 49 (max-)
            "100.0, 50, 50, 20",   // visitCount = 50 (max)

            // --- Group 3: Biên & Cận biên của reviewPoints (spending = nom = 100.0, visitCount = nom = 25) ---
            "100.0, 25,  1, 10",   // reviewPoints = 1 (min)
            "100.0, 25,  2, 10",   // reviewPoints = 2 (min+)
            "100.0, 25, 29, 10",   // reviewPoints = 29
            "100.0, 25, 30, 10",   // reviewPoints = 30 (biên trên của khoảng 10%)
            "100.0, 25, 31, 20",   // reviewPoints = 31 (cận biên trên mốc 30)
            "100.0, 25, 69, 20",   // reviewPoints = 69
            "100.0, 25, 70, 20",   // reviewPoints = 70 (biên trên của khoảng 20%)
            "100.0, 25, 71, 20",   // reviewPoints = 71
            "100.0, 25, 99, 20",   // reviewPoints = 99 (max-)
            "100.0, 25,100, 20",   // reviewPoints = 100 (max)

            // --- Group 4: Điểm danh định chuẩn (Nominal Case) ---
            "100.0, 25, 50, 20"    // spending = nom(100.0), visitCount = nom(25), reviewPoints = nom(50)
    })
    void testCalculateVipTier(float spending, int visitCount, int reviewPoints, int expectedTier) {
        int actualTier = VipTierCalculator.calculateVipTier(spending, visitCount, reviewPoints);
        assertEquals(expectedTier, actualTier,
                "Lỗi tại: spending = " + spending + ", visitCount = " + visitCount + ", reviewPoints = " + reviewPoints);
    }
}
