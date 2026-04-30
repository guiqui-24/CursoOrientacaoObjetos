public class Main {
    public static void main(String[] args) {
        Musica m1 = new Musica();
        m1.titulo = "Problemas de um Milionário";
        m1.artista = "WIU";
        m1.anoLancamento = 2024;

        m1.exibirFicha();
        m1.avalia(8);
        m1.avalia(9);
        m1.avalia(10);
        System.out.println(m1.avaliacao);
        System.out.println(m1.numAvaliacoes);
        System.out.println(m1.media());

    }
}