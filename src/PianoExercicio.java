public class PianoExercicio extends InstrumentoMusical {
    private int numeroTeclas;

    public PianoExercicio(String nome_p, String material_p, int numeroTeclas_p) {
        super(nome_p, material_p);
        this.numeroTeclas = numeroTeclas_p;
    }

    @Override
    public void tocar() {
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Teclas: " + getNumeroTeclas());
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a afinação das " + getNumeroTeclas() + " teclas.");
    }

    public int getNumeroTeclas() {
        return numeroTeclas;
    }
}
