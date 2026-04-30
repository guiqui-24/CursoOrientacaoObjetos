public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.modelo = "Ford";
        carro.cor = "Azul";
        carro.ano = 1998;

        carro.exibirModelo();
        System.out.println("Idade do carro: " + carro.idadeCarro()+" Anos");

    }
}