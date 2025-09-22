import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class A5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> palabras=new ArrayList<>();
        System.out.println("Escribe el nombre del fichero que quieres buscar \"sin .txt\": ");
        String ruta=sc.nextLine();
        try(BufferedReader br=new BufferedReader(new FileReader(ruta + ".txt"));
            BufferedWriter bri=new BufferedWriter(new FileWriter("src/salida.txt"))){
            String linea;
            while ((linea=br.readLine()) !=null){
                palabras.add(linea);
            }
            System.out.println("El archivo fue leido correctamente.");
            for (int i=palabras.size()-1;i>=0;i--){
                bri.write(palabras.get(i));
                bri.newLine();
            }
            System.out.println("El fichero se escrito de forma exitosa.");
        }catch (FileNotFoundException fn) {
            System.out.println("No se encuentra el fichero");
        }catch (IOException io) {
            System.out.println("Error de E/S: " + io.getMessage());
        }
    }
}
