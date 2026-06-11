/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.plantilla_examen_extraordinaria_mp485.Modelo;

import java.util.ArrayList;

/**
 *
 * @author rugi2
 */
public class Alumno {

    public Alumno(String nomrbe, int edad, String curso) {
        this.nomrbe = nomrbe;
        this.edad = edad;
        this.curso = curso;
        
    }

    @Override
    public String toString() {
        return "Alumno{" + "nomrbe=" + nomrbe + ", edad=" + edad + ", curso=" + curso + ", calificaciones=" + numeros(calificaciones) + '}';
    }

    public String getNomrbe() {
        return nomrbe;
    }

    public int getEdad() {
        return edad;
    }

    public String getCurso() {
        return curso;
    }

    public ArrayList<Integer> getCalificaciones() {
        return calificaciones;
    }

    public void setNomrbe(String nomrbe) {
        this.nomrbe = nomrbe;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setCalificaciones(ArrayList<Integer> calificaciones) {
        this.calificaciones = calificaciones;
    }
    private String nomrbe;
    private int edad;
    private String curso;
    private ArrayList<Integer> calificaciones = new ArrayList<Integer>();
    
    public String numeros(ArrayList<Integer> calificacion){
     String frase="";
        for (int i=0; i<calificacion.size();i++ ){
      frase= frase + calificacion.get(i) + "/";
      }
        return frase;
    }
}
