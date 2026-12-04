import java.util.Scanner;

class Shape {
    public double getVolume() {
        return 0;
    }
}

class Cuboid extends Shape {
    private double side1;
    private double side2;
    private double side3;

    public Cuboid(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getVolume() {
        return side1 * side2 * side3;
    }
}

class Triangular_Prism extends Shape {
    private double side1;
    private double side2;
    private double side3;

    public Triangular_Prism(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getVolume() {
        return 0.5 * side1 * side2 * side3;
    }
}

class main3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        System.out.print("Enter the first side of the shape: ");
        double side1 = scanner.nextDouble();

        System.out.print("Enter the second side of the shape: ");
        double side2 = scanner.nextDouble();

        System.out.print("Enter the third side of the shape: ");
        double side3 = scanner.nextDouble();

        Shape[] shapes = new Shape[2]; 
        shapes[0] = new Cuboid(side1, side2, side3);
        shapes[1] = new Triangular_Prism(side1, side2, side3);

        System.out.println("The volume of the cuboid is: " + shapes[0].getVolume());
        System.out.println("The volume of the triangular prism is: " + shapes[1].getVolume());

        scanner.close();
    }
}
