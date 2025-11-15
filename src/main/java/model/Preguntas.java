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

    private String[][] facil = {
        {"System.out.println imprime en pantalla?", "V"},
        {"¿Java es un lenguaje orientado a objetos?", "V"},
        {"¿La palabra clave 'class' define una clase?", "V"},
        {"¿El tipo int puede almacenar decimales?", "F"},
        {"¿El método main debe ser public static void main(String[] args)?", "V"},
        {"¿El tipo String es primitivo?", "F"},
        {"¿El operador == compara referencias en objetos?", "V"},
        {"¿Una clase puede tener más de un constructor?", "V"},
        {"¿El break sirve para salir de un bucle?", "V"},
        {"¿ArrayList pertenece al paquete java.util?", "V"}
    };

    private String[][] media = {
        {"¿Un constructor puede tener parámetros?", "V"},
        {"¿El tipo double puede almacenar decimales?", "V"},
        {"¿La herencia se logra con la palabra extends?", "V"},
        {"¿Una interfaz puede tener métodos con cuerpo?", "F"},
        {"¿El operador instanceof verifica tipo de objeto?", "V"},
        {"¿El método equals compara contenido de objetos?", "V"},
        {"¿Se puede instanciar una clase abstracta?", "F"},
        {"¿El tipo boolean puede tener más de dos valores?", "F"},
        {"¿El operador && es lógico Y?", "V"},
        {"¿Una clase puede implementar múltiples interfaces?", "V"}
    };

    private String[][] dificil = {
        {"¿La sobrecarga permite métodos con mismo nombre y distintos parámetros?", "V"},
        {"¿El polimorfismo permite tratar objetos de distintas clases como uno solo?", "V"},
        {"¿El recolector de basura se invoca manualmente con delete?", "F"},
        {"¿El método finalize() se usa para liberar recursos?", "V"},
        {"¿El tipo var se usa para declarar variables con tipo inferido?", "V"},
        {"¿La encapsulación se logra con atributos públicos?", "F"},
        {"¿El patrón Singleton permite múltiples instancias?", "F"},
        {"¿El operador ternario tiene tres operandos?", "V"},
        {"¿La palabra clave super accede a métodos de la clase hija?", "F"},
        {"¿El tipo enum permite definir constantes agrupadas?", "V"}
    };

    public boolean preguntaVF(int dificultad) {
        String[][] banco;
        if (dificultad == 1) {
            banco = facil;
        } else if (dificultad == 2) {
            banco = media;
        } else {
            banco = dificil;
        }

        int indice = random.nextInt(banco.length);
        String pregunta = banco[indice][0];
        String respuesta = banco[indice][1];

        String titulo = "Pregunta";

        int opcion = JOptionPane.showConfirmDialog(null, pregunta + "\nSeleccione: Sí = Verdadero, No = Falso",
                titulo, JOptionPane.YES_NO_OPTION);

        String respuestaJugador = (opcion == JOptionPane.YES_OPTION) ? "V" : "F";
        boolean correcta = respuestaJugador.equals(respuesta);

        String mensaje;
        if (correcta) {
            if (dificultad == 1) {
                mensaje = "Correcto, ganaste 1 punto";
            } else {
                mensaje = "Correcto, ganaste 2 puntos";
            }
        } else {
            if (dificultad == 1) {
                mensaje = "Incorrecto, perdiste 1 punto";
            } else {
                mensaje = "Incorrecto, perdiste 2 puntos";
            }
        }

        JOptionPane.showMessageDialog(null, mensaje);
        return correcta;
    }

    public void iniciarJuego() {
        int totalPreguntas = 20;
        for (int i = 0; i < totalPreguntas; i++) {
            int dificultad = random.nextInt(3) + 1; // 1 = fácil, 2 = media, 3 = difícil
            preguntaVF(dificultad);
        }
    }
}
