class Person{
    String firstName;
    String lastName;

    void putFirstName(String name){
        firstName = name;
    }

    void putLastName(String name){
        lastName = name;
    }

    void printFullName(){
        System.out.println(firstName + " " + lastName);
    }
}

class Teach extends Person{
    int teachNum = 0;
    String stName = firstName;
    String ndName = lastName;


}
class Student extends Person{
    Student(){
        super(Person);
    }
    int studentNum = 0;
    String stName = firstName;
    String ndName = lastName;
}



public class idkanymore {
    public static void main(String[] args){

    }
}
