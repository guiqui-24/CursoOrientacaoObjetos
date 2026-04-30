public class Filme {
    String nome;
    int anoLancamento;
    boolean plano;
    double somaDasAvaliacoes;
    int totalAvaliacao;
    int duracaoEmMinutos;

    void exibeFichaTecnica(){
        System.out.println("Nome: " + nome);
        System.out.println("AnoLancamento: " + anoLancamento);
        System.out.println("Incluido no plano: " + plano);
    }
    void avalia(double nota){
        somaDasAvaliacoes += nota;
        totalAvaliacao++;
    }
    double retornaMedia(){
        return somaDasAvaliacoes / totalAvaliacao;
    }
}
