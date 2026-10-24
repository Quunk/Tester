import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BonusCalculatorTest_Bien {

    @ParameterizedTest(name = "T_id {index}: exp={0}, kpi={1} => expected={2}%")
    @CsvSource({
            // TID, exp, kpi, expectedBonusRate
            // --- Group 1: Biên & Cận biên của exp (kpi giữ nguyên nom = 50) ---
            "1, 50,  0",   // exp = 1 (min)
            "2, 50,  0",   // exp = 2 (min+)
            "3, 50,  0",   // exp = 3 (biên trên của khoảng 0%)
            "4, 50,  0",   // exp = 4 (cận biên khoảng 50%)
            "7, 50,  0",   // exp = 7 (nom của exp)
            "8, 50,  0",   // exp = 8 (biên trên của khoảng 50%)
            "9, 50,  0",   // exp = 9 (cận biên khoảng 100%)
            "14, 50,  0",   // exp = 14 (max-)
            "5, 50,  0",   // exp = 15 (max)

            // --- Group 2: Biên & Cận biên của kpi (exp giữ nguyên nom = 7) ---
            "7,  1,  0",   // kpi = 1 (min)
            "7,  2,  0",   // kpi = 2 (min+)
            "7, 49,  0",   // kpi = 49
            "7, 50,  0",   // kpi = 50 (biên trên của khoảng 0%)
            "7, 51, 50",   // kpi = 51 (cận biên khoảng 50%)
            "7, 79, 50",   // kpi = 79
            "7, 80, 50",   // kpi = 80 (biên trên của khoảng 50%)
            "7, 81, 50",   // kpi = 81 (cận biên khoảng 100%)
            "7, 99, 50",   // kpi = 99 (max-)
            "7,100, 50",   // kpi = 100 (max)

            // --- Group 3: Điểm chuẩn danh định (Nominal Case) ---
            "7, 50,  0"    // exp = nom(7), kpi = nom(50)
    })
    void testCalculateBonusRate(int exp, int kpi, int expectedBonus) {
        int actualBonus = BonusCalculator.calculateBonusRate(exp, kpi);
        assertEquals(expectedBonus, actualBonus,
                "Sai kết quả tại ca kiểm thử: exp = " + exp + ", kpi = " + kpi);
    }
}