/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Morena
 */
public class Contenido {
    
}

package Entidades;

import java.util.Random;

public abstract class Contenido implements Comparable<Contenido> {

    protected Artista artista;
    protected String titulo;
    protected int duracion;
    protected int likes;

    protected static Random generadorLikes;

    static {
        generadorLikes = new Random();
    }

    public Contenido(String titulo, int duracion, Artista artista) {

        this.titulo = titulo;
        this.duracion = duracion;
        this.artista = artista;
    }

    public Contenido(String titulo,
            int duracion,
            String nombreArtista,
            String apellidoArtista,
            String paisArtista) {

        this(titulo, duracion,
                new Artista(nombreArtista,
                        apellidoArtista,
                        paisArtista));
    }

    public int getLikes() {

        if (this.likes == 0) {

            this.likes = generadorLikes.nextInt(1000000) + 1;
        }

        return this.likes;
    }

    public static boolean sonIguales(Contenido c1, Contenido c2) {

        return c1.titulo.equals(c2.titulo)
                && Artista.sonIguales(c1.artista, c2.artista);
    }

    @Override
    public boolean equals(Object obj) {

        if (obj != null && obj instanceof Contenido) {

            Contenido c = (Contenido) obj;

            return Contenido.sonIguales(this, c);
        }

        return false;
    }

    @Override
    public String toString() {

        return "Titulo: " + this.titulo
                + " | Artista: " + this.artista.getArtista()
                + " | Likes: " + this.getLikes();
    }

    @Override
    public int compareTo(Contenido c) {

        int retorno;

        retorno = this.artista.getApellido()
                .compareTo(c.artista.getApellido());

        if (retorno == 0) {

            retorno = this.artista.getNombre()
                    .compareTo(c.artista.getNombre());

            if (retorno == 0) {

                retorno = this.titulo.compareTo(c.titulo);
            }
        }

        return retorno;
    }
}






