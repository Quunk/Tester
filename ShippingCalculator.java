public class ShippingCalculator {
    int calculateShippingFee(int weight, int distance) {
        if (weight < 1 || weight > 50 || distance < 1 || distance > 100) return -1;
        int basePrice;
        if (weight <= 10) basePrice = 10;
        else if (weight <= 30) basePrice = 20;
        else basePrice = 30;

        int extraFee;
        if (distance <= 20) extraFee = 5;
        else if (distance <= 60) extraFee = 15;
        else extraFee = 30;

        return basePrice + extraFee;
    }
}
