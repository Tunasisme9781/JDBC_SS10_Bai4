public class Car extends MotorVehicle {
    @Override
    public void startEngine(){
        System.out.println("🛵 Ô tô: Nhấn nút đề... Brưm brưm!");
    }
    public void openTrunk(){
        System.out.println("🚗 Cốp xe ô tô đã được mở tự động!");
    }
    public void closeTrunk(){
        System.out.println("🚗 Cốp xe ô tô đã được đóng tự động!");
    }

    public Car(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }

    @Override
    public void showInfo() {
        super.showInfo();
    }
}
