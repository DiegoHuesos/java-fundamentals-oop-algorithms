import java.io.File;
import java.util.Scanner;

public class MainConecta4 {

    public static void main(String[]args) {
        File miArchivo= new File("Sede.txt");
        String txt="";
        try {
            Scanner lee = new Scanner(miArchivo);
            txt=lee.next();
        }
        catch(Exception e) {
            e.getMessage();
        }


        new ControladorConecta4Tablero(txt);
    }
}
