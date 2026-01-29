import java.io.*;
import java.util.*;

public class Text {
    public static void main(String [] args) throws IOException{ 
        // to declare the file into the class until a line number 
        File myFile = new File ("pokemon.csv");
        Scanner s = new Scanner (myFile);
        String [] pokeLine = new String [10]; 
        int i = 0;
        while (s.hasNext() && i < 10){
            String line = s.nextLine();
            pokeLine [i] = line;
            System.out.println(line);
            i++;
        
       
        }
        s.close();
    }
}