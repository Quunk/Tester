import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BonusCalculatorTest {

    @ParameterizedTest(name = "T_id {index}: exp={0}, kpi={1} => expected={2}%")
    @CsvSource({
            // exp, kpi, expectedBonus
            "1, 50, 0",    // T_id 1
            "2, 50, 0",    // T_id 2
            "3, 50, 0",    // T_id 3
            "4, 50, 0",    // T_id 4
            "5, 50, 0",    // T_id 5
            "7, 50, 0",    // T_id 6
            "8, 50, 0",    // T_id 7
            "9, 50, 0",    // T_id 8
            "10, 50, 0",   // T_id 9
            "14, 50, 0",   // T_id 10
            "15, 50, 0",   // T_id 11
            "7, 1, 0",     // T_id 12
            "7, 2, 0",     // T_id 13
            "7, 49, 0",    // T_id 14
            "7, 50, 0",    // T_id 15
            "7, 51, 50",   // T_id 16
            "7, 52, 50",   // T_id 17
            "7, 79, 50",   // T_id 18
            "7, 80, 50",   // T_id 19
            "7, 81, 50",   // T_id 20
            "7, 82, 50",   // T_id 21
            "7, 99, 50",   // T_id 22
            "7, 100, 50",  // T_id 23
            "7, 50, 0"     // T_id 24
    })
    void testCalculateBonusRate(int exp, int kpi, int expectedBonus) {
        BonusCalculator calculator = new BonusCalculator();
        int actualBonus = calculator.calculateBonusRate(exp, kpi);
        assertEquals(expectedBonus, actualBonus,
                "Sai kết quả tại ca kiểm thử: exp = " + exp + ", kpi = " + kpi);
    }
}