/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaalquilerairbnb.repositorio;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Cristhian Navarro
 */
public class RepositorioGenerico<T> {
    
    private final List<T> elementos = new ArrayList<>();

    public void agregar(T elemento) {
        elementos.add(elemento);
    }

    public boolean eliminar(T elemento) {
        return elementos.remove(elemento);
    }

    public List<T> listarTodos() {
        return new ArrayList<>(elementos);
    }
}

