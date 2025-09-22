import java.io.*;
import java.util.Scanner;

public class A3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0;
        System.out.println("Escribe el nombre del fichero que deseas \"sin .txt\": ");
        String ruta=sc.nextLine();
        try(BufferedReader br=new BufferedReader(new FileReader(ruta + ".txt"))){
            while (br.readLine() !=null){
                count++;
            }
            System.out.println("Tiene " + count + " lineas");
            System.out.println("Archivo leido de forma exitosa.");

        }catch (FileNotFoundException fn) {
            System.out.println("No se encuentra el fichero");
        }catch (IOException io) {
            System.out.println("Error de E/S: " + io.getMessage());
        }
    }
}
