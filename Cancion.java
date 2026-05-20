/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Morena
 */
public class Cancion {
    
}
package Entidades;

public class Cancion extends Contenido implements Publicitable {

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