
import javax.swing.*;

import java.util.Scanner;

import java.awt.*;
import java.io.File;


public class VistaConecta4Tablero extends JFrame{


        //ATRIBUTOS O ELEMENTOS DEL FRAME

        private static final long serialVersionUID = 1L;

        protected JLabel lblTitle;
        protected JButton 	b_0_0 ,b_0_1 ,b_0_2 ,b_0_3 ,b_0_4 ,b_0_5 ,b_0_6 ,
                            b_1_0 ,b_1_1 ,b_1_2 ,b_1_3 ,b_1_4 ,b_1_5 ,b_1_6 ,
                            b_2_0 ,b_2_1 ,b_2_2 ,b_2_3 ,b_2_4 ,b_2_5 ,b_2_6 ,
                            b_3_0 ,b_3_1 ,b_3_2 ,b_3_3 ,b_3_4 ,b_3_5 ,b_3_6 ,
                            b_4_0 ,b_4_1 ,b_4_2 ,b_4_3 ,b_4_4 ,b_4_5 ,b_4_6 ,
                            b_5_0 ,b_5_1 ,b_5_2 ,b_5_3 ,b_5_4 ,b_5_5 ,b_5_6 ;
        protected JButton c1;
        protected JButton c2;
        protected JButton c3;
        protected JButton c4;
        protected JButton c5;
        protected JButton c6;
        protected JButton c7;
        protected Conecta4 game;
        protected JButton jugar;

        protected int cont=1;

        protected JLabel win ;
        protected JButton btnReiniciar;
        protected JTextField textField;
        protected JTextField textField_1;

