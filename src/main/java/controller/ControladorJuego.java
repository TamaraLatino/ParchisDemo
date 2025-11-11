/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import static java.lang.Math.random;
import static java.lang.StrictMath.random;
import java.util.Random;
import model.Colores;
import model.Coordenadas;
import model.CoordenadasHome;
import model.Dado;
import model.Ficha;
import model.Reglas;
import model.TableroCoordenadas;
import view.GUIJuego;
import view.PanelControl;
import view.PanelTablero;

public class ControladorJuego implements ActionListener {

    //atributos tipo objeto
    private GUIJuego gui;
    private PanelControl panelControl;
    private PanelTablero panelTablero;

    //atributos tipo objeto de las clases de coordenadas
    private TableroCoordenadas tablero;
    private CoordenadasHome home;
    private Reglas reglas;
    private Colores colores;
    private Dado dado;

    

    //atributos de tipo objeto (clase Ficha) ♡₊˚ ・₊✧ 
    private Ficha jugador;
    private Ficha oponente;

    //identifican el color de las fichas de ambos jugadores ♡₊˚ ・₊✧ 
    private int colorJugadorId;
    private int colorOponenteId;

    //Este atributo nos ayuda a identificar el turno del jugador 🎀
    private boolean turnoJugador = true;

    private Random random = new Random();
    private Dado dado = new Dado(random, 0);
    private Colores colores = new Colores();

    //constructor - Parametros , Panel, Control y Tablero, tiene una variable tipo entero para el color del jugador principal
    public ControladorJuego(PanelControl panelControl, PanelTablero panelTablero, int pColorJugadorId) {
        //Panel(viene del atributo  viene de los parametros)
        this.panelControl = panelControl;
        this.panelTablero = panelTablero;
        this.colorJugadorId = colorJugadorId;

        tablero = new TableroCoordenadas();
        home = new CoordenadasHome();

        //identifica lo sid de los colores que se seleccionaron ♡₊˚ ・₊✧ 
        //rojo=0, amarillo=1, azul=2 y verde=3
        colorJugadorId = pColorJugadorId;
        if (colorJugadorId < 0) {
            colorJugadorId = 0;
        }
        if (colorJugadorId > 3) {
            colorJugadorId = 3;
        }

        //parejas (rojo y amarillo) , (azul y ver)
        if (colorJugadorId == 0) {
            colorOponenteId = 1;
        } else if (colorJugadorId == 1) {
            colorOponenteId = 0;
        } else if (colorJugadorId == 2) {
            colorOponenteId = 3;
        } else if (colorJugadorId == 3) {
            colorOponenteId = 2;
        }
        //se indique el color del jugador
        jugador = new Ficha(colorJugadorId);
        //se indica el color del oponente
        oponente = new Ficha(colorOponenteId);

        //listeners
        //escuchan las acciones del boton dado
        panelControl.getBtnDado().addActionListener(this);
        //escucha las aciiones del boton reinicio
        panelControl.getBtnDado().addActionListener(this);

        //ubicar la ficha en home
        //identidica las coordenadas del jugador y del oponente rojo <-> amarillo, verde <->azul 
        Coordenadas cJugador = home.getHome(colorJugadorId);//home es el esqiuinas de colores
        //mover la ficha segun su color y su cooredenada
        Coordenadas cOponente = home.getHome(colorOponenteId);
        panelTablero.moverFicha(colorJugadorId, cJugador.getX(), cJugador.getY());
        panelTablero.moverFicha(colorOponenteId, cJugador.getX(), cJugador.getY());
        //aqui estamos llamando al metodo set del texto o label de turno disponible en el panel control
        panelControl.setTextoTurno("Turno :" + new Colores().nombre(colorJugadorId));

        //
        panelControl.setNumeroDado(0);
    }

    //actualizacion del turno 🎀
    public void actualizarTurno() {
        //se crea esta variable para actualizar la informacion del turno segun el color 💌
        String nombreTurno;
        //Creamos un if para actuarlizar la  informacion del turnoJugador ♡₊˚ ・₊✧ 
        if (turnoJugador) {
            nombreTurno = colores.nombre(colorJugadorId);
        } else {
            nombreTurno = colores.nombre(colorOponenteId);
        }
        panelControl.setTextoTurno(nombreTurno);
    }//fin del metodoactualizarTurno ♡₊˚ ・₊✧  ˖˳♡·˖ ִֶָ ⋆🌷͙⋆ ִֶָ˖·˳˖♡ ִ

