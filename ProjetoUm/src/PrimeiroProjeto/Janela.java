package PrimeiroProjeto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;
import java.text.DecimalFormat;
import javax.swing.JOptionPane;

public class Janela {
    public static void main(String[] args) {
        JFrame Inicio = new JFrame();
        Inicio.setIconImage(new ImageIcon(Janela.class.getResource("/PrimeiroProjeto/imagens/icone.png")
        ).getImage());
        Inicio.setSize(600,800);
        Inicio.setVisible(true);
        Inicio.setTitle("Primeiro projeto");
        Inicio.setLayout(null);
        Inicio.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);



        JLabel lblLogin = new JLabel("Login: ");
        Inicio.add(lblLogin);
        lblLogin.setVisible(true);
        lblLogin.setBounds(150,250,50,30);

        JTextField Login = new JTextField();
        Inicio.add(Login);
        Login.setBounds(200,250,160,30);
        Login.setVisible(true);

        JLabel lblSenha = new JLabel("Senha: ");
        Inicio.add(lblSenha);
        lblSenha.setVisible(true);
        lblSenha.setBounds(150,310,50,30);

        JPasswordField Senha = new JPasswordField();
        Inicio.add(Senha);
        Senha.setVisible(true);
        Senha.setBounds(200,310,160,30);

        Senha.setText("SENHA");

        JButton btnEntrar = new JButton("ENTRAR");
        Inicio.add(btnEntrar);
        btnEntrar.setVisible(true);
        btnEntrar.setBounds(200,400,160,30);


        //TÁ TUDO ERRADO AMANHA ARRUMO
        btnEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             String Usuario = Login.getText();
             char[] Password = Senha.getPassword();
             String Value = new String(Password);





            }
        });





    }
}
