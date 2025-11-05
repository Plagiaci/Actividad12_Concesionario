
package controlador;

import java.util.ArrayList;
import modelo.Vehiculo;

/**
 *
 * @author Duoc
 */
public class ListaVehiculo {
    
    private ArrayList<Vehiculo> lista = new ArrayList<>();

    public ListaVehiculo() {
    }
    
    
    
    public boolean GuardarVehiculo(Vehiculo v){
        for (Vehiculo vehiculo : lista) {
            if (vehiculo.getPatente()==v.getPatente()) {
                System.out.println("Patente repetida");
                return false;
            }
        }
        lista.add(v);
        return true;
    }
    
  

    
    public void ModificarVehiculo(){
        
    }
    
    public void ListarVehiculos(){
        
    }
    
}
