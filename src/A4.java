import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class A4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=0;
        ArrayList<String> palabras=new ArrayList<>();
        System.out.println("Escribe el nombre del fichero que quieres buscar \"sin .txt\": ");
        String ruta=sc.nextLine();
        try(BufferedReader br=new BufferedReader(new FileReader(ruta + ".txt"))){
            String linea;
            while ((linea=br.readLine()) !=null){
                palabras.add(linea);
                count++;
            }
            System.out.println("El fichero contiene " + count + " lineas");

            for (int i=palabras.size()-1;i>=0;i--){
                System.out.println(palabras.get(i));
            }
            System.out.println("Fichero leido de forma exitosa.");

        }catch (FileNotFoundException fn) {
            System.out.println("No se encuentra el fichero");
        }catch (IOException io) {
            System.out.println("Error de E/S: " + io.getMessage());
        }
    }
}
