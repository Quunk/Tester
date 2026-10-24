public class BonusCalculator {
    public static int calculateBonusRate(int exp, int kpi) {
        //LỖI 1: Sửa exp > 15 thành exp >= 15
        if (exp < 1 || exp >= 15 || kpi < 1 || kpi > 100) {
            return -1;
        }
        //LỖI 2: Sửa exp <= 3 thành exp < 3
        //LỖI 3: Sửa || thành &&
        if (exp < 3 && kpi <= 50) {
            return 0;
        }
        //LỖI 4: Sửa kpi <= 80 thành kpi <= 70
        if (exp <= 8 || kpi <= 70) {
            //LỖI 5: Sửa giá trị trả về return 50 thành return 60
            return 60;
        }
        return 100;
    }
}


