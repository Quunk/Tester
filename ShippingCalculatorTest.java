import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShippingCalculatorTest {

    // Khai báo bảng dữ liệu Test tương ứng với T_id từ 1 đến 11
    @ParameterizedTest(name = "T_id {index}: weight={0}, distance={1} => expected={2}")
    @CsvSource({
            // weight, distance, expected_output
            "1,  50, 25",  // T_id 1
            "2,  50, 25",  // T_id 2
            "9,  50, 25",  // T_id 3
            "10, 50, 25",  // T_id 4
            "11, 50, 35",  // T_id 5
            "12, 50, 35",  // T_id 6
            "29, 50, 35",  // T_id 7
            "30, 50, 35",  // T_id 8
            "31, 50, 45",  // T_id 9
            "32, 50, 45",  // T_id 10
            "49, 50, 45",  // T_id 11
            "50, 50, 45",  // T_id 12
            "25, 1, 25",   // T_id 13
            "25, 2, 25",   // T_id 14
            "25, 19, 25",  // T_id 15
            "25, 20, 25",  // T_id 16
            "25, 21, 35",  // T_id 17
            "25, 22, 35",  // T_id 18
            "25, 59, 35",  // T_id 19
            "25, 60, 35",  // T_id 20
            "25, 61, 50",  // T_id 21
            "25, 62, 50",  // T_id 22
            "25, 99, 50",  // T_id 23
            "25, 100, 50", // T_id 24
            "25, 50, 35",  // T_id 25
    })
    void testCalculateShippingFee(int weight, int distance, int expectedOutput) {
        // Khởi tạo đối tượng chứa hàm cần test
        ShippingCalculator calculator = new ShippingCalculator();

        // Gọi hàm để lấy kết quả thực tế
        int actualOutput = calculator.calculateShippingFee(weight, distance);

        // So sánh kết quả thực tế với kết quả mong đợi (EO)
        assertEquals(expectedOutput, actualOutput,
                "Sai kết quả ở ca kiểm thử: weight = " + weight + ", distance = " + distance);
    }
}