/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import java.util.ArrayList;
import Clases.Vehiculos;

public class ListadoVehiculos {

    private ArrayList<Vehiculos> lista = new ArrayList<>();

    public ListadoVehiculos() {
    }

    public boolean agregrarVehiculo(Vehiculos v) {
        for (Vehiculos vehiculos : lista) {
            if (vehiculos.getPatente() == v.getPatente()) {
                System.out.println("Vehículo ya registrado");
                return false;
            }
        }
        lista.add(v);
        System.out.println("Vehículo registrado");
        return true;
    }
    
    public void listarLista(){
        for (Vehiculos vehiculos : lista) {
            System.out.println(vehiculos);
        }
    }
    
    public boolean eliminarVehiculo(Vehiculos v) {
        for (Vehiculos vehiculos : lista) {
            if (vehiculos.getPatente() == v.getPatente()) {
                lista.remove(v);
                System.out.println("Vehículo eliminado");
                return true;
            }
        }
        System.out.println("Vehículo no existente");
        return false;
    }
    
    
}
