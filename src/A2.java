import java.io.*;
import java.util.Scanner;

public class A2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta;
        System.out.println("Diga la ruta del fichero o el nombre si se encuentra de forma local.");
        ruta = sc.nextLine();
        try {
            BufferedReader fich = new BufferedReader(new FileReader(ruta));
            String linea;
            int count = 0;
            while ((linea = fich.readLine()) != null){
                System.out.println(linea);
                count++;
                if (count == 24){
                    System.out.print("Pulsa \"Intro\" para continuar.");
                    sc.nextLine();
                    count = 0;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        }catch (IOException e) {
            System.out.println("Error archivo se puede leer.");
        }
    }
}
