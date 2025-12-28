package codigo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;
import java.io.IOException;
import java.io.File;

public class Ventana extends JFrame implements KeyListener{
    private Container co;
    private GridBagConstraints gbc;
    private Insets inse;
    private Font letra;
    private JScrollPane sp;
    private JLabel enero, mostrarTareas;
    private JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15,b16,b17,b18,b19,b20,b21,b22,b23,b24,b25,b26,b27,b28,b29,b30,b31, verTareas, borrar;
    private JTextField numero;
    private JTextArea area;
    
    public Ventana(){
        super("Calendario de actividades de Enero 2026");
        this.setSize(480, 500);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        
        co = this.getContentPane();
        co.setLayout(new GridBagLayout());
        gbc = new GridBagConstraints();
        inse = new Insets(1,1,2,2);
        gbc.insets = inse;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        
        letra = new Font("Tahoma", Font.BOLD,11);
        
        enero = new JLabel("  ENERO");
        gbc.gridx = 3;
        gbc.gridy = 0;
        enero.setFont(letra);
        co.add(enero, gbc);
        
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        
        b1 = new JButton("1");
        gbc.gridx = 0;
        gbc.gridy = 1;
        b1.setFont(letra);
        co.add(b1,gbc);
        
        b2 = new JButton("2");
        gbc.gridx = 1;
        gbc.gridy = 1;
        b2.setFont(letra);
        co.add(b2,gbc);
        
        b3 = new JButton("3");
        gbc.gridx = 2;
        gbc.gridy = 1;
        b3.setFont(letra);
        co.add(b3,gbc);
        
        b4 = new JButton("4");
        gbc.gridx = 3;
        gbc.gridy = 1;
        b4.setFont(letra);
        co.add(b4,gbc);
        
        b5 = new JButton("5");
        gbc.gridx = 4;
        gbc.gridy = 1;
        b5.setFont(letra);
        co.add(b5,gbc);
        
        b6 = new JButton("6");
        gbc.gridx = 5;
        gbc.gridy = 1;
        b6.setFont(letra);
        co.add(b6,gbc);
        
        b7 = new JButton("7");
        gbc.gridx = 6;
        gbc.gridy = 1;
        b7.setFont(letra);
        co.add(b7,gbc);
        
        b8 = new JButton("8");
        gbc.gridx = 0;
        gbc.gridy = 2;
        b8.setFont(letra);
        co.add(b8,gbc);
        
        b9 = new JButton("9");
        gbc.gridx = 1;
        gbc.gridy = 2;
        b9.setFont(letra);
        co.add(b9,gbc);
        
        b10 = new JButton("10");
        gbc.gridx = 2;
        gbc.gridy = 2;
        b10.setFont(letra);
        co.add(b10,gbc);
        
        b11 = new JButton("11");
        gbc.gridx = 3;
        gbc.gridy = 2;
        b11.setFont(letra);
        co.add(b11,gbc);
        
        b12 = new JButton("12");
        gbc.gridx = 4;
        gbc.gridy = 2;
        b12.setFont(letra);
        co.add(b12,gbc);
        
        b13 = new JButton("13");
        gbc.gridx = 5;
        gbc.gridy = 2;
        b13.setFont(letra);
        co.add(b13,gbc);
        
        b14 = new JButton("14");
        gbc.gridx = 6;
        gbc.gridy = 2;
        b14.setFont(letra);
        co.add(b14,gbc);
        
        b15 = new JButton("15");
        gbc.gridx = 0;
        gbc.gridy = 3;
        b15.setFont(letra);
        co.add(b15,gbc);
        
        b16 = new JButton("16");
        gbc.gridx = 1;
        gbc.gridy = 3;
        b16.setFont(letra);
        co.add(b16,gbc);
        
        b17 = new JButton("17");
        gbc.gridx = 2;
        gbc.gridy = 3;
        b17.setFont(letra);
        co.add(b17,gbc);
        
        b18 = new JButton("18");
        gbc.gridx = 3;
        gbc.gridy = 3;
        b18.setFont(letra);
        co.add(b18,gbc);
        
        b19 = new JButton("19");
        gbc.gridx = 4;
        gbc.gridy = 3;
        b19.setFont(letra);
        co.add(b19,gbc);
        
        b20 = new JButton("20");
        gbc.gridx = 5;
        gbc.gridy = 3;
        b20.setFont(letra);
        co.add(b20,gbc);
        
        b21 = new JButton("21");
        gbc.gridx = 6;
        gbc.gridy = 3;
        b21.setFont(letra);
        co.add(b21,gbc);
        
        b22 = new JButton("22");
        gbc.gridx = 0;
        gbc.gridy = 4;
        b22.setFont(letra);
        co.add(b22,gbc);
        
        b23 = new JButton("23");
        gbc.gridx = 1;
        gbc.gridy = 4;
        b23.setFont(letra);
        co.add(b23,gbc);
        
        b24 = new JButton("24");
        gbc.gridx = 2;
        gbc.gridy = 4;
        b24.setFont(letra);
        co.add(b24,gbc);
       
        b25 = new JButton("25");
        gbc.gridx = 3;
        gbc.gridy = 4;
        b25.setFont(letra);
        co.add(b25,gbc);
        
        b26 = new JButton("26");
        gbc.gridx = 4;
        gbc.gridy = 4;
        b26.setFont(letra);
        co.add(b26,gbc);
        
        b27 = new JButton("27");
        gbc.gridx = 5;
        gbc.gridy = 4;
        b27.setFont(letra);
        co.add(b27,gbc);
        
        b28 = new JButton("28");
        gbc.gridx = 6;
        gbc.gridy = 4;
        b28.setFont(letra);
        co.add(b28,gbc);
        
        b29 = new JButton("29");
        gbc.gridx = 0;
        gbc.gridy = 5;
        b29.setFont(letra);
        co.add(b29,gbc);
        
        b30 = new JButton("30");
        gbc.gridx = 1;
        gbc.gridy = 5;
        b30.setFont(letra);
        co.add(b30,gbc);
        
        b31 = new JButton("31");
        gbc.gridx = 2;
        gbc.gridy = 5;
        b31.setFont(letra);
        co.add(b31,gbc);
        
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        
        verTareas = new JButton("VER TAREAS");
        gbc.gridx = 5;
        gbc.gridy = 6;
        verTareas.setFont(letra);
        co.add(verTareas,gbc);
        
        mostrarTareas = new JLabel("Mostrar Tareas:");
        gbc.gridx = 0;
        gbc.gridy = 8;
        mostrarTareas.setFont(letra);
        co.add(mostrarTareas, gbc);
        
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        
        numero = new JTextField(3);
        gbc.gridx = 2;
        gbc.gridy = 8;
        numero.setFont(letra);
        co.add(numero, gbc);
        
        numero.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    int tam = Arreglos.dimension();
                    String matriz[][] = new String[tam][3];
                    int numeros[] = Arreglos.llenar(matriz);
                    try{
                        if(Integer.parseInt(numero.getText())>0 && Integer.parseInt(numero.getText())<32){
                            boolean s = false;
                            int contador = -1;
                            for(int i = 0; i<numeros.length;i++){
                                if(s == true){
                                    i = numeros.length;
                                }
                                else{
                                    if(Integer.parseInt(numero.getText())==numeros[i]){
                                        s = true;
                                    }
                                    contador++;
                                }
                            }
                            if(s==true){
                                area.setText("");
                                area.append("Materia: "+ matriz[contador][0]);
                                area.append("\nTipo: "+ matriz[contador][1]);
                                area.append("\nEstado: "+ matriz[contador][2]);
                            }
                            else{
                                area.setText("");
                                area.append("No se encontraron eventos para este día");
                            }
                        }
                        else{
                            JOptionPane.showMessageDialog(null,"Ingrese un día válido","Error, día no existe",0);
                            numero.setText("");
                        }
                    }
                    catch(NumberFormatException exx){
                        JOptionPane.showMessageDialog(null,"Ingrese un día válido","Error entrada vacía",0);
                    }
                }
                catch(IOException ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error al cargar sus eventos, por favor revise su agenda" + ex.getMessage(),"Error en el archivo",0);
                }
            }
        });
        
        gbc.gridheight = 1;
        gbc.gridwidth = 7;
        
        area = new JTextArea(10, 10);
        gbc.gridx = 0;
        gbc.gridy = 9;
        area.setFont(letra);
        area.setEditable(false);
        sp = new JScrollPane(area);
        sp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        co.add(sp, gbc);
        
        gbc.gridwidth = 2;
        
        borrar = new JButton("Borrar");
        gbc.gridx = 0;
        gbc.gridy = 10;
        borrar.setFont(letra);
        co.add(borrar, gbc);
        
        borrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                numero.setText("");
                area.setText("");
                numero.requestFocus();
            }
        });
        verTareas.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                        
            Ventana.color(b1);
            Ventana.color(b2);
            Ventana.color(b3);
            Ventana.color(b4);
            Ventana.color(b5);
            Ventana.color(b6);
            Ventana.color(b7);
            Ventana.color(b8);
            Ventana.color(b9);
            Ventana.color(b10);
        
            Ventana.color(b11);
            Ventana.color(b12);
            Ventana.color(b13);
            Ventana.color(b14);
            Ventana.color(b15);
            Ventana.color(b16);
            Ventana.color(b17);
            Ventana.color(b18);
            Ventana.color(b19);
            Ventana.color(b20);
        
            Ventana.color(b21);
            Ventana.color(b22);
            Ventana.color(b23);
            Ventana.color(b24);
            Ventana.color(b25);
            Ventana.color(b26);
            Ventana.color(b27);
            Ventana.color(b28);
            Ventana.color(b29);
            Ventana.color(b30);
        
            Ventana.color(b31);
            }
        });
        numero.addKeyListener(this);
        numero.addFocusListener(new Foco());
    }
    public static void color(JButton b){
        try{
            int tam = Arreglos.dimension();
            String matriz[][] = new String[tam][3];
            int numeros[] = Arreglos.llenar(matriz);
            boolean s = false;
            int contador = -1;
            for(int i = 0; i<numeros.length;i++){
                if(s == true){
                    i = numeros.length;
                 }
                else{
                    if(Integer.parseInt(b.getText())==numeros[i]){
                        s = true;
                    }
                contador++;
                } 
            }
            if(s==true){
                if(matriz[contador][2].equals("Estudiando")){
                    b.setBackground(Color.GREEN);
                }
                if(matriz[contador][2].equals("Pendiente")){
                    b.setBackground(Color.orange);
                }
                if(matriz[contador][2].equals("Urgente")){
                    b.setBackground(Color.red);
                }
            }
        }
        catch(IOException ex){
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al cargar sus eventos, por favor revise su agenda" + ex.getMessage());
        }
    }
    public void keyPressed(KeyEvent e){}
    public void keyReleased(KeyEvent e){}
    public void keyTyped(KeyEvent e){
        if(e.getKeyChar()<'0' || e.getKeyChar()>'9'){
            e.consume();
        }
        if(e.getKeyChar()==' '){
            e.consume();
        }
    }
}
