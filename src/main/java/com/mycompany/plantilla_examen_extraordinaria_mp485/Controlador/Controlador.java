/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.plantilla_examen_extraordinaria_mp485.Controlador;

import com.mycompany.plantilla_examen_extraordinaria_mp485.Modelo.Alumno;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author rugi2
 */
public class Controlador {
   public static ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
   
   public static void inicio(String[] args) {
    ArrayList<Integer> notas = new ArrayList<Integer>();
    notas.add(10);
    notas.add(9);
    notas.add(8);
    ArrayList<Integer> notas2 = new ArrayList<Integer>();
    notas2.add(7);
    notas2.add(6);
    notas2.add(8);
    Alumno alumno1 = new Alumno("Sergio",18,"Dam");
    alumno1.setCalificaciones(notas);
    
    Alumno alumno2 = new Alumno("Manuel",20,"Daw");
    alumno2.setCalificaciones(notas2);
    
    alumnos.add(alumno1);
    alumnos.add(alumno2);
    
   
    }
   
   public static String media(String nombre){
     int media=0;
     String texto="";
       for(int i = 0; i<alumnos.size();i++){
         Alumno p = alumnos.get(i);
      if(p.getNomrbe().equals(nombre)){
          for(int y = 0; y<p.getCalificaciones().size();y++){
          media = media + p.getCalificaciones().get(y);
          }
         int media2 = media/(p.getCalificaciones().size());
         texto = ""+ media2;
         
     }
     }
       return texto;
   }
   
   public static void insertar(String nombre,String curso, int edad, String notas){
   Alumno p = new Alumno(nombre,edad,curso);
   p.setCalificaciones(cambio(notas));
   
   // Aquí irian las comprobaciones de que si existe o no pero no las hago por falta de tiempo
  
   alumnos.add(p);
       
   }
  
   public static ArrayList<Integer> cambio (String notas){
    String [] datos = notas.split("/");
    ArrayList<Integer> notas2 = new ArrayList<Integer>();
    for(int i = 0; i<=(notas.length()-1);i++){
    int cambios = Integer.parseInt(datos[i]);
        notas2.add(cambios);    
    }
    return notas2;
   }
   
}
