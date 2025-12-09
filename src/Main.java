public class Main {
    public static void main(String[] args) {
        System.out.println("=== LAB 8 DEMONSTRATION ===");

        // 1. Demonstrate Circle
        System.out.println("\n--- Circle Class ---");
        Circle circle = new Circle(5.0);
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Circumference: " + circle.getCircumference());

        // 2. Demonstrate Sphere
        System.out.println("\n--- Sphere Class ---");
        Sphere sphere = new Sphere(5.0);
        System.out.println("Radius: " + sphere.getRadius());
        System.out.println("Volume: " + sphere.getVolume());
        System.out.println("Surface Area: " + sphere.getSurfaceArea());

        // 3. Demonstrate Matrix
        System.out.println("\n--- Matrix Class ---");

        // Create Matrix A (3x4)
        System.out.println("Matrix A (3x4):");
        Matrix matA = new Matrix(3, 4);
        matA.print();

        // Transpose A
        System.out.println("\nTransposed Matrix A:");
        Matrix matAT = matA.transpose();
        matAT.print();

        // Spiral Print
        System.out.println("\nSpiral Print of Matrix A:");
        matA.printSpiral();

        // Create Matrix B for multiplication (must be 4x2 to multiply with 3x4)
        System.out.println("\nMatrix B (4x2):");
        Matrix matB = new Matrix(4, 2);
        matB.print();

        // Multiply A * B
        System.out.println("\nResult of A * B:");
        Matrix matC = matA.multiply(matB);
        if (matC != null) {
            matC.print();
        }
    }
}