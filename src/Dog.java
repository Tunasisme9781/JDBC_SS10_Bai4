public class Dog extends Mammal{
    public Dog() {

    }

    @Override
    public void makeSound() {

        System.out.println("Gâu gâu");
    }
    public void fetchBall(){
        System.out.println(super.getName() + " đang chạy đi nhặt bóng!");
    }

    public void eat(){
        System.out.println(super.getName() +" is eating");
    }
    public void eat(String food){
        System.out.println(super.getName() +" is eating "+ food);
    }

    public Dog(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }
}