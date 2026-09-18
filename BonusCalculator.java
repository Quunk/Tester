public class BonusCalculator {
    int calculateBonusRate(int exp, int kpi) {
        if (exp < 1 || exp > 15 || kpi < 1 || kpi > 100) return -1;
        if (exp <= 3 || kpi <= 50) return 0;
        if (exp <= 8 || kpi <= 80) return 50;
        return 100;
    }
}
