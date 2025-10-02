public class BateriaExercicio extends InstrumentoMusical {
    private int numeroPecas;

    public BateriaExercicio(String nome_p, String material_p, int numeroPecas_p) {
        super(nome_p, material_p);
        this.numeroPecas = numeroPecas_p;
    }

    @Override
    public void tocar() {
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Peças: " + getNumeroPecas());
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a afinação das " + getNumeroPecas() + " peças.");
    }

    public int getNumeroPecas() {
        return numeroPecas;
    }
}