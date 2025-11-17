import java.util.Scanner;

class Rectangle {
    double length;
    double width;

    Rectangle(double l, double w) {
        this.length = l;
        this.width = w;
    }

    double calculateArea() {
        return length * width;
    }
}

public class Activity5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        Rectangle r = new Rectangle(length, width);

        System.out.println("Area = " + r.calculateArea());
    }
}