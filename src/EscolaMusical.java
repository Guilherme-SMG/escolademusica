public class EscolaMusical {

    public static void main(String[] args) {
        System.out.println("Iniciando a Orquestra!!!");

        InstrumentoMusical[] banda = new InstrumentoMusical[5];

        banda[0] = new ViolaoExercicio("Violão Takamine", "Madeira Mogno", 6);
        banda[1] = new PianoExercicio("Piano Yamaha", "Madeira e Marfim Sintético", 88);
        banda[2] = new SaxofoneExercicio("Saxofone Selmer Paris", "Latão Dourado", "Alto");
        banda[3] = new FlautaExercicio("Flauta Muramatsu", "Prata Esterlina", "Transversal");
        banda[4] = new BateriaExercicio("Bateria Tama Starclassic", "Madeira de Bordo e Metal", 5);

        apresentarBanda(banda);

        System.out.println("A apresentação terminou com sucesso!!!");
    }

    public static void apresentarBanda(InstrumentoMusical[] banda) {

        for (InstrumentoMusical instrumento : banda) {
            System.out.println("=== " + instrumento.getNome() + " ===");
            instrumento.mostrarInformacoes();
            instrumento.afinar();
            instrumento.tocar();
            System.out.println();
        }
    }
}
