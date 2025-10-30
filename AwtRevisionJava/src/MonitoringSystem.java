class AirQualityData {
    private String location;
    private double pm25Level;
    private String timestamp;

    public AirQualityData(String location, double pm25Level, String timestamp) {
        this.location = location;
        this.pm25Level = pm25Level;
        this.timestamp = timestamp;
    }

    public String generateAlert() {
        if (pm25Level > 35.4) {
            return "UNHEALTHY - " + location + " [" + timestamp + "]";
        } else if (pm25Level > 12.0) {
            return "MODERATE - " + location + " [" + timestamp + "]";
        } else {
            return "GOOD - " + location + " [" + timestamp + "]";
        }
    }

    public void displayData() {
        System.out.println("Location: " + location);
        System.out.println("PM2.5 Level: " + pm25Level);
        System.out.println("Timestamp: " + timestamp);
        System.out.println("Alert: " + generateAlert());
        System.out.println("-----------------------------");
    }
}

public class MonitoringSystem {
    public static void main(String[] args) {
        AirQualityData[] dataList = {
                new AirQualityData("Kigali", 36.5, "2025-10-11T08:00"),
                new AirQualityData("Muhanga", 25.3, "2025-10-11T08:00"),
                new AirQualityData("Gicumbi", 8.2, "2025-10-11T08:00"),
                new AirQualityData("Nyagatare", 40.0, "2025-10-11T08:00")
        };

        for (AirQualityData data : dataList) {
            data.displayData();
        }
    }
}
