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
        new Coordenadas(288, 460), //1
        new Coordenadas(289, 431), //2
        new Coordenadas(289, 410), //3
        new Coordenadas(292, 390), //4
        new Coordenadas(291, 364), //5
        new Coordenadas(293, 338), //6
        new Coordenadas(290, 314), //7

        //8-9
        new Coordenadas(285, 293), //8
        new Coordenadas(306, 273), //9

        //10-16
        new Coordenadas(329, 278), //10
        new Coordenadas(352, 283), //11
        new Coordenadas(376, 283), //12
        new Coordenadas(400, 284), //13
        new Coordenadas(425, 284), //14
        new Coordenadas(448, 282), //15
        new Coordenadas(471, 281), //16

        //17
        new Coordenadas(471, 226), //17

        //18-24
        new Coordenadas(351, 296), //18
        new Coordenadas(370, 296), //19
        new Coordenadas(370, 273), //20
        new Coordenadas(404, 183), //21
        new Coordenadas(378, 174), //22
        new Coordenadas(354, 174), //23
        new Coordenadas(331, 177), //24

        //25-26
        new Coordenadas(306, 185), //25
        new Coordenadas(283, 162), //26

        //27-33
        new Coordenadas(290, 134), //27
        new Coordenadas(293, 114), //28
        new Coordenadas(293, 88), //29
        new Coordenadas(293, 66), //30
        new Coordenadas(290, 41), //31
        new Coordenadas(290, 18), //32
        new Coordenadas(298, 0), //33

        //34
        new Coordenadas(238, 1), //34

        //35-41
        new Coordenadas(181, 1), //35
        new Coordenadas(185, 21), //36
        new Coordenadas(184, 45), //37
        new Coordenadas(186, 64), //38
        new Coordenadas(187, 89), //39
        new Coordenadas(189, 114), //40
        new Coordenadas(186, 137), //41

        //42-43
        new Coordenadas(194, 160), //42
        new Coordenadas(171, 184), //43

        //44-50
        new Coordenadas(150, 178), //44
        new Coordenadas(124, 181), //45
        new Coordenadas(102, 177), //46
        new Coordenadas(75, 182), //47
        new Coordenadas(53, 17), //48
        new Coordenadas(31, 177), //49
        new Coordenadas(8, 177), //50

        //51
        new Coordenadas(9, 229), //51

        //52-58
        new Coordenadas(9, 281), //52
        new Coordenadas(32, 291), //53
        new Coordenadas(54, 284), //54
        new Coordenadas(77, 281), //55
        new Coordenadas(100, 281), //56
        new Coordenadas(127, 281), //57
        new Coordenadas(146, 282), //58

        //59-60
        new Coordenadas(171, 277), //59
        new Coordenadas(196, 297), //60

        //61-67
        new Coordenadas(184, 316), //61
        new Coordenadas(185, 340), //62
        new Coordenadas(186, 363), //63
        new Coordenadas(185, 392), //64
        new Coordenadas(185, 411), //65
        new Coordenadas(185, 438), //66
        new Coordenadas(187, 457), //67

        //68
        new Coordenadas(238, 460), //68
    };

    // Coordenadas de metas (temporales)
    private Coordenadas[] metas = new Coordenadas[]{
        new Coordenadas(77, 71), //1
        new Coordenadas(400, 65), //2
        new Coordenadas(78, 387), //3
        new Coordenadas(402, 389), //4
    };

    // Coordenadas de victoria por color (temporales)
    private Coordenadas[][] caminoWin = new Coordenadas[][]{
        // Rojo
        {
            new Coordenadas(240, 15), //1
            new Coordenadas(240, 40),//2
            new Coordenadas(237, 62),//3
            new Coordenadas(239, 87), //4
            new Coordenadas(238, 115), //5
            new Coordenadas(239, 136), //6
            new Coordenadas(239, 160),}, //7
        //            
        // Azul
        {
            new Coordenadas(450, 226),//1
            new Coordenadas(424, 229),//2
            new Coordenadas(401, 229),//3
            new Coordenadas(376, 228),//4
            new Coordenadas(352, 230),//5
            new Coordenadas(331, 227),//6
            new Coordenadas(308, 229),},//7
        // Verde
        {
            new Coordenadas(30, 230),//1
            new Coordenadas(54, 233),//2
            new Coordenadas(77, 233),//3
            new Coordenadas(103, 228),//4
            new Coordenadas(124, 228),//5
            new Coordenadas(147, 231),//6
            new Coordenadas(174, 233),},//7
        // Amarillo
        {
            new Coordenadas(237, 435),//1
            new Coordenadas(239, 412),//2
            new Coordenadas(236, 391),//3
            new Coordenadas(240, 362),//4
            new Coordenadas(237, 344),//5
            new Coordenadas(238, 317),//6
            new Coordenadas(238, 296),},//7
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
        return caminoWin[colorId].length;
    }

    //metodo de meta segun el color 
    public Coordenadas getMetas(int colorId) {
        return metas[colorId];
    }

    // Método para reiniciar el recorrido
    public void reiniciar() {
        indice = 0;
    }

    // Método para verificar si se ha llegado al final del recorrido
    public boolean haFinalizadoRecorrido() {
        return indice >= recorrido.length - 1;
    }

    public Coordenadas getCaminoWin(int colorId, int step) {
        return caminoWin[colorId][step];
    }
}///fin del arreglo y metodos
