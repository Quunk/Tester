import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class VipTierCalculatorTest_CFT {

    @ParameterizedTest(name = "Path {index}: spending={0}, visitCount={1}, reviewPoints={2} => Expected={3}")
    @CsvSource({
            "-100.0,  30,  50,  -1",  // Path 1
            " 300.0,  30,  50,  -1",  // Path 2
            " 100.0, -50,  50,  -1",  // Path 3
            " 100.0, 100, -50,  -1",  // Path 4 (Nhánh && True)
            " 100.0, 100, 200,  -1",  // Path 5 (Nhánh && False)
            "  10.0,  30,  50,  10",  // Path 6
            " 100.0,   5,  50,  10",  // Path 7
            " 100.0,  30,  15,  10",  // Path 8
            "  45.0,  30,  50,  20",  // Path 9 (Diệt Lỗi 5)
            " 100.0,  18,  50,  20",  // Path 10 (Diệt Lỗi 5)
            " 100.0,  35,  50,  20",  // Path 11 (Diệt Lỗi 5)
            " 135.0,  38,  85,  30"   // Path 12
    })
    void testCalculateVipTier(float spending, int visitCount, int reviewPoints, int expectedVipTier) {
        int actualVipTier = VipTierCalculator.calculateVipTier(spending, visitCount, reviewPoints);
        assertEquals(expectedVipTier, actualVipTier,
                "Sai kết quả tại ca kiểm thử: spending=" + spending +
                        ", visitCount=" + visitCount + ", reviewPoints=" + reviewPoints);
    }
}