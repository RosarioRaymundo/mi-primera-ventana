import javax.swing.*;

class ventana{
    public static void main(String [] args){

        JFrame ventana = new JFrame("VENTANA CON BOTON");
        ventana.setVisible(true);
        ventana.setSize(800, 600); 
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);


        JButton boton = new JButton("-----ENVIAR MENSAJE-----");
        boton.setBounds(250, 250, 250, 50);  
        ventana.add(boton);

    }

}