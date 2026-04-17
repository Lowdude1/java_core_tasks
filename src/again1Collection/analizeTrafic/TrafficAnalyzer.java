package again1Collection.analizeTrafic;

public class TrafficAnalyzer {
    public static void main(String[] args) {
        int[] traffic = {1, 21, 13, 77, 32};

        int maxTraffic = getMaxTraffic(traffic);

        System.out.println("Максимальный объём трафика: " + maxTraffic);
    }

    public static int getMaxTraffic(int[] traffic) {
        int maxTraffic = 0;

        for (int i = 0; i < traffic.length; i++) {
            if (traffic[i] > maxTraffic) {
                maxTraffic = traffic[i];
            }
        }
        return maxTraffic;
    }
}
