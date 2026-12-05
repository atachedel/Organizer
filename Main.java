public class Main {
    public static void main (String [] args){
        Estoque e1 = new Estoque( "adegilson");
        Usuario n1 = new Usuario("Jhonny", "silverhand@gmail.com", "fuckAras@ka");
        Categoria c1 = new Categoria("makitas", e1);
        

        Item i1 = n1.criarItem("Makita", -1, -1, 67, c1);
        Item i2 = n1.criarItem("Makitinha", 28.05, 20, 10, c1);
        Item i3 = n1.criarItem("Makitao", 1000, 19.5, 67, c1);

        //teste
        Item teste = new Item("asfjialf", -1, -1, 67, c1);
        c1.adicionarItem(teste);

        System.out.println("Itens da categoria " + c1.getNome() + ":");
        c1.somartotal();
    }
}   
