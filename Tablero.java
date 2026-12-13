import java.util.Scanner;

public class Tablero {
    
    public void mostrarTablero(int tamano){

        char[][] tablero = new char[tamano][tamano]; // Crear un tablero 

        System.out.println("----------------------------------------------");//Se muestra el tablero
        for (int i=0; i<tamano; i++){
            for (int j=0; j<tamano; j++){
                tablero[i][j] = 'X';
                
                System.out.print("[" +tablero[i][j] + "]");
                
            }
            System.out.println();
        }
        
        System.out.println("""
            ----------------------------------------------

                    Voltera:    [V]
                    Reiniciar:  [R]
                    Salir:      [S]
                    
            """);
/* 
        Scanner sc = new Scanner(System.in);
        String opcion = sc.nextLine(); // Leer la opción del usuario

        if (opcion == "V"){
            //codigo para voltear una casilla
        }
        if (opcion == "R"){
            //codigo para reiniciar el juego
        }
        if (opcion == "S"){
            //codigo para salir del juego
        } 
*/
    }//find el metodo mostrarTablero

  
    //tablero de minas (no se muestra en pantalla)
    public void minasTablero(int tamano){
        char[][] tableroMinas = new char[tamano][tamano]; // Crear un tablero 
        for (int i=0; i<tamano; i++){
            for (int j=0; j<tamano; j++){
                tableroMinas[i][j] = '-';
            }
        }
        
        int cantidadMinas = (int)(tamano);
        int minasColocadas = 0;

        while (minasColocadas < cantidadMinas){
            int fila = (int)(Math.random() * tamano);       //genera un numero para seleccionar una fila aleatoria
            int columna = (int)(Math.random() * tamano);    //genera un numero para seleccionar una columna aleatoria

            if (tableroMinas[fila][columna] !='*'){
                tableroMinas[fila][columna] = '*';
                minasColocadas++;
            }
        }    
        

    }//fin del metodo minasTablero

}
