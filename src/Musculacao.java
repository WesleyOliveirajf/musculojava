public class Musculacao extends Exercicio {

    private int series;
    private int repeticoes;
    private double cargaKg;

    public Musculacao(String nome, int duracaoMinbutos, int series, int repeticoes, double cargaKg) {
        super(nome, duracaoMinbutos);
        this.series = series;
        this.repeticoes = repeticoes;
        this.cargaKg = cargaKg;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public double getCargaKg() {
        return cargaKg;
    }

    public void setCargaKg(double cargaKg) {
        this.cargaKg = cargaKg;
    }

    @Override
    public double calcularGastoCalorico(double pesoAlunoKg) {
        return duracaoMinutos * 6.0 ;
    }
}
