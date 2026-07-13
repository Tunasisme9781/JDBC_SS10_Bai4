public class Cat extends Mammal{
    public Cat() {

    }

    @Override
    public void makeSound() {

        System.out.println("Meo meo");
    }
    public void climbTree(){
        System.out.println(super.getName() + " đang trèo cây!");
    }
    public void eat(){
        System.out.println(super.getName() +" is eating");
    }
    public void eat(String food){
        System.out.println(super.getName() +" is eating "+ food);
    }
    public Cat(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }
}