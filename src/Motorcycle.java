public class Motorcycle extends MotorVehicle {

    @Override
    public void startEngine() {
        System.out.println("🛵 Xe máy: Nhấn nút đề... Brưm brưm!");
    }

    public Motorcycle(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }
    public void showInfo() {
        super.showInfo();
    }

    public void doWheelie(){
        System.out.println("🛵 Gạt số, vít ga, nhấc đầu... Xe máy đang bốc đầu bằng 1 bánh!");
    }
}
