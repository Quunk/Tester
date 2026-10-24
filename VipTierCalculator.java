public class VipTierCalculator {

    public static int calculateVipTier(float spending, int visitCount, int reviewPoints) {
        // [LỖI 1 - Boundary Fault]: Sửa 'spending > 200' thành 'spending >= 200' (Làm sai ranh giới chi tiêu hợp lệ)
        // [LỖI 2 - COR]: Sửa toán tử '||' giữa visitCount và reviewPoints thành '&&'
        if (spending < 1 || spending >= 200 || visitCount < 1 || visitCount > 50 || reviewPoints < 1 && reviewPoints > 100) {
            return -1;
        }

        // [LỖI 3 - ROR]: Sửa 'spending <= 20' thành 'spending < 20' (Bỏ sót giá trị biên spending = 20)
        if (spending < 20 || visitCount <= 10 || reviewPoints <= 30) {
            return 10;
        }

        // [LỖI 4 - CR]: Sửa hằng số 'visitCount <= 25' thành 'visitCount <= 20' (Thu hẹp ranh giới lượt ghé thăm)
        if (spending <= 70 || visitCount <= 20 || reviewPoints <= 70) {
            // [LỖI 5 - RVR]: Sửa giá trị trả về mức ưu đãi từ 'return 20' thành 'return 25'
            return 25;
        }

        return 30;
    }
}
