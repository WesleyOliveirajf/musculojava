public abstract class Exercicio {
    private String nome;
    protected int duracaoMinutos;

    public Exercicio (String nome, int duracaoMinbutos){
        this.nome = nome;
        this.duracaoMinutos = duracaoMinbutos;
    }
    public abstract double calcularGastoCalorico(double pesoAlunoKg);

    public String getNome(){
        return nome;
    }

    public int getDuracaoMinutos(){
        return duracaoMinutos;
    }

    Exercicio supino = new Musculacao("Supino Reto", 10, 4,5,20 );
    Exercicio corrida = new Cardio("Corrida na esteira", 20,10.0);
}
