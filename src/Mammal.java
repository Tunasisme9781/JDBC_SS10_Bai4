class Mammal extends Animal {
    private boolean hasFur;

    public Mammal() {
    }

    public Mammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    public boolean isHasFur() {
        return hasFur;
    }

    public void setHasFur(boolean hasFur) {
        this.hasFur = hasFur;
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("Has Fur? " + this.hasFur);
    }
}