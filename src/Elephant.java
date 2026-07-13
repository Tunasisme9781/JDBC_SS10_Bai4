public class Elephant extends Mammal{
    public Elephant() {

    }

    @Override
    public void makeSound() {

        System.out.println("Tiếng voi kêu");
    }
    public void sprayWater(){
        System.out.println(super.getName() + " đang uống nước!");
    }
    public void eat(){
        System.out.println(super.getName() +" is eating");
    }
    public void eat(String food){
        System.out.println(super.getName() +" is eating "+ food);
    }
    public Elephant(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }
}