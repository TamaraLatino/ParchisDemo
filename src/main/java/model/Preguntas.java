/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author tamara
 */
public class Preguntas {

    private Random random = new Random();

    private String[][] facil = {{"System.out.println imprime en pantalla?", "V"},
    {"System.out.println imprime en pantalla?", "V"},//la ultima pregunta del arreglo
};
    //hacer mas preguntas

    private String[][] media = {{"System.out.println imprime en pantalla?", "V"}};
    //hacer mas preguntas

    private String[][] dificil = {{"System.out.println imprime en pantalla?", "V"}};
    //hacer mas preguntas

    public boolean preguntaVF(int dificultad) {
        String[][] banco;
        if (dificultad == 1) {
            banco = facil;
        } else if (dificultad == 2) {
            banco = media;
        } else {
            banco = dificil;
        }

        //
        int indice = random.nextInt(banco.length);
        String pregunta = banco[indice][0];
        String respuesta = banco[indice][1];

        String titulo = "Pregunta";

        int opcion = JOptionPane.showConfirmDialog(null, pregunta + "\n Seleccione : Si= verdadero. No = Falso",
                titulo, JOptionPane.YES_NO_OPTION);
        String respuestaJugador;
        if (opcion == JOptionPane.YES_OPTION) {
            respuestaJugador = "V";
        } else {
            respuestaJugador = "F";
        }
        boolean correcta;
        if (respuestaJugador.equals(respuesta)) {
            correcta = true;

        } else {
            correcta = false;
        }

        String mensaje;
        if (correcta) {
            if (dificultad == 1) {
               mensaje = "Corecto, ganastes 1 punto";
            }else if (dificultad == 2) {
               mensaje = "Corecto, ganastes 2 punto";
            } else {  
               mensaje = "Corecto, ganastes 2 punto";
            }
        }if (dificultad == 1) {
               mensaje = "Incorecto, perdistes 1 punto";
            }else if (dificultad == 2) {
               mensaje = "Incorecto, perdistes 2 punto";
            } else {  
               mensaje = "Incorecto, perdistes 2 punto";
            }
        JOptionPane.showMessageDialog(null, mensaje);
        return correcta;
    }

}
