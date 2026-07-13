import java.util.Scanner;

public class VehicleApp {
    static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[10];
        Vehicle vehicle = new Vehicle();
        vehicles[0] = new Car("Toyota",2020,"Gasoline");
        vehicles[1] = new Motorcycle("Honda",2018,"Gasoline");
        vehicles[2] = new Truck("Volvo",2020,"Diesel");
        do {
            System.out.println("============== VEHICLE MANAGEMENT MENU ==============");
            System.out.println("1. Hiển thị thông tin tất cả phương tiện");
            System.out.println("2. Kiểm tra Overriding: startEngine()");
            System.out.println("3. Kiểm tra Overloading: move()");
            System.out.println("4. Kiểm tra đa hình runtime (mảng Vehicle[])");
            System.out.println("5. Gọi các hành vi đặc trưng theo loại");
            System.out.println("6. Thêm phương tiện mới (Car/Motocycle/Truck)");
            System.out.println("0. Thoát");
            System.out.println("=====================================================");
            System.out.print("Lựa chọn của bạn: ");
            Scanner sc = new Scanner(System.in);
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("--- THÔNG TIN PHƯƠNG TIỆN ---");
                    for (int i = 0; i < vehicles.length; i++) {
                        if (vehicles[i] != null) {
                            System.out.print("[" + i + "] ");

                            // Tự động gọi đúng hàm showInfo() của Car, Motorcycle hoặc Truck
                            vehicles[i].showInfo();

                            System.out.println("\n");
                        }
                    }

                    break;
                case 2:
                    System.out.println("--- OVERRIDING: startEngine() ---");
                    for(int i = 0; i < vehicles.length; i++) {
                        if (vehicles[i] != null) {
                            System.out.print("[" + i + "] ");

                            vehicles[i].startEngine();
                        }
                    }
                    break;
                case 3:
                    System.out.println("--- OVERRIDING: move() ---");
                    vehicle.move();
                    vehicle.move(100);
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    for(int i = 0; i < vehicles.length; i++) {
                        if (vehicles[i] != null) {
                            System.out.print("[" + i + "] ");

                            vehicles[i].startEngine();
                        }
                    }
                    break;
                case 5:
                    System.out.println("--- HÀNH VI ĐẶC TRƯNG CỦA TỪNG LOẠI ---");
                    for(int i = 0; i < vehicles.length; i++) {
                        if (vehicles[i] != null) {
                            if(vehicles[i] instanceof Motorcycle) {
                                System.out.print("[" + i + "] ");
                                ((Motorcycle)vehicles[i]).doWheelie();
                                System.out.println("\n");
                            }
                            if(vehicles[i] instanceof Car) {
                                System.out.print("[" + i + "] ");
                                ((Car)vehicles[i]).openTrunk();
                                ((Car)vehicles[i]).closeTrunk();
                                System.out.println("\n");
                            }
                            if(vehicles[i] instanceof Truck) {
                                System.out.print("[" + i + "] ");
                                ((Truck)vehicles[i]).loadCargo();
                                System.out.println("\n");
                            }
                        }
                    }
                    break;
                case 6:
                    System.out.println("--- THÊM PHƯƠNG TIỆN MỚI ---");
                    System.out.print("Loại (car/motocycle/truck): ");
                    String typeOfVehicel = sc.nextLine();
                    System.out.print("Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("year: ");
                    int year = Integer.parseInt(sc.nextLine());
                    System.out.print("Fuel type: ");
                    String fuel = sc.nextLine();
                    for (int i = 3; i < vehicles.length; i++) {
                        vehicles[i] = new Motorcycle(brand, year, fuel);
                        break;
                    }
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng nhập các số từ 0 đến 6!");
            }

        } while (true);
    }
}
