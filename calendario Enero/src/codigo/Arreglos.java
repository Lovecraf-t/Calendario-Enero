package codigo;

import java.util.Scanner;
import java.io.IOException;
import java.io.File;

public class Arreglos {
    public static int dimension() throws IOException {
        Scanner sc = new Scanner(new File("CalendarioEnero.txt"));
        int tam = 0;
        while(sc.hasNextLine()){
            sc.nextLine();
            tam++;
        }
        sc.close();
        return tam;
    }
    public static int[] llenar(String matriz[][]) throws IOException{
        Scanner sc2 = new Scanner(new File("CalendarioEnero.txt"));
        int vector[] = new int[matriz.length];
        int contador = 0;
        while(sc2.hasNextLine()){
            vector[contador] =sc2.nextInt();
            for(int i =0;i<matriz[0].length;i++){
                matriz[contador][i] = sc2.next();
            }
            contador++;
        }
        return vector;
    }
}
