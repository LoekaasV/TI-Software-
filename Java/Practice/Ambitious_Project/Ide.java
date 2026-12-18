import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;



class Interpreter{
    void inter(List<String> list){
        for(int i = 0; i < list.size(); i++){
            switch(list.get(termInput.line)){
                case "PRINT":
                    String textOUT = list.get(termInput.line + 1);
                    System.out.println(textOUT);
                    
                    
            }
            termInput.line++;
        }
    }
}

class termInput{
    Scanner termInHand = new Scanner(System.in);
    static int line = 0;
}



public class Ide {
    public static void main(String[] args) {{
        termInput terminal = new termInput();
        boolean running = true;
        List<String> lines = new ArrayList<>();
        Interpreter interp = new Interpreter();

        
        while (running){
            String inTerm = terminal.termInHand.nextLine();
            lines.add(inTerm);
            switch(inTerm){
                case "END":
                    running = false;
                    break;
            }
        }
        for(int i = 0; i < lines.size() * 10; i++){
            System.out.println("");
        }
        System.out.println("--------------------TERMINAL OUTPUT--------------------");
        interp.inter(lines);
    }
    
    }
}
