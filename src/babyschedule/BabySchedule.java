package babyschedule;

public class BabySchedule {
    public static void main(String[] args) {
        double porridgeLitres = 2.0;
        double milkLitres = 2.0;
        double cupSize = 0.5;

        // Calculate feedings
        double porridgeFeedings = porridgeLitres / cupSize;
        double milkFeedings = milkLitres / cupSize;

        // Time in minutes
        double porridgeTime = porridgeFeedings * 45;
        double milkTime = milkFeedings * 30;

        double totalTime = porridgeTime + milkTime;

        System.out.println("Total feeding time = " + totalTime + " minutes");
        System.out.println("That is equivalent to " + (totalTime / 60) + " hours");
    }
}
