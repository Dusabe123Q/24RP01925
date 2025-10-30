public class SmartIrrigationSystem {

    public static void main(String[] args) {
        String[] zonedList = {"ZoneA", "ZoneB", "ZoneC", "ZoneD"};

        for (int i = 0; i < zonedList.length; i++) {
            String zoneId = zonedList[i];

            if (!isPriorityZone(zoneId)) {
                deactivateZone(zoneId); // Kuzimya zone idafite priority
            } else {
                runPlan("PRIORITY_ZONE", 0011); // Gushyira gahunda kuri zone ifite priority
            }
        }
    }

    // Method isuzuma niba zone ari iya priority
    public static boolean isPriorityZone(String zoneId) {
        // Urugero: ZoneB na ZoneD ni priority
        return zoneId.equals("ZoneB") || zoneId.equals("ZoneD");
    }

    // Method izimya zone
    public static void deactivateZone(String zoneId) {
        System.out.println("Zone " + zoneId + " has been deactivated.");
    }

    // Method ishyira gahunda kuri zone ya priority
    public static void runPlan(String planName, int code) {
        System.out.println("Running plan: " + planName + " with code " + code);
    }
}

