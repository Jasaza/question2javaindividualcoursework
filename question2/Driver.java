public class Driver {
    public static void main(String[] args) {
        // Demonstrate catching InvalidShapeException when creating an invalid triangle
        try {
            // This will throw an exception because it violates the triangle inequality
            Triangle invalidTriangle = new Triangle(1, 2, 5);
        } catch (InvalidShapeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        // Create valid shapes
        try {
            Shape[] shapes = {
                new Circle(5.0, "red", true),
                new Rectangle(4.0, 6.0, "blue", false),
                new Triangle(3.0, 4.0, 5.0, "green", true),
                new Circle(3.0),
                new Rectangle(2.0, 8.0)
            };

            System.out.println("Printing areas of all shapes:");
            printAreas(shapes);

            System.out.println("\nLargest shape:");
            Shape largestShape = largest(shapes);
            if (largestShape != null) {
                System.out.println(largestShape.toString() + " with area: " + largestShape.getArea());
            }

            // Demonstrate resizing
         // Demonstrate resizing
        System.out.println("\nResizing shapes by factor of 2:");
        
        for (Shape shape : shapes) {
            try {
                double originalArea = shape.getArea();
                shape.resize(2.0);
                double newArea = shape.getArea();
                
                // Humanized output – no brackets or arrows
                System.out.printf("The %s area changed from %.2f to %.2f.%n",
                        shape.getClass().getSimpleName(), originalArea, newArea);
            } catch (InvalidShapeException e) {
                System.out.println("Could not resize " + shape.getClass().getSimpleName() +
                                ": " + e.getMessage());
            }
        }
                } catch (InvalidShapeException e) {
            System.out.println("Error creating shape: " + e.getMessage());
        }

    }
    

    // Method to print areas of all shapes using dynamic binding
    public static void printAreas(Shape[] shapes) {
        for (int i = 0; i < shapes.length; i++) {
            if (shapes[i] != null) {
                // This demonstrates dynamic binding - the correct getArea() method
                // is called based on the actual object type at runtime
                System.out.println(shapes[i].getClass().getSimpleName() + " area: " + shapes[i].getArea());
            }
        }
    }

    // Method to find the shape with the largest area
    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape largestShape = null;
        double maxArea = -1;

        for (Shape shape : shapes) {
            if (shape != null) {
                double area = shape.getArea();
                if (area > maxArea) {
                    maxArea = area;
                    largestShape = shape;
                }
            }
        }

        return largestShape;
    }
}
