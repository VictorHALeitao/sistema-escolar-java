
public class Aluno {

    private String nome;
    private int idade;
    private double nota1;
    private double nota2;
    private double media;
    private boolean nota1Informada;
    private boolean nota2Informada;
    private boolean mediaCalculada;

    //Metodos getters
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getMedia() {
        if (!mediaCalculada) {
            throw new IllegalStateException("A média desatualizada ou não calculada. Por favor, calcule a média antes de acessá-la.");
        }
        return media;
    }

    public boolean isNota1Informada() {
        return nota1Informada;
    }

    public boolean isNota2Informada() {
        return nota2Informada;
    }

    public boolean isMediaCalculada() {
        return mediaCalculada;
    }

    //Métodos setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setNota1(double nota1) {
        if (!Double.isFinite(nota1) || nota1 < 0 || nota1 > 10) {
            throw new IllegalArgumentException("Nota inválida. A nota deve estar entre 0 e 10.");
        }
        this.nota1 = nota1;
        this.nota1Informada = true;
        this.mediaCalculada = false;
    }

    public void setNota2(double nota2) {
        if (!Double.isFinite(nota2) || nota2 < 0 || nota2 > 10) {
            throw new IllegalArgumentException("Nota inválida. A nota deve estar entre 0 e 10.");
        }
        this.nota2 = nota2;
        this.nota2Informada = true;
        this.mediaCalculada = false;
    }

    //Calcula a média das notas do aluno e armazena no atributo media
    public void calcularMedia() {
        if (!nota1Informada || !nota2Informada) {
            throw new IllegalStateException("Não é possível calcular a média. As notas não foram informadas.");
        }
        if (!Double.isFinite(nota1) || nota1 < 0 || nota1 > 10 || !Double.isFinite(nota2) || nota2 < 0 || nota2 > 10) {
            throw new IllegalArgumentException("Notas inválidas. As notas devem estar entre 0 e 10.");
        }
        media = (nota1 + nota2) / 2;
        this.mediaCalculada = true;

    }

    // Método para verificar se o aluno foi aprovado ou reprovado
    public String verificarAprovacao() {
        if (!mediaCalculada) {
            throw new IllegalStateException("Não é possível verificar a aprovação. A média não foi calculada.");
        }
        if (media >= 6) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
}
