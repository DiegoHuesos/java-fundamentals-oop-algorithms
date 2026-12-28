
import java.io.File;
import java.util.*;

public class Conecta4 {
     private String sede;
     private Jugador player1= new Jugador("j1");
     private Jugador player2= new Jugador("j2");
     private String fichas[][];
     private String arreglo[];
     private final int PARTIDAS=3;

        public Conecta4(){
            fichas = new String[6][7];
            arreglo= new String[PARTIDAS];

        }

        public Conecta4(String sede) {
            this();
            this.sede=sede;

        }
        public int getPartidas() {
            return PARTIDAS;
        }
        public String toString() {
            StringBuilder sb;
            sb= new StringBuilder();
            sb.append("Sede: "+sede);
            return sb.toString();
        }

        public void setPlayer1(String name) {
            this.player1=new Jugador(name);
        }

        public void setPlayer2(String name) {
            this.player2=new Jugador(name);
        }

        public Jugador getPlayer1() {
            return this.player1;
        }

        public Jugador getPlayer2() {
            return this.player2;
        }

        public <T extends Comparable<T>> boolean altaPartidaGanada(T nombre) {
            StringBuilder sb= new StringBuilder();
            sb.append(nombre);
            boolean resp=false;
            int i=0;
            while(i<PARTIDAS&& resp==false){
                if(arreglo[i]==null) {
                    arreglo[i]=sb.toString();
                    resp=true;
                }
                i++;
            }
            if(i==PARTIDAS)
                resp=false;
            else
                resp=true;
            return resp;
        }

        public  <T extends Comparable<T>> String ganadorDePartidas(T a[]) {
            StringBuilder resp= new StringBuilder();
            T aux=a[0];
            T aux2=null;
            int cont=1;
            for(int i=1; i<PARTIDAS;i++) {
                if(aux.equals(a[i]))
                    cont++;
                else
                    aux2=a[i];
            }
            if(cont==2)
                resp.append("GANASTE EL JUEGO "+aux);
            else
                resp.append("GANASTE EL JUEGO "+aux2);
            return resp.toString();
        }

        public int control(int j, String tipo){
            int posicion=0;
            int i=0;
            while(i<fichas.length && fichas[i][j-1]==null)
                i++;
            if(i<=fichas.length){
                fichas[i-1][j-1]=tipo;
                posicion=i-1;
            }
            return posicion;
        }


        public boolean verticales(String tipo,int f, int c){
            boolean resp=true;
            if(f<=2){
            int w=1;
            while(w<4 && resp){
                if(fichas[f+w][c-1]!=tipo)
                    resp=false;
                else
                    w++;
            }
            if(w==4)
                resp=true;
            }
            else
                resp=false;
            return resp;
        }

          public boolean horizontales(String tipo, int f){
              boolean resp;
              int cont=0;
              int j=0;
              while(j<fichas[0].length && cont<4){
                if(fichas[f][j]==tipo)
                    cont++;
                else
                    cont=0;
                j++;

              }
              if(cont==4)
                  resp=true;

              else
                  resp=false;
              return resp;
          }
         public boolean diagonalesDerecha(String tipo,int f, int c){
            boolean resp=true;
            if(f<=2 &&c<=4){
                int w=1;
                while(w<4 && resp){
                    if(fichas[f+w][c-1+w]!=tipo)
                        resp=false;
                    else
                        w++;
                }
                if(w==4)
                    resp=true;

            }else
                resp=false;


            return resp;
        }

         public boolean diagonalesDerecha2(String tipo) {
            boolean resp;
                    int n=fichas.length;
                    int m=fichas[0].length;
                    int i, j,cont;

            i = 0;
            j = 0;
            cont = 0;
            while (i < n && j < m &&cont<4) {
                if(fichas[i][j]==tipo)
                                cont++;
                            else
                                cont=0;
                i++;
                j++;
            }
                    if(cont==4)
                        resp=true;
                    else
                        resp=false;
            return resp;
        }
          public boolean diagonalesIzquierda(String tipo,int f, int c){
            boolean resp=true;
            if(f<=2 &&c>=4){
                int w=1;
                while(w<4 && resp){
                    if(fichas[f+w][c-1-w]!=tipo)
                        resp=false;
                    else
                        w++;
                }
                if(w==4)
                    resp=true;

            }else
                resp=false;

            return resp;
        }
        public boolean ganastePartida(Conecta4 uno,String tipo, int f, int c){
            boolean resp;
            if (uno.verticales(tipo,f,c)||uno.horizontales(tipo,f)||uno.diagonalesDerecha(tipo, f, c)||uno.diagonalesIzquierda(tipo,f,c)) {
                resp=true;
                uno.limpiaTablero();

            }else
                resp=false;
            return resp;
        }

       public void limpiaTablero() {
           for(int i=0; i<fichas.length;i++) {
               for(int j=0; j<fichas[0].length;j++)
                   fichas[i][j]=null;
           }
       }
        public String tablero(){
            StringBuilder sb = new StringBuilder();
            for (int i=0; i<fichas.length;i++) {
                for (int j=0; j<fichas[0].length; j++) {
                    if (fichas[i][j]==null){
                        sb.append("  ").append ("|");
                    }else{
                        sb.append(fichas[i][j]+"").append ("|");
                    }
                }
                sb.append("\n");
            }
            return sb.toString();
        }

        public String[] getArreglo(){
            return arreglo;
        }

        public String[][] getMatrizFichas(){
            return this.fichas;
        }
        public static void main(String[] args) {
            Conecta4 uno;
            Scanner scan=new Scanner(System.in);
            Scanner lee;
            File miArchivo;
            String sede;
            Jugador primero;
            Jugador segundo;
            String x="X ";
            String o="O ";
            int c,f, cont=0;


            //miArchivo= new File("Sede.txt");
           try {
                //lee= new Scanner(miArchivo);
                //sede=lee.next();
                sede="ITAM";
                uno=new Conecta4(sede);
                System.out.println(uno.toString());
                //lee.close();

                String nombre1= "Ale";
                String nombre2= "Diego";

                //String nombre1=scan.next();
                //String nombre2=scan.next();

                primero=new Jugador(nombre1);
                segundo= new Jugador(nombre2);

                primero.altaJugador(nombre1, segundo);
                segundo.altaJugador(nombre2, primero);
                System.out.println("hola");
                System.out.println(uno.tablero());

                while(cont<uno.PARTIDAS) {
                    boolean ganador=false;
                    while(ganador==false){

                        System.out.println("Turno del jugador "+primero.getNombre());
                        System.out.println(" columna:");
                        c=scan.nextInt();
                        f=uno.control(c,x);
                        System.out.println(uno.tablero());
                        if (uno.ganastePartida(uno, x, f, c)==true){
                             System.out.println("Ganaste la partida "+primero.getNombre());
                             ganador=true;
                             uno.altaPartidaGanada(primero.getNombre());
                             cont++;

                         }
                         else{
                             System.out.println("Turno del jugador "+segundo.getNombre());
                             System.out.println(" columna.");
                             c=scan.nextInt();
                             f=uno.control(c,o);
                             System.out.println(uno.tablero());
                             if (uno.ganastePartida(uno, o, f, c)==true){
                                System.out.println("Ganaste la partida "+segundo.getNombre());
                                ganador=true;
                                uno.altaPartidaGanada(segundo.getNombre());
                                cont++;

                            }
                        }
                    }
                }
                System.out.println(uno.ganadorDePartidas(uno.arreglo));

           }
            catch(Exception e) {
                System.out.println(e.toString()+e.getMessage());
            }



        }
    }
