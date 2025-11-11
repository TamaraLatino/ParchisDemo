/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import model.Dado;
//import model.Coordenadas;
/**
 *
 * @author tamar
 */

public class CoordenadasHome {
    private Coordenadas[] home = new Coordenadas []{
    new Coordenadas (79,72),//rojo
    new Coordenadas (404,390),//amarillo
    new Coordenadas (400,68),//azul
    new Coordenadas (75,391),//verde

    };
//     private Coordenadas[] casa_roja = {
//    new Coordenadas (79,72)};
//    
//    private Coordenadas[] casa_amarilla = {
//    new Coordenadas (404,390)};
//    
//    private Coordenadas[] casa_azul = {
//    new Coordenadas (400,68)};
//    
//    private Coordenadas[] casa_verde = {
//    new Coordenadas (75,391)};
    
    public Coordenadas getHome ( int colorId ){
    if(colorId < 0 ){
    colorId = 0;
    }
    if(colorId > 3){
    colorId = 3;
    }
     return home[colorId];
    }
//   
    
}