        public void alternarTurno(){
        
            if(turnoJugador){
            actual = jugador;
            colorId = 
            }
        
        }
    //
    public void actualizarHomeGraficos() {
        //ubicar la ficha en home ♡·˖ ִֶָ ⋆🌷͙⋆ ִֶָ˖·˳˖♡ ִ♡·˖ ִֶָ ⋆🌷͙⋆ ִֶָ˖·˳˖♡ ִ♡·˖ ִֶָ ⋆🌷͙⋆ ִֶָ˖·˳˖♡ ִ
        //identidica las coordenadas del jugador y del oponente rojo <-> amarillo, verde <->azul 
        Coordenadas cJugador = home.getHome(colorJugadorId);//home es el esqiuinas de colores
        //mover la ficha segun su color y su cooredenada
        Coordenadas cOponente = home.getHome(colorOponenteId);
        panelTablero.moverFicha(colorJugadorId, cJugador.getX(), cJugador.getY());
        panelTablero.moverFicha(colorOponenteId, cJugador.getX(), cJugador.getY());
    }

//    public void reiniciar() {
//        jugador.reset();
//        oponente.reset();
//        panelControl.setNumeroDado(0);
//        actualizarHomeGraficos();
//        actualizarTurno();
//    }
    public void jugar() {

        //variable que viene de la clase para llamar el metodo ♡·˖ ִֶָ ⋆🌷͙⋆ ִֶָ˖·˳˖♡ ִ
        int informacionDado = dado.lanzar();

        //usamos el ser del numero dado que viene del panel control♡₊˚ ・₊✧  ˖˳
        panelControl.setNumeroDado(informacionDado);

        Ficha actual;
        int colorId;

        if (turnoJugador) {
            actual = jugador;
            colorId = colorJugadorId;
        } else {
            actual = oponente;
            colorId = colorOponenteId;
        }
        //1) sale
        if (actual.isPoseInicial()) {
            //solo sale si el dado saca 5
            if (reglas.salir(informacionDado)) {
                //actual es la clase ficha . Los metodos que son aplicados
                //Indice , setPosicionIncial, caminoWin,pasoWin
                int exit = reglas.salidaId(colorId);
                actual.setIndice(exit);
                actual.setPoseInicial(false);
                actual.setCaminoWin(false);
                actual.setPasoWin(0);
                pintarRecorridio(actual, colorId);

            } else {
                //metodo que existe en esta clase(Controlador)
                actualizarTurno();
                return;
                //No esta en win todavia : sigue su recorrido
            }
        } else if (!actual.isCaminoWin()) {
            //cruza la entrada a camino win ?
            int d = actual.getIndice();
            // si caoexactamente en la casilla de entrada a win 
            if (reglas.entradaWin(colorId, d)) {
                actual.setCaminoWin(true);
                actual.setPasoWin(0);
            }//termina el if if del else if
            actualizarTurno();
            return;

        }//cierra el else if
        //step es la variable informacionando
        //ya la ficha avanza por el camino win
        int newStep = actual.getPasoWin() + informacionDado;
        actual.setPasoWin(newStep);
        pintarCaminoWin(actual, colorId, informacionDado);

        //HACER IMPORTANTE LO SIGUIENTE:
//         1.Una verfificacion de que la ficha esta en la meta.        
//         mandar un mensaje con un JOptopnpane
        //ya llego a la mete
        actualizarTurno();
    }//cierra el metodo jugar

    public void pintarRecorridio(Ficha ficha, int colorId) {

        Coordenadas c = tablero.getPosicion(ficha.getIndice());
        panelTablero.moverFicha(colorId, c.getX(), c.getY());

    }

    private void pintarCaminoWin(Ficha ficha, int colorId, int steps) {
        Coordenadas c = tablero.getCaminoWin(colorId, steps);
        panelTablero.moverFicha(colorId, c.getX(), c.getY());
    }

    public void reiniciar() {
        jugador.reset();
        oponente.reset();
        panelControl.setNumeroDado(0);
        actualizarHomeGraficos();
        actualizarTurno();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Aquí va la lógica que responde al evento
        Object r = e.getSource();
        if (r == panelControl.getBtnDado()) {
            jugar();
        } else if (r == panelControl.getBtnReinicio()) {
            reiniciar();
        }
    }
}
