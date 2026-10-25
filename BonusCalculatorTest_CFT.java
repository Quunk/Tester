import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BonusCalculatorTest_CFT {

    @ParameterizedTest(name = "T_id {index}: exp={0}, kpi={1} => Expected Output={2}")
    @CsvSource({
            // exp, kpi, expectedBonus

            // --- Bộ test 8 ca kiểm thử theo file HW6 ---
            "0,   50,  -1",   // T_id 1
            "22,  50,  -1",   // T_id 2
            "7,  -50,  -1",   // T_id 3
            "7,  150,  -1",   // T_id 4
            "2,   25,   0",   // T_id 5
            "5,   50,  0",   // T_id 6
            "2,  60,  0",   // T_id 7
            "11, 60,  50",
            "11,  85, 100"    // T_id 8
    })
    void testCalculateBonusRate(int exp, int kpi, int expectedBonus) {
        int actualBonus = BonusCalculator.calculateBonusRate(exp, kpi);
        assertEquals(expectedBonus, actualBonus,
                "Sai kết quả tại ca kiểm thử T_id: exp = " + exp + ", kpi = " + kpi);
    }
}