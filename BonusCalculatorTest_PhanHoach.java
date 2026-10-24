import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BonusCalculatorTest_PhanHoach {

    @ParameterizedTest(name = "T_id {index}: exp={0}, kpi={1} => expected={2}%")
    @CsvSource({
            // TID, exp, kpi, expectedBonusRate
            // Nhóm Invalid (D1 - D8)
            "-7, -50, -1",   // TID 1: exp < 1, kpi < 1
            "-7, 150, -1",   // TID 2: exp < 1, kpi > 100
            "-7,  50, -1",   // TID 3: exp < 1, 1 <= kpi <= 100
            "23, -50, -1",   // TID 4: exp > 15, kpi < 1
            "23, 150, -1",   // TID 5: exp > 15, kpi > 100
            "23,  50, -1",   // TID 6: exp > 15, 1 <= kpi <= 100
            "8, -50, -1",   // TID 7: 1 <= exp <= 15, kpi < 1
            "8, 150, -1",   // TID 8: 1 <= exp <= 15, kpi > 100

            // Nhóm Mức 0% (D9 - D11)
            "2,  25,  0",   // TID 9:  1 <= exp <= 3, 1 <= kpi <= 50
            "2,  65,  0",   // TID 10: 1 <= exp <= 3, 50 < kpi <= 100
            "6,  25,  0",   // TID 11: 3 < exp <= 15, 1 <= kpi <= 50

            // Nhóm Mức 50% (D12 - D14)
            "6,  65, 50",   // TID 12: 3 < exp <= 8, 50 < kpi <= 80
            "6,  90, 50",   // TID 13: 3 < exp <= 8, 80 < kpi <= 100
            "12,  65, 50",   // TID 14: 8 < exp <= 15, 50 < kpi <= 80

            // Nhóm Mức 100% (D15)
            "12,  90, 100"   // TID 15: 8 < exp <= 15, 80 < kpi <= 100
    })
    void testCalculateBonusRate(int exp, int kpi, int expectedBonus) {
        int actualBonus = BonusCalculator.calculateBonusRate(exp, kpi);
        assertEquals(expectedBonus, actualBonus,
                "Sai kết quả tại ca kiểm thử: exp = " + exp + ", kpi = " + kpi);
    }
}