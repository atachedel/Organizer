import javax.swing.SwingUtilities;

//classe principal: so abre a janela do sistema
public class Main {
    public static void main (String [] args){
        //o Swing pede que a janela seja criada na thread de interface
        SwingUtilities.invokeLater(() -> new TelaEstoque().setVisible(true));


        // Validações
        
    }
}
