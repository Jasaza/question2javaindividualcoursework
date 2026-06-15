public class Triangle extends Shape {
    private double side1;
    private double side2;
    private double side3;

    public Triangle() {
        super();
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }

    public Triangle(double side1, double side2, double side3) throws InvalidShapeException {
        super();
        validateSides(side1, side2, side3);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public Triangle(double side1, double side2, double side3, String color, boolean filled) throws InvalidShapeException {
        super(color, filled);
        validateSides(side1, side2, side3);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    private void validateSides(double side1, double side2, double side3) throws InvalidShapeException {
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new InvalidShapeException("All sides must be positive");
        }
        
        // Check triangle inequality: sum of any two sides must be greater than the third side
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new InvalidShapeException("Invalid triangle: violates triangle inequality");
        }
    }

    public double getSide1() {
        return side1;
    }

    public void setSide1(double side1) throws InvalidShapeException {
        validateSides(side1, this.side2, this.side3);
        this.side1 = side1;
    }

    public double getSide2() {
        return side2;
    }

    public void setSide2(double side2) throws InvalidShapeException {
        validateSides(this.side1, side2, this.side3);
        this.side2 = side2;
    }

    public double getSide3() {
        return side3;
    }

    public void setSide3(double side3) throws InvalidShapeException {
        validateSides(this.side1, this.side2, side3);
        this.side3 = side3;
    }

    @Override
    public double getArea() {
        // Using Heron's formula
        double s = (side1 + side2 + side3) / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public void resize(double factor) throws InvalidShapeException {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive");
        }
        this.side1 *= factor;
        this.side2 *= factor;
        this.side3 *= factor;
    }

    @Override
    public String toString() {
        return "Triangle[side1=" + side1 + ", side2=" + side2 + ", side3=" + side3 + 
               ", color=" + color + ", filled=" + filled + "]";
    }
}