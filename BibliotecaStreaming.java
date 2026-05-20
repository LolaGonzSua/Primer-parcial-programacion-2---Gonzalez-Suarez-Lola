/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Morena
 */
public class BibliotecaStreaming {
    
}

package Entidades;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class BibliotecaStreaming {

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




