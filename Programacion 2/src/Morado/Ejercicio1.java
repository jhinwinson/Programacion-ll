package Morado;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        byte ingreso;
        boolean protectorTieneIva = false; 
        double precioDelProtectorSolar = 40000;
        double iva = 200;

        System.out.println("protector solar ");
    
        if (precioDelProtectorSolar > 20000){
            precioDelProtectorSolar = precioDelProtectorSolar+iva;
            protectorTieneIva = true;
        }
       
        System.out.println("quiere conocer si estos productos tiene iva o estas o estan exentos de este");
        System.out.println("escriba 1 para si y 2 para no ");
        ingreso = read.nextByte();
        if (ingreso == 1){
            System.out.println("precio del protector solar :"+precioDelProtectorSolar);
            System.out.println("iva :"+ protectorTieneIva );
            System.out.println("precio normal "+ (precioDelProtectorSolar-iva));
            System.out.println("iva :"+iva);

        }else{
            System.out.println("finalizado");
        }
        read.close();
    }
}