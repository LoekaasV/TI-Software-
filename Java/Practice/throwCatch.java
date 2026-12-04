import java.io.FileReader;
import java.io.IOException;


public class throwCatch {

    public static void openFile() throws IOException{
        FileReader file = new FileReader("File.txt");
    }
    public static void main(String[] args){
        try {
            openFile();
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
