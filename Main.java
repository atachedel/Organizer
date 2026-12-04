public class Main {
    public static void main (String [] args){
        Estoque e1 = new Estoque( "adegilson");
        Categoria c1 = new Categoria("makitas", e1);
        Usuario n1 = new Usuario("Jhonny", "silverhand@gmail.com", "fuckAras@ka");
        Item i1 =  new Item("Makita", 1000, 19.5, 67, c1);
        Item i2 = new Item("Makitinha", 28.05, 20, 10, c1);

        n1.criarItem("Makitao", 1000, 19.5, 67, c1);
        
        c1.adicionarItem(i1);
        c1.adicionarItem(i2);

        System.out.println("Itens da categoria " + c1.getNome() + ":");
        c1.somartotal();
    }
}
