/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 *
 * @author Pierina
 */
public class Calificacion_final {
public static void main(String [] args){ 
 String alumno;
 double nota1, nota2, nota3, cf;
 Scanner lectura=new Scanner(System.in);
 System.out.print("Ingrese el nombre del alumno:");
 alumno=lectura.next();
 System.out.print("Ingrese la nota1:");
 nota1=lectura.nextDouble();
 System.out.print("Ingrese la nota2:");
 nota2=lectura.nextDouble();
 System.out.print("Ingrese la nota3:");
 nota3=lectura.nextDouble(); 
 cf=(nota1+nota2+nota3)/3;
 System.out.println("La nota final seria:" +cf);
}    
}

