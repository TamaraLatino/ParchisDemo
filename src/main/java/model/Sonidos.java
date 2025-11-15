/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 *
 * @author tamara
 */
public class Sonidos {

    private Clip musica;

    private Clip cargar(String ruta) {
        try {
            URL u = getClass().getResource(ruta);
            //esta es la forma correcta en java
            //para cargar archivos que stan dentro del proyecto 

            AudioInputStream ais = AudioSystem.getAudioInputStream(u);
//        Es necesario si queres reproducir un archivo de sonido Clip 

            Clip c = AudioSystem.getClip();
            c.open(ais);
            return c;
        }//fin del try 
        catch (Exception e) {
            return null;
        }

    }

    public void musicaFondo() {

        musica = cargar("/sonidos/ditto-audio.wav");
        if (musica != null) {
            musica.loop(Clip.LOOP_CONTINUOUSLY);
        }

    }//fin del metodo

        
    public void musicaFondoPricipal() {
        musica = cargar("/sonidos/ILLIT_Magnetic.wav");
        if (musica != null) {
            musica.stop();
        }
    }

    public void detenerFondo() {
        Clip c = cargar("/sonidos/DetenerFondo.wav");
        if (musica != null) {
            musica.stop();
        }
    }

public void click() {
        Clip c = cargar("/sonidos/Clik.wav");
        if (musica != null) {
            musica.stop();
        }
    }

 

    public void gana() {
        Clip c = cargar("/sonidos/Win.wav");
        if (musica != null) {
            c.start();
        }
    }

    public void pierde() {
        Clip c = cargar("/sonidos/fail.wav");
        if (musica != null) {
            c.start();
        }
    }

}
