import java.time.Instant;

public class Carro {

    int anoAtual = 2026;
    String modelo;
    String cor;
    int ano;

    void exibirModelo(){
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
        System.out.println("Ano: " + ano);
    }
    int idadeCarro(){
        int idade = anoAtual - ano;
        return idade;
    }
}
