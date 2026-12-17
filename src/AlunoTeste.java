
public class AlunoTeste {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Victor");
        aluno1.setIdade(23);
        aluno1.setNota1(8);
        aluno1.setNota2(6);
        aluno1.calcularMedia();

        System.out.println("Nome: " + aluno1.getNome() + " - Nota 1: " + aluno1.getNota1() + " - Nota 2: " + aluno1.getNota2() + " - Média: " + aluno1.getMedia());
        System.out.println("Situação: " + aluno1.verificarAprovacao());

        try {
            Aluno aluno2 = new Aluno();
            aluno2.setNome("Mariana");
            aluno2.setIdade(22);
            aluno2.setNota1(3);
            aluno2.calcularMedia(); // Tentativa de calcular a média sem informar a segunda nota
            System.out.println("Nome: " + aluno2.getNome() + " - Nota 1: " + aluno2.getNota1() + " - Nota 2: " + aluno2.getNota2() + " - Média: " + aluno2.getMedia());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao calcular a média do aluno(a): " + e.getMessage());
        }

        try {
            Aluno alunoInvalido = new Aluno();
            alunoInvalido.setNome("Lucas");
            alunoInvalido.setIdade(25);
            alunoInvalido.setNota1(11); // Tentativa de definir uma nota inválida
            alunoInvalido.setNota2(5);
            alunoInvalido.calcularMedia();
            System.out.println("Nome: " + alunoInvalido.getNome() + " - Nota 1: " + alunoInvalido.getNota1() + " - Nota 2: " + alunoInvalido.getNota2() + " - Média: " + alunoInvalido.getMedia());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao definir a nota do aluno(a): " + e.getMessage());
        }

        try {
            Aluno aluno6 = new Aluno();
            aluno6.setNome("Juliana");
            aluno6.setIdade(22);
            aluno6.setNota1(8);
            aluno6.setNota2(6);
            aluno6.calcularMedia();
            aluno6.setNota1(10); // Tentativa de definir uma apos o calculo da média, o que deve invalidar a média calculada anteriormente

            System.out.println("Nome: " + aluno6.getNome() + " - Nota 1: " + aluno6.getNota1() + " - Nota 2: " + aluno6.getNota2() + " - Média: " + aluno6.getMedia());
        } catch (IllegalStateException e) {
            System.out.println("Erro ao acessar a média do aluno(a): " + e.getMessage());
        }
    }
}
