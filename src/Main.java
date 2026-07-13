public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        double maxArea = r1.getArea();
        if (r2.getArea() > maxArea) {
            maxArea = r2.getArea();
        }
        if (r3.getArea() > maxArea) {
            maxArea = r3.getArea();
        }

        System.out.println("Dien tich lon nhat la: " + maxArea);

        int count = 0;
        if (r1.getArea() == maxArea) count++;
        if (r2.getArea() == maxArea) count++;
        if (r3.getArea() == maxArea) count++;

        if (count > 1) {
            System.out.println("Co nhieu hinh co cung dien tich lon nhat:");
            if (r1.getArea() == maxArea) System.out.println("-> " + r1);
            if (r2.getArea() == maxArea) System.out.println("-> " + r2);
            if (r3.getArea() == maxArea) System.out.println("-> " + r3);
        } else {
            System.out.println("Hinh chu nhat co dien tich lon nhat la:");
            if (r1.getArea() == maxArea) System.out.println(r1);
            else if (r2.getArea() == maxArea) System.out.println(r2);
            else if (r3.getArea() == maxArea) System.out.println(r3);
        }
    }
}