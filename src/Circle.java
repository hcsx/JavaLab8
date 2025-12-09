public class Circle {
    // Access modifier 'private' is used to enforce encapsulation.
    // The radius should not be modified directly from outside the class to maintain data integrity.
    private double radius;

    // Constructor to initialize the circle with a specific radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius with basic validation
    public void setRadius(double radius) {
        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
        } else {
            this.radius = radius;
        }
    }

    // Method to calculate area
    // Time Complexity: O(1) - simple arithmetic operation
    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    // Method to calculate circumference
    // Time Complexity: O(1) - simple arithmetic operation
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }
}