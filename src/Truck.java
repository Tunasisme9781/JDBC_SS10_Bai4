public class Truck extends MotorVehicle{
    @Override
    public void startEngine() {
        System.out.println("🛵 Xe tải: Nhấn nút đề... Brưm brưm!");

    }
    public void loadCargo() {
        System.out.println("🚛 Xe tải: Đang bốc xếp hàng hóa lên thùng xe phía sau!");
    }

    public Truck(String brand, int year, String fuelType) {
        super(brand, year, fuelType);
    }
    public void showInfo() {
        super.showInfo();
    }
}
