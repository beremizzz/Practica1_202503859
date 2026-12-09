import java.util.Scanner;

public class buscaminas_202503859{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(""" 
        
        ------------------------------------------
                Carlos Humberto Cocon Upun
                        202503859
                    IPC1 "A" Practica 1
                --------BUSCAMINAS --------

                (presiona ENTER para comenzar)
        ------------------------------------------

        """);
    sc.nextLine();

    dificultad_202503859 menu = new dificultad_202503859();
    menu.menuDificultad();
    }



}