
public class Main {
    public static void main(String[] args) {
        IdadePessoa idade = new IdadePessoa();
        idade.setNome("Guilherme");
        idade.setIdade(23);

        IdadePessoa idade2 = new IdadePessoa();
        idade2.setNome("Julia");
        idade2.setIdade(27);

        System.out.println(idade.getNome() + " tem " + idade.getIdade());
        idade.verificarIdade();
        System.out.println(idade2.getNome() + " tem " + idade2.getIdade());
        idade2.verificarIdade();

    }
}