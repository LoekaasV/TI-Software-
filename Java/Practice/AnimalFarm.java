
class Animal{
    String sound = "";
    String name = "";
}

class Chicken extends Animal{
    String sound = "Cluck";
    String name = "CHICKEN";

    public void makeSound() {
        System.out.println(super.sound); 
    }
}

class Cow extends Animal{
    String sound = "Moooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooo";
    String name = "COW";
    public void makeSound() {
        System.out.println(super.sound); 
    }
}

class Cuckoo extends Animal{
    String sound = "Cuckoo";
    String name = "Cuckoo";

    public void makeSound() {
        System.out.println(super.sound); 
    }
}

class Sheep extends Animal{
    String sound = "MeEeEeEeEeEeh";
    String name = "SHAUN THE SHEEP";

    public void makeSound() {
        System.out.println(super.sound); 
    }
}


public class AnimalFarm {
    
    public static void main(String[] args){

    }
}
