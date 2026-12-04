import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class inputValidationPrac {
    
    public static void inputName(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        if (name.length() < 2) {
            throw new IllegalArgumentException("Name must have more than 2 letters.");
        }

        if (name.length() > 50){
            throw new IllegalArgumentException("Name cannot have more than 50 letters");
        }
        
    }

    public static void inputHomeNum(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your home number: ");
        while(!input.hasNextInt()){
            System.out.println("Please input a number!");
            input.nextLine();
        }
        int homeNum = input.nextInt();
        if (homeNum < 1) {
            throw new IllegalArgumentException("House number cannot be 0 or negative!");
        }
        if (homeNum > 9999) {
            throw new IllegalArgumentException("House number cannot be higher than 9999!");
        }
        
    }

    public static void inputZipCode(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your zip code: ");
        String zipCode = input.nextLine();
        Pattern pattern = Pattern.compile("[1-9][0-9]{3} ?[a-zA-Z]{2}");
        Matcher matcher = pattern.matcher(zipCode);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Zip code incorrect!");
        } 
    }

    public static void main (String[] args){
        try {
            inputName();
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());   
        }
        try {
            inputHomeNum();
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try {
            inputZipCode();
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
