import java.util.Scanner;

public class Dificultad {

    public void menuDificultad(){

        Scanner sc = new Scanner(System.in);
        
        int tamano = 0;
        while (true){
            System.out.print("""
    ----------------------------------------------
            ¡¡¡ B U S C A M I N A S !!!
            Elige la dificultad del juego:
            [1]. Principiante (4x4)
            [2]. Intermedio (6x6)
            [3]. Experto (8x8)
            [4]. Salir

            Ingrese Opcion:
    ----------------------------------------------
            """);
            
            int opcion = sc.nextInt(); // Leer la opción del usuario
            
            if (opcion == 1){
                tamano = 4;
                break;
            }
            else if (opcion == 2){
                tamano = 6;
                break;
            }
            else if (opcion == 3){
                tamano = 8;
                break;
            }
            else if (opcion == 4){
                System.out.println("Saliendo del juego...");
                System.exit(0);
                break;
            }
            else{
                System.out.println("Opcion invalida, por favor ingrese una opcion valida.");
            } 
            
        }//fin del while
        
        
        Tablero tableroJuego = new Tablero();
        tableroJuego.minasTablero(tamano);
        tableroJuego.crearTableroInicial(tamano);
        Juego iniciajuego = new Juego();
        iniciajuego.iniciarPartida(tableroJuego, tamano);
        
    }//fin del menu de dificulad
    

}// fin de la clase