        /**METODO QUE CONSTRYE LA VISTA DE LA APLICACION*/
        public VistaConecta4Tablero(String title){
            super(title);



            game= new Conecta4();

            getContentPane().setBackground(new Color(70, 130, 180));

            this.setBounds(180, 60, 800, 500);
            this.setResizable(false);
            this.setVisible(true);
            this.setDefaultCloseOperation(EXIT_ON_CLOSE);
            getContentPane().setLayout(null);

            /**LABEL: LBL_TITLE */
            lblTitle = new JLabel("Conecta 4");
            lblTitle.setBounds(319, 0, 178, 71);
            lblTitle.setForeground(new Color(255, 255, 255));
            lblTitle.setFont(new Font("Dialog", Font.BOLD, 28));
            getContentPane().add(lblTitle);
            lblTitle.setOpaque(false);

            /**INSTANCIA DE LOS BOTONES_CASILLAS*/
            b_0_0 = new JButton(" ");
            b_0_0.setBounds(5, 5, 75, 29);
            b_0_1 = new JButton(" ");
            b_0_1.setBounds(85, 5, 75, 29);
            b_0_2 = new JButton(" ");
            b_0_2.setBounds(165, 5, 75, 29);
            b_0_3 = new JButton(" ");
            b_0_3.setBounds(245, 5, 75, 29);
            b_0_4 = new JButton(" ");
            b_0_4.setBounds(325, 5, 75, 29);
            b_0_5 = new JButton(" ");
            b_0_5.setBounds(405, 5, 75, 29);
            b_0_6 = new JButton(" ");
            b_0_6.setBounds(485, 5, 75, 29);
            b_1_0 = new JButton(" ");
            b_1_0.setBounds(5, 39, 75, 29);
            b_1_1 = new JButton(" ");
            b_1_1.setBounds(85, 39, 75, 29);
            b_1_2 = new JButton(" ");
            b_1_2.setBounds(165, 39, 75, 29);
            b_1_3 = new JButton(" ");
            b_1_3.setBounds(245, 39, 75, 29);
            b_1_4 = new JButton(" ");
            b_1_4.setBounds(325, 39, 75, 29);
            b_1_5 = new JButton(" ");
            b_1_5.setBounds(405, 39, 75, 29);
            b_1_6 = new JButton(" ");
            b_1_6.setBounds(485, 39, 75, 29);
            b_2_0 = new JButton(" ");
            b_2_0.setBounds(5, 73, 75, 29);
            b_2_1 = new JButton(" ");
            b_2_1.setBounds(85, 73, 75, 29);
            b_2_2 = new JButton(" ");
            b_2_2.setBounds(165, 73, 75, 29);
            b_2_3 = new JButton(" ");
            b_2_3.setBounds(245, 73, 75, 29);
            b_2_4 = new JButton(" ");
            b_2_4.setBounds(325, 73, 75, 29);
            b_2_5 = new JButton(" ");
            b_2_5.setBounds(405, 73, 75, 29);
            b_2_6 = new JButton(" ");
            b_2_6.setBounds(485, 73, 75, 29);
            b_3_0 = new JButton(" ");
            b_3_0.setBounds(5, 107, 75, 29);
            b_3_1 = new JButton(" ");
            b_3_1.setBounds(85, 107, 75, 29);
            b_3_2 = new JButton(" ");
            b_3_2.setBounds(165, 107, 75, 29);
            b_3_3 = new JButton(" ");
            b_3_3.setBounds(245, 107, 75, 29);
            b_3_4 = new JButton(" ");
            b_3_4.setBounds(325, 107, 75, 29);
            b_3_5 = new JButton(" ");
            b_3_5.setBounds(405, 107, 75, 29);
            b_3_6 = new JButton(" ");
            b_3_6.setBounds(485, 107, 75, 29);
            b_4_0 = new JButton(" ");
            b_4_0.setBounds(5, 141, 75, 29);
            b_4_1 = new JButton(" ");
            b_4_1.setBounds(85, 141, 75, 29);
            b_4_2 = new JButton(" ");
            b_4_2.setBounds(165, 141, 75, 29);
            b_4_3 = new JButton(" ");
            b_4_3.setBounds(245, 141, 75, 29);
            b_4_4 = new JButton(" ");
            b_4_4.setBounds(325, 141, 75, 29);
            b_4_5 = new JButton(" ");
            b_4_5.setBounds(405, 141, 75, 29);
            b_4_6 = new JButton(" ");
            b_4_6.setBounds(485, 141, 75, 29);
            b_5_0 = new JButton(" ");
            b_5_0.setBounds(5, 175, 75, 29);
            b_5_1 = new JButton(" ");
            b_5_1.setBounds(85, 175, 75, 29);
            b_5_2 = new JButton(" ");
            b_5_2.setBounds(165, 175, 75, 29);
            b_5_3 = new JButton(" ");
            b_5_3.setBounds(245, 175, 75, 29);
            b_5_4 = new JButton(" ");
            b_5_4.setBounds(325, 175, 75, 29);
            b_5_5 = new JButton(" ");
            b_5_5.setBounds(405, 175, 75, 29);
            b_5_6 = new JButton(" ");
            b_5_6.setBounds(485, 175, 75, 29);


            JPanel panel = new JPanel();
            panel.setBackground(new Color(70, 130, 180));
            panel.setBounds(119, 125, 566, 216);
            getContentPane().add(panel);
            panel.setOpaque(false);
            panel.setLayout(null);
            panel.add(b_0_0);
            panel.add(b_0_1);
            panel.add(b_0_2);
            panel.add(b_0_3);
            panel.add(b_0_4);
            panel.add(b_0_5);
            panel.add(b_0_6);
            panel.add(b_1_0);
            panel.add(b_1_1);
            panel.add(b_1_2);
            panel.add(b_1_3);
            panel.add(b_1_4);
            panel.add(b_1_5);
            panel.add(b_1_6);
            panel.add(b_2_0);
            panel.add(b_2_1);
            panel.add(b_2_2);
            panel.add(b_2_3);
            panel.add(b_2_4);
            panel.add(b_2_5);
            panel.add(b_2_6);
            panel.add(b_3_0);
            panel.add(b_3_1);
            panel.add(b_3_2);
            panel.add(b_3_3);
            panel.add(b_3_4);
            panel.add(b_3_5);
            panel.add(b_3_6);
            panel.add(b_4_0);
            panel.add(b_4_1);
            panel.add(b_4_2);
            panel.add(b_4_3);
            panel.add(b_4_4);
            panel.add(b_4_5);
            panel.add(b_4_6);
            panel.add(b_5_0);
            panel.add(b_5_1);
            panel.add(b_5_2);
            panel.add(b_5_3);
            panel.add(b_5_4);
            panel.add(b_5_5);
            panel.add(b_5_6);

            c1 = new JButton("1");

            c1.setBounds(141, 59, 49, 41);
            getContentPane().add(c1);

            c2 = new JButton("2");
            c2.setBounds(219, 59, 49, 41);
            getContentPane().add(c2);

            c3 = new JButton("3");
            c3.setBounds(298, 59, 49, 41);
            getContentPane().add(c3);

            c4 = new JButton("4");
            c4.setBounds(379, 59, 49, 41);
            getContentPane().add(c4);

            c5 = new JButton("5");
            c5.setBounds(460, 59, 49, 41);
            getContentPane().add(c5);

            c6 = new JButton("6");
            c6.setBounds(538, 59, 49, 41);
            getContentPane().add(c6);

            c7 = new JButton("7");
            c7.setBounds(618, 59, 49, 41);
            getContentPane().add(c7);

            win = new JLabel("Registrar:");
            win.setHorizontalAlignment(SwingConstants.CENTER);
            win.setForeground(Color.WHITE);
            win.setFont(new Font("Dialog", Font.BOLD, 28));
            win.setBounds(141, 330, 514, 71);
            getContentPane().add(win);

            btnReiniciar = new JButton("Reiniciar");
            btnReiniciar.setBounds(685, 6, 98, 36);
            getContentPane().add(btnReiniciar);

            jugar= new JButton("Jugar");
            jugar.setForeground(new Color(100, 149, 237));
            jugar.setFont(new Font("Lucida Grande", Font.PLAIN, 19));
            jugar.setBounds(346, 403, 136, 41);
            getContentPane().add(jugar);

            textField = new JTextField();
            textField.setBounds(139, 403, 147, 45);
            getContentPane().add(textField);
            textField.setHorizontalAlignment(SwingConstants.CENTER);
            textField.setColumns(10);

            textField_1 = new JTextField();
            textField_1.setBounds(538, 403, 136, 45);
            getContentPane().add(textField_1);
            textField_1.setHorizontalAlignment(SwingConstants.CENTER);
            textField_1.setColumns(10);

            this.repaint();
        }
    /**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
    public static void main(String[] args){
        File miArchivo= new File("Sede.txt");
        String txt="";
        try {
            Scanner lee = new Scanner(miArchivo);
            txt=lee.next();
        }
        catch(Exception e) {
            e.getMessage();
        }

        new VistaConecta4Tablero(txt);
    }
}
