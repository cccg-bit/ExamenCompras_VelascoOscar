/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examencompras_velascooscar;

/**
 *
 * @author mauri
 */
import java.util.Scanner;
public class ExamenCompras_VelascoOscar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Digite el valor de la compra");
        double compra = scan.nextInt();      
        
        System.out.println("Digite la cantidad de  productos");
        int cantidad = scan.nextInt();
 
        if (compra>0){
            System.out.println("El valor de la compra es:"+compra);
        }
        
        double Descuento;
        Descuento = calcularDescuento(compra);
        System.out.println("El descuento es:"+Descuento);
        
        double valorfinal;
        valorfinal = valorFinal(compra,Descuento);
        System.out.println("El valor final a pagar es:"+valorfinal);
        
        String clasificacion;
        clasificacion = clasificarCompra(cantidad);
        System.out.println(clasificacion);
 }
    public static double calcularDescuento(double a){
     double descuento = 0;
        if (a>=100000){
      descuento = a*0.15;
     }
        return descuento;        
    }
    
    public static double valorFinal(double a, double b){
    double valorfinal;
    valorfinal=a-b;
    return valorfinal;
    }
    
    public static String clasificarCompra(int a){
        String clasificacion;
        if (a>=5){
            clasificacion = "La compra es grande";
        }
        else{
            clasificacion = "La compra es pequeña";
        }
        return clasificacion;
    }
         
    }
    
    
