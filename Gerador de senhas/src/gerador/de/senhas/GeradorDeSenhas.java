/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gerador.de.senhas;

/**
 *
 * @author pedro
 */
import java.util.Random;
import javax.swing.JOptionPane;
public class GeradorDeSenhas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random random = new Random();
        
        String caracteres = "";
        String senha = "";
        int tamanho = Integer.parseInt(JOptionPane.showInputDialog(null, "Qual o tamanho da senha?"));
        String numeros = "0123456789";
        String letras = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String simbolos = "!@#$%&*()_-+={}[]<>/|?";
        
        String usarLetras = JOptionPane.showInputDialog("Deseja usar letras?(s/n)");
        String usarNumeros = JOptionPane.showInputDialog("Deseja usar números?(s/n)");
        String usarSimbolos = JOptionPane.showInputDialog("Deseja usar símbolos?(s/n)");
        
        if (usarLetras.equalsIgnoreCase("s")){
            caracteres += letras;
        }
        if (usarNumeros.equalsIgnoreCase("s")){
            caracteres += numeros;
        }
        if (usarSimbolos.equalsIgnoreCase("s")){
            caracteres += simbolos;
        }
        if (caracteres.isEmpty()){
            System.out.println("Use pelo menos um tipo de caractere");
            return;
        }
        
        for (int i = 0; i < tamanho; i++){
            int indice = random.nextInt(caracteres.length());
            senha += caracteres.charAt(indice);
        }
        
        System.out.println("Senha gerada: " + senha);
        // TODO code application logic here
    }
    
}
