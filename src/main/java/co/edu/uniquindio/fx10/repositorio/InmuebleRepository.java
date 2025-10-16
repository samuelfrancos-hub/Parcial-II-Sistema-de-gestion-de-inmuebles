package co.edu.uniquindio.fx10.repositorio;

import co.edu.uniquindio.fx10.modelo.Inmueble;

import java.util.ArrayList;

/**
 * Repositorio centralizado para gestionar los productos
 * Singleton para garantizar una única instancia en toda la aplicación
 */
public class InmuebleRepository {
    private static InmuebleRepository instancia;
    private ArrayList<Inmueble> inmuebles;

    private InmuebleRepository() {
        inmuebles = new ArrayList<>();
        cargarDatosEjemplo();
    }

    /**
     * Obtiene la instancia única del repositorio
     */
    public static InmuebleRepository getInstancia() {
        if (instancia == null) {
            instancia = new InmuebleRepository();
        }
        return instancia;
    }

    /**
     * Carga algunos productos de ejemplo
     */
    private void cargarDatosEjemplo() {
        inmuebles.add(new Inmueble("Finca", "Armenia", "20", "1", 100000000));

    }

    /**
     * Obtiene todos los productos
     */
    public ArrayList<Inmueble> getInmuebles() {
        return inmuebles;
    }

    /**
     * Agrega un nuevo producto
     */
    public void agregarInmueble(Inmueble inmueble) {
        inmuebles.add(inmueble);
    }

    /**
     * Elimina un producto
     */
    public boolean eliminarInmueble(Inmueble inmueble) {
        return inmuebles.remove(inmueble);
    }

    /**
     * Obtiene la cantidad de productos
     */
    public int getCantidadProductos() {
        return inmuebles.size();
    }
}

