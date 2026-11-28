public class Cardio extends Exercicio {

    private double velocidadeMediaKmH;

    public Cardio(String nome, int duracaoMinbutos, double velocidadeMediaKmH) {
        super(nome, duracaoMinbutos);
        this.velocidadeMediaKmH = velocidadeMediaKmH;
    }

    @Override
    public double calcularGastoCalorico(double pesoAlunoKg) {
        return duracaoMinutos * 8.0;
    }
}
