/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Entidades;

/**
 *
 * @author Morena
 */
public class Entidades {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}


package Entidades;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;

/*Artista */

class Artista {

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
        return this.nombre + " " + this.apellido + " - " + this.pais;
    }
}



interface Publicitable {

    int getDuracionConPublicidad();
}

/* Enum----> */

enum GeneroMusical {
    ROCK,
    POP,
    JAZZ,
    ELECTRONICA,
    REGGAETON
}

enum CalidadAudio {
    BAJA,
    MEDIA,
    ALTA
}

enum TipoPodcast {
    TECNOLOGIA,
    ENTRETENIMIENTO,
    EDUCACION
}

enum TipoContenido {
    CANCIONES,
    PODCASTS,
    TODOS
}

/* Contenido*/

abstract class Contenido implements Comparable<Contenido> {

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

    public Contenido(String titulo, int duracion,
            String nombreArtista,
            String apellidoArtista,
            String paisArtista) {

        this(titulo, duracion,
                new Artista(nombreArtista, apellidoArtista, paisArtista));
    }

    public int getLikes() {

        if (this.likes == 0) {
            this.likes = generadorLikes.nextInt(1000000) + 1;
        }

        return this.likes;
    }

    private static String mostrar(Contenido c) {

        return c.titulo + " - "
                + c.artista.getArtista()
                + " - " + c.duracion;
    }

    public static boolean sonIguales(Contenido c1, Contenido c2) {

        boolean retorno = false;

        if (c1.titulo.equals(c2.titulo)
                && Artista.sonIguales(c1.artista, c2.artista)) {

            retorno = true;
        }

        return retorno;
    }

