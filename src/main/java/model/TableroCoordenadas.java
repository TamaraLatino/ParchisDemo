package model;

/**
 * @author Tamara
 */
public class TableroCoordenadas {

    // Índice actual del recorrido
    private int indice = 0;

    // Coordenadas del recorrido principal
    private Coordenadas[] recorrido = new Coordenadas[]{
        //1-10
        new Coordenadas(295, 295), //1
        new Coordenadas(295, 432), //2
        new Coordenadas(295, 431), //3
        new Coordenadas(295, 430), //4
        new Coordenadas(295, 429), //5
        new Coordenadas(295, 428), //6
        new Coordenadas(295, 427), //7
        new Coordenadas(295, 426), //8
        new Coordenadas(295, 425), //9
        new Coordenadas(295, 424), //10

        //11-20
        new Coordenadas(297, 296), //11
        new Coordenadas(297, 273), //12
        new Coordenadas(315, 273), //13
        new Coordenadas(315, 296), //14
        new Coordenadas(332, 296), //15
        new Coordenadas(332, 273), //16
        new Coordenadas(351, 273), //17
        new Coordenadas(351, 296), //18
        new Coordenadas(370, 296), //19
        new Coordenadas(370, 273), //20
    };

    // Coordenadas de metas (temporales)
    private Coordenadas[] metas = new Coordenadas[]{
        new Coordenadas(295, 356), //1
        new Coordenadas(294, 407), //2
        new Coordenadas(293, 459), //3
        new Coordenadas(295, 399), //4
    };

    // Coordenadas de victoria por color (temporales)
    private Coordenadas[][] caminoWin = new Coordenadas[][]{
        // Rojo
        {
            new Coordenadas(187, 323),
            new Coordenadas(187, 323),
            new Coordenadas(187, 323),
            new Coordenadas(187, 323),
        },
        // Azul
        {
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
        },
        // Verde
        {
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
        },
        // Amarillo
        {
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
            new Coordenadas(179, 324),
        }
    };

    // Casillas de salida por color
    private int salida_amarillo = 5;
    private int salida_azul = 21;
    private int salida_rojo = 39;
    private int salida_verde = 56;

    // Método para obtener una posición específica del recorrido
    public Coordenadas getPosicion(int indiceGeneral) {
        return recorrido[indiceGeneral];
    }

    // Método para obtener la posición actual
    public Coordenadas getPosicionActual() {
        return recorrido[indice];
    }

    // Método para obtener el total de casillas del recorrido
    public int getTotalCasillas() {
        return recorrido.length;
    }

    // lee el tamno y avanza segn caminoWin
    public int AvanzarFicha(int colorId) {
       return caminoWin [colorId].length;
        }
    
    //metodo de meta segun el color 
    public Coordenadas getMetas (int colorId){
    return metas [colorId];
    }

    // Método para reiniciar el recorrido
    public void reiniciar() {
        indice = 0;
    }

    // Método para verificar si se ha llegado al final del recorrido
    public boolean haFinalizadoRecorrido() {
        return indice >= recorrido.length - 1;
    }
    
    public Coordenadas getCaminoWin(int colorId, int step){
    return caminoWin[colorId][step];
    }
}///fin del arreglo y metodos
