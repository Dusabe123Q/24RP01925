class Shipment {
    private String productType;
    private double weight;

    public Shipment(String productType, double weight) {
        this.productType = productType;
        this.weight = weight;
    }

    public void validateShipment() {
        if (weight <= 0) {
            throw new IllegalArgumentException("Invalid weight: " + weight);
        }
        System.out.println("Shipment validated: " + productType + " (" + weight + " kg)");
    }

    public void displayShipmentInfo() {
        System.out.println("Product: " + productType);
        System.out.println("Weight: " + weight + " kg");
    }
}

public class EACTradeFlow {
    public static void main(String[] args) {
        Shipment[] shipments = {
                new Shipment("Coffee", 1200.5),
                new Shipment("Tea", 800.0),
                new Shipment("Horticulture", -50.0) // Iyi izatera exception
        };

        for (Shipment s : shipments) {
            try {
                s.validateShipment();
                s.displayShipmentInfo();
                System.out.println("Shipment processed successfully.\n");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Shipment rejected.\n");
            }
        }
    }
}