    @Override
    public boolean equals(Object obj) {

        boolean retorno = false;

        if (obj != null && obj instanceof Contenido) {

            Contenido c = (Contenido) obj;

            if (Contenido.sonIguales(this, c)) {
                retorno = true;
            }
        }

        return retorno;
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

/* Cancion */

class Cancion extends Contenido implements Publicitable {

    private GeneroMusical generoMusical;
    private CalidadAudio calidadAudio;

    public Cancion(String titulo,
            int duracion,
            Artista artista,
            GeneroMusical generoMusical,
            CalidadAudio calidadAudio) {

        super(titulo, duracion, artista);

        this.generoMusical = generoMusical;
        this.calidadAudio = calidadAudio;
    }

    @Override
    public int getDuracionConPublicidad() {

        int retorno = this.duracion;

        switch (this.calidadAudio) {

            case BAJA:
                retorno += 30;
                break;

            case MEDIA:
                retorno += 20;
                break;

            case ALTA:
                retorno += 0;
                break;
        }

        return retorno;
    }

    @Override
    public String toString() {

        return super.toString()
                + " | Genero: " + this.generoMusical
                + " | Calidad: " + this.calidadAudio
                + " | Duracion con publicidad: "
                + this.getDuracionConPublicidad();
    }

    @Override
    public boolean equals(Object obj) {

        boolean retorno = false;

        if (super.equals(obj)) {

            Cancion c = (Cancion) obj;

            if (this.generoMusical == c.generoMusical) {

                retorno = true;
            }
        }

        return retorno;
    }
}

/*Podcast*/

class Podcast extends Contenido implements Publicitable {

    private TipoPodcast tipoPodcast;

    public Podcast(String titulo,
            int duracion,
            String nombreArtista,
            String apellidoArtista,
            String paisArtista,
            TipoPodcast tipoPodcast) {

        super(titulo, duracion,
                nombreArtista,
                apellidoArtista,
                paisArtista);

        this.tipoPodcast = tipoPodcast;
    }

    @Override
    public int getDuracionConPublicidad() {

        int retorno = this.duracion;

        switch (this.tipoPodcast) {

            case TECNOLOGIA:
                retorno += 60;
                break;

            case ENTRETENIMIENTO:
                retorno += 45;
                break;

            case EDUCACION:
                retorno += 20;
                break;
        }

        return retorno;
    }

    @Override
    public String toString() {

        return super.toString()
                + " | Tipo Podcast: " + this.tipoPodcast
                + " | Duracion con publicidad: "
                + this.getDuracionConPublicidad();
    }

    @Override
    public boolean equals(Object obj) {

        boolean retorno = false;

        if (super.equals(obj)) {

            Podcast p = (Podcast) obj;

            if (this.tipoPodcast == p.tipoPodcast) {

                retorno = true;
            }
        }

        return retorno;
    }
}

/* BibliotecaSteaming */

class BibliotecaStreaming {

    private int capacidad;
    private Collection<Contenido> contenidos;

    public BibliotecaStreaming() {

        this.capacidad = 3;
        this.contenidos = new ArrayList<>();
    }

    public BibliotecaStreaming(int capacidad) {

        this.capacidad = capacidad;
        this.contenidos = new ArrayList<>();
    }

    private boolean sonIguales(Contenido c) {

        boolean retorno = false;

        for (Contenido aux : this.contenidos) {

            if (aux.equals(c)) {

                retorno = true;
                break;
            }
        }

        return retorno;
    }

    public void agregar(Contenido c) {

        if (this.contenidos.size() < this.capacidad) {

            if (!this.sonIguales(c)) {

                this.contenidos.add(c);
                System.out.println("Contenido agregado");

            } else {

                System.out.println("Contenido repetido");
            }

        } else {

            System.out.println("No hay lugar en la biblioteca");
        }
    }

    private int getDuracionContenido(TipoContenido tipo) {

        int acumulador = 0;

        switch (tipo) {

            case CANCIONES:

                acumulador = this.getDuracionCanciones();
                break;

            case PODCASTS:

                acumulador = this.getDuracionPodcasts();
                break;

            case TODOS:

                acumulador = this.getDuracionTotal();
                break;
        }

        return acumulador;
    }

    private int getDuracionCanciones() {

        int acumulador = 0;

        for (Contenido c : this.contenidos) {

            if (c instanceof Cancion) {

                acumulador += ((Cancion) c)
                        .getDuracionConPublicidad();
            }
        }

        return acumulador;
    }

    private int getDuracionPodcasts() {

        int acumulador = 0;

        for (Contenido c : this.contenidos) {

            if (c instanceof Podcast) {

                acumulador += ((Podcast) c)
                        .getDuracionConPublicidad();
            }
        }

        return acumulador;
    }

    private int getDuracionTotal() {

        return this.getDuracionCanciones()
                + this.getDuracionPodcasts();
    }

    private void ordenar() {

        ArrayList<Contenido> lista =
                (ArrayList<Contenido>) this.contenidos;

        Collections.sort(lista);
    }

    @Override
    public String toString() {

        this.ordenar();

        String retorno = "";

        retorno += "Cantidad de contenidos: "
                + this.contenidos.size() + "\n\n";

        for (Contenido c : this.contenidos) {

            retorno += c.toString() + "\n";
        }

        retorno += "\nDuracion canciones: "
                + this.getDuracionContenido(TipoContenido.CANCIONES);

        retorno += "\nDuracion podcasts: "
                + this.getDuracionContenido(TipoContenido.PODCASTS);

        retorno += "\nDuracion total: "
                + this.getDuracionContenido(TipoContenido.TODOS);

        return retorno;
    }
}

/* =========================
            MAIN
========================= */

public class Principal {

    public static void main(String[] args) {

        BibliotecaStreaming miBiblioteca = new BibliotecaStreaming(5);

        Artista a1 = new Artista("Paul", "McCartney", "Reino Unido");
        Artista a2 = new Artista("Michael", "Jackson", "Estados Unidos");
        Artista a3 = new Artista("Daddy", "Yankee", "Puerto Rico");

        Cancion c1 = new Cancion("Hey Jude", 426, a1,
                GeneroMusical.ROCK, CalidadAudio.ALTA);

        Cancion c2 = new Cancion("Thriller", 360, a2,
                GeneroMusical.POP, CalidadAudio.MEDIA);

        Cancion c3 = new Cancion("Gasolina", 240, a3,
                GeneroMusical.REGGAETON, CalidadAudio.BAJA);

        Podcast p1 = new Podcast("Código Moderno", 3600,
                "Lucas", "Perez", "Argentina",
                TipoPodcast.TECNOLOGIA);

        Podcast p2 = new Podcast("Charlas del Futuro", 2700,
                "Santiago", "Lopez", "Chile",
                TipoPodcast.ENTRETENIMIENTO);

        Podcast p3 = new Podcast("Aprendiendo Java", 1800,
                "Facundo", "Rocha", "Argentina",
                TipoPodcast.EDUCACION);

        miBiblioteca.agregar(c1);
        miBiblioteca.agregar(p1);
        miBiblioteca.agregar(c2);

        System.out.println("");
        System.out.println("Intentando agregar contenido repetido...");

        Cancion c4 = new Cancion("Hey Jude", 426, a1,
                GeneroMusical.ROCK, CalidadAudio.ALTA);

        miBiblioteca.agregar(c4);

        miBiblioteca.agregar(p2);
        miBiblioteca.agregar(c3);

        System.out.println("");
        System.out.println("Intentando agregar contenido sin lugar...");

        miBiblioteca.agregar(p3);

        Podcast p4 = new Podcast("Código Moderno", 3600,
                "Lucas", "Perez", "Argentina",
                TipoPodcast.TECNOLOGIA);

        System.out.println("");
        System.out.println("Pruebas equals:");

        System.out.println(c1.equals(c1));
        System.out.println(c1.equals(c4));
        System.out.println(c1.equals(c2));
        System.out.println(p1.equals(p3));
        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p4));

        System.out.println("");
        System.out.println("Información de la Biblioteca:\n");

        System.out.println(miBiblioteca);
    }
}
