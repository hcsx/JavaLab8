public class Sphere {
    // Encapsulated radius field
    private double radius;

    // Constructor
    public Sphere(double radius) {
        this.radius = radius;
    }

    // Getter
    public double getRadius() {
        return radius;
    }

    // Setter
    public void setRadius(double radius) {
        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
        } else {
            this.radius = radius;
        }
    }

    // Method to calculate surface area
    // Time Complexity: O(1)
    public double getSurfaceArea() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    // Method to calculate volume
    // Time Complexity: O(1)
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
}