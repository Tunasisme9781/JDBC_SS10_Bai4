public  class Vehicle {
    private String brand;
    private int year;

    public Vehicle() {
    }

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void showInfo() {
        System.out.print("Hãng: " + brand + "      |      Năm sản xuất: " + year);
    }



    public  void startEngine(){
        System.out.println("Start Engine");
    };

    public void move(){
        System.out.println("Move Vehicle");
    };
    public void move(int speed){
        System.out.println("Move Vehicle with Speed: " + speed +"(km/h)");
    }
}
