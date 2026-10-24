import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class VipTierCalculatorTest_BQD {

    @ParameterizedTest(name = "TID {index}: spending={0}, visitCount={1}, reviewPoints={2} => Expected Output={3}")
    @CsvSource({
            // spending, visitCount, reviewPoints, expectedVipTier

            // --- Nhóm Invalid (Rule 1 -> Rule 6) ---
            "-100.0, 25, 50, -1",   // Rule 1: spending < 1.0
            "300.0, 25, 50, -1",    // Rule 2: spending > 200.0
            "100.0, -25, 50, -1",   // Rule 3: visitCount < 1
            "100.0, 75, 50, -1",    // Rule 4: visitCount > 50
            "100.0, 25, -50, -1",   // Rule 5: reviewPoints < 1
            "100.0, 25, 150, -1",   // Rule 6: reviewPoints > 100

            // --- Nhóm Mức 10% (Rule 7 -> Rule 9) ---
            "10.0, 25, 50, 10",     // Rule 7: spending <= 20.0
            "100.0, 5, 50, 10",     // Rule 8: visitCount <= 10
            "100.0, 25, 15, 10",    // Rule 9: reviewPoints <= 30

            // --- Nhóm Mức 20% (Rule 10 -> Rule 12) ---
            "45.0, 25, 50, 20",     // Rule 10: 20.0 < spending <= 70.0
            "100.0, 18, 50, 20",  // Rule 11: 10 < visitCount <= 25 (Lưu ý: kiểu int sẽ làm tròn thành 17 nếu truyền int)
            "100.0, 25, 50, 20",    // Rule 12: 30 < reviewPoints <= 70

            // --- Nhóm Mức 30% (Rule 13) ---
            "135.0, 37, 85, 30"     // Rule 13: Cả 3 biến thuộc Mức 30%
    })
    void testCalculateVipTier(float spending, int visitCount, int reviewPoints, int expectedVipTier) {
        int actualVipTier = VipTierCalculator.calculateVipTier(spending, visitCount, reviewPoints);
        assertEquals(expectedVipTier, actualVipTier,
                "Sai kết quả tại ca kiểm thử: spending = " + spending +
                        ", visitCount = " + visitCount +
                        ", reviewPoints = " + reviewPoints);
    }
}