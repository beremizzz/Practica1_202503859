import java.util.Scanner;

public class dificultad_202503859 {

    public void menuDificultad(){

        Scanner sc = new Scanner(System.in);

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
        
        int opcion = sc.nextInt();
        System.out.print("la dificultad elegida es: " + opcion);
        
    }//fin del menu de dificulad
    

}// fin de la clase
