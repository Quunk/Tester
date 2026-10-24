import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BonusCalculatorTest_BQD {

    @ParameterizedTest(name = "TID {index}: exp={0}, kpi={1} => Expected Output={2}")
    @CsvSource({
            // exp, kpi, expectedBonus

            // --- Nhóm Invalid (Rule 1 -> Rule 4) ---
            "-8,  50,  -1",   // Rule 1: exp < 1
            "23,  50,  -1",   // Rule 2: exp > 15
            "8,  -50,  -1",   // Rule 3: kpi < 1
            "8,  150,  -1",   // Rule 4: kpi > 100

            // --- Nhóm Mức 0% (Rule 5 -> Rule 6) ---
            "2,   50,   0",   // Rule 5: exp <= 3, kpi <= 50
            "8,   25,   0",   // Rule 6: exp <= 8, kpi <= 50

            // --- Nhóm Mức 50% (Rule 7 -> Rule 8) ---
            "6,   75,  50",   // Rule 7: 3 < exp <= 8, 50 < kpi <= 80
            "9,   65,  50",   // Rule 8: exp > 8, 50 < kpi <= 80

            // --- Nhóm Mức 100% (Rule 9) ---
            "12,  90, 100"    // Rule 9: exp > 8, kpi > 80
    })
    void testCalculateBonusRate(int exp, int kpi, int expectedBonus) {
        int actualBonus = BonusCalculator.calculateBonusRate(exp, kpi);
        assertEquals(expectedBonus, actualBonus,
                "Sai kết quả tại ca kiểm thử: exp = " + exp + ", kpi = " + kpi);
    }
}