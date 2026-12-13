import java.util.Scanner;


public class Juego {
    
    public void iniciarPartida(Tablero tablero, int tamano){
        Scanner sc = new Scanner(System.in);
        boolean jugando = true;

        int totalMinas = tablero.cantidadMinas; 
        int casillasPorDescubrir = (tamano * tamano) - totalMinas;
        int casillasDescubiertas = 0;

        while (jugando) {//ciclo donde se ejecuta todo el juego
            //imprime el tablero actual
            System.out.println("----------------------------------------------");
            for (int i = 0; i < tamano; i++){
                for (int j = 0; j < tamano; j++){

                    System.out.print("[" + tablero.tablero[i][j] + "]");

                }
                System.out.println();
            }

            //se le solicita al usuario que escoja una opcion
            System.out.println("""
                    ----------------------------------------------
                        Voltear:   [V]
                        Reiniciar: [R]
                        Salir:     [S]

                        Selecciona una opcion:
                    ----------------------------------------------""");
            String opcion = sc.nextLine();

            if (opcion.equalsIgnoreCase("V")) { // si el usuario escoge voltear 
                System.out.println("Ingrese el numero de fila");
                int fila = (sc.nextInt()-1);
                System.out.println("Ingrese el numero de columna");
                int columna = (sc.nextInt()-1) ;
                sc.nextLine(); //para evitar saltos de linea pendientes
        
                
                //corrobora que la casilla escogida este dentro del tablero
                if (fila < 0 || fila >= tamano || columna < 0 || columna >= tamano) {
                    System.out.println("Coordenadas fuera de rango. Intenta de nuevo.");
                    continue; // vuelve al inicio del ciclo
                }
                
                //corrobora que la casilla escogida no hay asido volteada ya
                if (tablero.tablero[fila][columna] != 'X') {
                        System.out.println("Esa casilla ya fue volteada. Escoge otra.");
                        continue;
                    }

                //corrobora que la casilla escogida no hay mina
                if (tablero.esMina(fila, columna)){ //si hay mina
                    System.out.println("----------------------------------------------"); 
                    System.out.println("¡Boom! Encontraste una mina. Fin de la partida.");
                    for (int i = 0; i < tamano; i++){ //se comienza a mostrar el lugar donde estaban las minas
                        for (int j = 0; j < tamano; j++){
                            if (tablero.tableroMinas[i][j] == '*'){
                                System.out.print("[*]");
                            }
                            else {
                                System.out.print("[" + tablero.tablero[i][j] + "]");
                            }
                            
                        }
                        System.out.println();
                        
                        }
                    System.out.println("----------------------------------------------"); 
                    System.out.print("¿Quieres jugar otra partida? (S/N): ");
                    String respuesta = sc.nextLine();

                    if (respuesta.equalsIgnoreCase("S")) {
                        jugando = false;
                        
                        Dificultad nuevojuego = new Dificultad();
                        nuevojuego.menuDificultad();
                        return;

                    } else {
                        System.out.println("¡Gracias por jugar!");
                        jugando = false;
                    }

                    
                }
                else{ //no hay mina
                    int minasCercanas = 0;

                    // Recorremos las 8 casillas de al rededor
                    for (int df = -1; df <= 1; df++) {
                        for (int dc = -1; dc <= 1; dc++) {
                            // Saltamos la casilla central
                            if (df == 0 && dc == 0) {
                                continue;
                            }

                            int vecinaFila = fila + df;
                            int vecinaColumna = columna + dc;

                            // Verificamos que la vecina esté dentro del tablero
                            if (vecinaFila >= 0 && vecinaFila < tamano &&
                                vecinaColumna >= 0 && vecinaColumna < tamano) {

                                if (tablero.tableroMinas[vecinaFila][vecinaColumna] == '*') {
                                    minasCercanas++;
                                }
                            }
                        }
                    }

                    // Actualizamos el tablero visible según las minas alrededor
                    if (minasCercanas == 0) {
                        tablero.tablero[fila][columna] = ' '; // 
                    } else {
                        // Convierte un número del 1 al 8 a su carácter ('1'..'8')
                        tablero.tablero[fila][columna] = (char) ('0' + minasCercanas);
                    }

                    casillasDescubiertas++;
                    System.out.println("Casilla segura. Minas alrededor: " + minasCercanas);

                    //Se comprueba si ya gano
                    if (casillasDescubiertas == casillasPorDescubrir) {
                        System.out.println("----------------------------------------");
                        System.out.println("¡Felicidades! Descubriste todas las casillas seguras y ganaste.");
                        for (int i = 0; i < tamano; i++) {
                            for (int j = 0; j < tamano; j++) {
                                System.out.print("[" + tablero.tablero[i][j] + "]");
                            }
                            System.out.println();
                        }
                        System.out.println("----------------------------------------");

                        System.out.print("¿Quieres jugar otra partida? (S/N): ");
                        String respuesta = sc.nextLine();

                        if (respuesta.equalsIgnoreCase("S")) {
                            jugando = false;
                            Dificultad nuevojuego = new Dificultad();
                            nuevojuego.menuDificultad();
                            return;
                        }
                        else {
                            System.out.println("¡Gracias por jugar!");
                            jugando = false;
                        }
                    }
                    
                }

            } else if (opcion.equalsIgnoreCase("R")) {
                // Aquí luego reiniciamos tableros y minas
                System.out.println("Elegiste Reiniciar (pendiente de armar)");

            } else if (opcion.equalsIgnoreCase("S")) {
                System.out.println("Saliendo del juego...");
                jugando = false;
            } else {
                System.out.println("Opcion no valida.");
            }
        }



    }//fin del metodo iniciarPartida


}//fin de clase Juego
