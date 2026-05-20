/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Morena
 */
public class Artista {
    
}
package Entidades;

public class Artista {

    private String nombre;
    private String apellido;
    private String pais;

    public Artista(String nombre, String apellido, String pais) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.pais = pais;
    }

    public static boolean sonIguales(Artista a1, Artista a2) {

        boolean retorno = false;

        if (a1.nombre.equals(a2.nombre)
                && a1.apellido.equals(a2.apellido)
                && a1.pais.equals(a2.pais)) {

            retorno = true;
        }

        return retorno;
    }

    public String getNombre() {

        return this.nombre;
    }

    public String getApellido() {

        return this.apellido;
    }

    public String getArtista() {

        return this.nombre + " "
                + this.apellido
                + " - "
                + this.pais;
    }
}