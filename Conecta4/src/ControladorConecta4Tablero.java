
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Scanner;

import javax.swing.JButton;

public class ControladorConecta4Tablero extends VistaConecta4Tablero{

    private static final long serialVersionUID = 1L;
    String tipo="o";
    String[][] matrix;
    Jugador actual=game.getPlayer1();

    private JButton b;

    public ControladorConecta4Tablero(String title) {
        super(title);

        jugar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {


                game.setPlayer1(textField.getText());
                game.setPlayer2(textField_1.getText());

                game.getPlayer1().altaJugador(textField.getText(), game.getPlayer2());

            }
        });

        btnReiniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                dispose();
                new ControladorConecta4Tablero("Conecta4");
            }
        });
        c1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                win.setText("");
                int fila= game.control(1, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 1)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

        c2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                win.setText("");
                int fila= game.control(2, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 2)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

        c3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                win.setText("");
                int fila= game.control(3, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 3)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

        c4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                win.setText("");
                int fila= game.control(4, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 4)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

        c5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                win.setText("");
                int fila= game.control(5, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 5)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

        c6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                win.setText("");
                int fila= game.control(6, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 6)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

        c7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {

                win.setText("");
                int fila= game.control(7, tipo);
                jalaMatrizABotones(game.getMatrizFichas());

                if(game.ganastePartida(game, tipo, fila, 7)) {
                    if(game.altaPartidaGanada(actual.getNombre()))
                        win.setText("Ganaste la partida: "+actual);
                    else
                        win.setText(game.ganadorDePartidas(game.getArreglo()));
                }

                if(tipo.equals("o")) {
                    tipo="x";
                    actual=game.getPlayer2();
                }
                else {
                    tipo="o";
                    actual=game.getPlayer1();
                }

            }
        });

    }
    public String setTexto(String a) {

        if(a==null)
            return "";
        else
            return a;
    }
    public void jalaMatrizABotones(String [][] matrix) {
        b_0_0.setText(""+setTexto(matrix[0][0]));
        b_0_1.setText(""+setTexto(matrix[0][1]));
        b_0_2.setText(""+setTexto(matrix[0][2]));
        b_0_3.setText(""+setTexto(matrix[0][3]));
        b_0_4.setText(""+setTexto(matrix[0][4]));
        b_0_5.setText(""+setTexto(matrix[0][5]));
        b_0_6.setText(""+setTexto(matrix[0][6]));
        b_1_0.setText(""+setTexto(matrix[1][0]));
        b_1_1.setText(""+setTexto(matrix[1][1]));
        b_1_2.setText(""+setTexto(matrix[1][2]));
        b_1_3.setText(""+setTexto(matrix[1][3]));
        b_1_4.setText(""+setTexto(matrix[1][4]));
        b_1_5.setText(""+setTexto(matrix[1][5]));
        b_1_6.setText(""+setTexto(matrix[1][6]));
        b_2_0.setText(""+setTexto(matrix[2][0]));
        b_2_1.setText(""+setTexto(matrix[2][1]));
        b_2_2.setText(""+setTexto(matrix[2][2]));
        b_2_3.setText(""+setTexto(matrix[2][3]));
        b_2_4.setText(""+setTexto(matrix[2][4]));
        b_2_5.setText(""+setTexto(matrix[2][5]));
        b_2_6.setText(""+setTexto(matrix[2][6]));
        b_3_0.setText(""+setTexto(matrix[3][0]));
        b_3_1.setText(""+setTexto(matrix[3][1]));
        b_3_2.setText(""+setTexto(matrix[3][2]));
        b_3_3.setText(""+setTexto(matrix[3][3]));
        b_3_4.setText(""+setTexto(matrix[3][4]));
        b_3_5.setText(""+setTexto(matrix[3][5]));
        b_3_6.setText(""+setTexto(matrix[3][6]));
        b_4_0.setText(""+setTexto(matrix[4][0]));
        b_4_1.setText(""+setTexto(matrix[4][1]));
        b_4_2.setText(""+setTexto(matrix[4][2]));
        b_4_3.setText(""+setTexto(matrix[4][3]));
        b_4_4.setText(""+setTexto(matrix[4][4]));
        b_4_5.setText(""+setTexto(matrix[4][5]));
        b_4_6.setText(""+setTexto(matrix[4][6]));
        b_5_0.setText(""+setTexto(matrix[5][0]));
        b_5_1.setText(""+setTexto(matrix[5][1]));
        b_5_2.setText(""+setTexto(matrix[5][2]));
        b_5_3.setText(""+setTexto(matrix[5][3]));
        b_5_4.setText(""+setTexto(matrix[5][4]));
        b_5_5.setText(""+setTexto(matrix[5][5]));
        b_5_6.setText(""+setTexto(matrix[5][6]));

    }

    public static void main(String [] args) {
        File miArchivo= new File("Sede.txt");
        String txt="";
        try {
            Scanner lee = new Scanner(miArchivo);
            txt=lee.next();
        }
        catch(Exception e) {
            e.getMessage();
        }


        new ControladorConecta4Tablero(txt);
    }

}
