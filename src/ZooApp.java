import java.util.Scanner;

public class ZooApp {
    public static void main(String[] args) {
        Animal[] animals = new Animal[10];
        Animal animal = new Animal();
        Animal dog1 = new Dog();
        Animal cat1 = new Cat();
        Animal elephant1 = new Elephant();
        animals[0] = new Dog("Dog", 10, true);
        animals[1] = new Cat("Cat", 8, true);
        animals[2] = new Elephant("Elephant", 7, true);
        do {
            System.out.println("=============== ZOO MANAGEMENT MENU ===============");
            System.out.println("1. Tạo đối tượng và hiển thị thông tin (kế thừa + super)");
            System.out.println("2. Kiểm tra Overriding: gọi makeSound() của từng con vật");
            System.out.println("3. Kiểm tra Overloading: gọi eat() và eat(String)");
            System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
            System.out.println("5. Gọi phương thức đặc trưng của từng loài");
            System.out.println("0. Thoát chương trình");
            System.out.println("==================================================)");
            System.out.print("Lựa chọn của bạn: ");
            Scanner sc = new Scanner(System.in);
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 0:
                    System.out.println("Thoát chương trình...");
                    System.exit(0);
                    default:
                        System.err.println("Chỉ chọn các số (0,1,2,3,4,5) để thao tác!");
                case 1:
                    System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            animals[i].showInfo();
                        }
                    }
                    break;
                case 2:
                    System.out.println("--- OVERRIDING: makeSound() ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            if(animals[i] instanceof Dog) {
                                animals[i].makeSound();
                            }
                            if(animals[i] instanceof Cat) {
                                animals[i].makeSound();
                            }
                            if(animals[i] instanceof Elephant) {
                                animals[i].makeSound();
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.println("--- OVERLOADING: eat() ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            if(animals[i] instanceof Dog) {
                                animals[i].eat();
                                animals[i].eat("meat");
                            }
                            if(animals[i] instanceof Cat) {
                                animals[i].eat("fish");
                            }
                            if(animals[i] instanceof Elephant) {
                                animals[i].eat();
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    animal.makeSound();
                    dog1.makeSound();
                    cat1.makeSound();
                    elephant1.makeSound();
                    break;
                case 5:
                    System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            if(animals[i] instanceof Dog) {
                                ((Dog) animals[i]).fetchBall();
                            }
                            if(animals[i] instanceof Cat) {
                                ((Cat)animals[i]).climbTree();
                            }
                            if(animals[i] instanceof Elephant) {
                                ((Elephant)animals[i]).sprayWater();
                            }
                        }
                    }
                    break;
            }

        } while (true);
    }
}