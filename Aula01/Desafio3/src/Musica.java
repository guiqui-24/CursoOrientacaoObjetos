public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    double avaliacao;
    int numAvaliacoes;

    void exibirFicha(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("AnoLancamento: " + anoLancamento);
    }
    void avalia(double nota){
        avaliacao += nota;
        numAvaliacoes++;
    }
    double media(){
        return  avaliacao/numAvaliacoes;
    }
}
