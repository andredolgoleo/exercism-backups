public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        if (speed <= 8 && speed >= 5) {
            return (speed * 221) * 0.9;
        }

        if (speed == 9) {
            return (speed * 221) * 0.8;
        }
        
        if (speed == 10) {
            return (speed * 221) * 0.77;
        }
        
        return speed * 221;
    }

    public int workingItemsPerMinute(int speed) {
        int flooredRate = (int) Math.floor(productionRatePerHour(speed));
        return flooredRate / 60;
    }
}
