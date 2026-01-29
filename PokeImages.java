import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class PokeImages {
    private static String filename = "pokemon.csv";
    private static String[] pokemonLines = new String[152];

    public static int readFile() throws IOException {
        File myFile = new File(filename);
        Scanner scan = new Scanner(myFile);
        int i = 0;

        while (scan.hasNextLine() && i < 152){
            String line = scan.nextLine();
            pokemonLines[i] = line;
            i++;
        }
        scan.close();
        return i;
    }
    public static void main(String [] args) throws IOException {
        
        System.out.println(readFile());
    }    
}
