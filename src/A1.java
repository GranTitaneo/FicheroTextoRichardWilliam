import java.io.*;
import java.util.Objects;
import java.util.Scanner;

public class A1 {
    public static void main(String[] args) {
        try {
            String frase="";
            Scanner sc = new Scanner(System.in);
            BufferedWriter fich = new BufferedWriter(new FileWriter("Fichero.txt"));
            System.out.println("Escribe SALIR para abandonar.");
            System.out.println("Escribe tu frase.");
            while (!Objects.equals(frase.toUpperCase(), "SALIR")) {
                frase = sc.nextLine();
                fich.newLine();
                fich.write(frase);
            }
            fich.close();
        } catch (IOException e){
            System.out.println("Error - " + e);
        }
    }
}
