
public class Tablero {
    
    public char[][] tablero;
    public char[][] tableroMinas;
    public int cantidadMinas;

    public void crearTableroInicial(int tamano){ //crea un tablero limpio

        tablero = new char[tamano][tamano]; 

        for (int i=0; i<tamano; i++){
            for (int j=0; j<tamano; j++){
                tablero[i][j] = 'X';
                
            }
            
        }   

    }//find el metodo mostrarTablero

  
    
    public void minasTablero(int tamano){ //tablero de minas (no se muestra en pantalla)
        tableroMinas = new char[tamano][tamano]; 
        for (int i=0; i<tamano; i++){
            for (int j=0; j<tamano; j++){
                tableroMinas[i][j] = '-';
            }
        }
        
        int minasColocadas = 0;
        cantidadMinas = (int)(tamano);

        while (minasColocadas < cantidadMinas){
            int fila = (int)(Math.random() * tamano);       //genera un numero para seleccionar una fila aleatoria
            int columna = (int)(Math.random() * tamano);    //genera un numero para seleccionar una columna aleatoria

            if (tableroMinas[fila][columna] !='*'){
                tableroMinas[fila][columna] = '*';
                minasColocadas++;
            }
        }    
        
    }//fin del metodo minasTablero

    
    public boolean esMina(int fila, int columna){ //se compruebva si en la fila/columna seleccionada hay mina o no
        return tableroMinas[fila][columna] == '*';

    }//fin del metodo esMina

}
