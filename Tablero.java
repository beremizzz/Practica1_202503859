public class Tablero {
    
    public void mostrarTablero(int tamano){

        char[][] tablero = new char[tamano][tamano]; // Crear un tablero 

        System.out.println("----------------------------------------------");
        for (int i=0; i<tamano; i++){
            for (int j=0; j<tamano; j++){
                tablero[i][j] = 'X';
                
                System.out.print("[" +tablero[i][j] + "]");
                
            }
            System.out.println();
        }
        
        System.out.println("----------------------------------------------");

    }
}
