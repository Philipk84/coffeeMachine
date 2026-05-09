package mantenimientoExistencias;

import java.io.Serializable;

public class ItemInventario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codigo;
    private String nombre;
    private int cantidadDisponible;
    private int minimo;
    private int cantidadReposicion;

    public ItemInventario(String codigo, String nombre, int cantidadDisponible, int minimo, int cantidadReposicion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidadDisponible = cantidadDisponible;
        this.minimo = minimo;
        this.cantidadReposicion = cantidadReposicion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public int getMinimo() {
        return minimo;
    }

    public int getCantidadReposicion() {
        return cantidadReposicion;
    }

    public boolean requiereReposicion() {
        return cantidadDisponible <= minimo;
    }

    public void retirar(int cantidad) {
        if (cantidad <= 0) {
            return;
        }
        if (cantidad > cantidadDisponible) {
            cantidadDisponible = 0;
        } else {
            cantidadDisponible -= cantidad;
        }
    }

    public void abastecer(int cantidad) {
        if (cantidad > 0) {
            cantidadDisponible += cantidad;
        }
    }

    @Override
    public String toString() {
        return "Codigo Item: " + codigo + "\n"+
        "Nombre: " + nombre + "\n"+
        "Cantidad Disponible: " + cantidadDisponible + "\n"+
        "Minimo: " + minimo + "\n"+
        "Cantidad Reposicion: " + cantidadReposicion;
    }
}
