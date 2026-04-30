public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("PC", 5000);

        System.out.println("Nome: " + produto.getNome());
        System.out.println("Preco: R$" + produto.getPreco());

        produto.aplicarDesconto(15);
        System.out.println("Valor com desconto: R$" + produto.getPreco());

    }
}