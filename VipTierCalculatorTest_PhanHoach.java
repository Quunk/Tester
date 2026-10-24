import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class VipTierCalculatorTest_PhanHoach {

    @ParameterizedTest(name = "TC {index}: spending={0}, visitCount={1}, reviewPoints={2} => expectedTier={3}")
    @CsvSource({
            // TID, spending, visitCount, reviewPoints, expectedVipTier

            // --- 1. NHÓM INVALID (NGOẠI MIỀN / CẢNH BÁO SỐ ÂM & VƯỢT MIỀN) ---
            "0.0, 20, 50, -1",   // spending < 1.0
            "250.0, 20, 50, -1",   // spending > 200.0
            "100.0,  0, 50, -1",   // visitCount < 1
            "100.0, 60, 50, -1",   // visitCount > 50
            "   100.0, 20,  0, -1",   // reviewPoints < 1
            "  100.0, 20, 150, -1",  // reviewPoints > 100

            // --- 2. NHÓM MỨC UU ĐÃI 10% ---
            "  10.0,  5, 15, 10",   // Cả 3 biến thuộc Mức 10%
            "    10.0, 17, 50, 10",   // spending Mức 10%, các biến khác Mức 20%
            "    10.0, 38, 85, 10",   // spending Mức 10%, các biến khác Mức 30%
            "  45.0,  5, 50, 10",   // visitCount Mức 10%, các biến khác Mức 20%
            " 135.0,  5, 85, 10",   // visitCount Mức 10%, các biến khác Mức 30%
            "  45.0, 17, 15, 10",   // reviewPoints Mức 10%, các biến khác Mức 20%
            " 135.0, 38, 15, 10",   // reviewPoints Mức 10%, các biến khác Mức 30%
            "  10.0, 38, 15, 10",   // spending & reviewPoints Mức 10%, visitCount Mức 30%

            // --- 3. NHÓM MỨC UƯ ĐÃI 20% ---
            "  45.0, 17, 50, 20",   // Cả 3 biến thuộc Mức 20%
            " 135.0, 17, 50, 20",   // visitCount & reviewPoints Mức 20%, spending Mức 30%
            "  45.0, 38, 50, 20",   // spending & reviewPoints Mức 20%, visitCount Mức 30%
            "  45.0, 17, 85, 20",   // spending & visitCount Mức 20%, reviewPoints Mức 30%
            " 135.0, 38, 50, 20",   // reviewPoints Mức 20%, spending & visitCount Mức 30%
            "  45.0, 38, 85, 20",   // spending Mức 20%, visitCount & reviewPoints Mức 30%
            " 135.0, 17, 85, 20",   // visitCount Mức 20%, spending & reviewPoints Mức 30%

            // --- 4. NHÓM MỨC ƯU ĐÃI 30% ---
            " 135.0, 38, 85, 30"    // Cả 3 biến đồng thời thuộc Mức 30%
    })
    void testCalculateVipTier(float spending, int visitCount, int reviewPoints, int expectedTier) {
        int actualTier = VipTierCalculator.calculateVipTier(spending, visitCount, reviewPoints);
        assertEquals(expectedTier, actualTier,
                "Lỗi tại: spending = " + spending + ", visitCount = " + visitCount + ", reviewPoints = " + reviewPoints);
    }
}