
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

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Maria");
        aluno2.setIdade(22);
        aluno2.setNota1(7);
        aluno2.setNota2(9);
        aluno2.calcularMedia();

        System.out.println("Nome: " + aluno2.getNome() + " - Nota 1: " + aluno2.getNota1() + " - Nota 2: " + aluno2.getNota2() + " - Média: " + aluno2.getMedia());

        Aluno aluno3 = new Aluno();
        aluno3.setNome("Carlos");
        aluno3.setIdade(24);
        aluno3.setNota1(9);
        aluno3.calcularMedia();

        System.out.println("Nome: " + aluno3.getNome() + " - Nota 1: " + aluno3.getNota1() + " - Nota 2: " + aluno3.getNota2() + " - Média: " + aluno3.getMedia());

        Aluno aluno4 = new Aluno();
        aluno4.setNome("Ana");
        aluno4.setIdade(21);
        aluno4.setNota1(8);
        aluno4.setNota2(6);
        aluno4.calcularMedia();

        System.out.println("Nome: " + aluno4.getNome() + " - Nota 1: " + aluno4.getNota1() + " - Nota 2: " + aluno4.getNota2() + " - Média: " + aluno4.getMedia());
        System.out.println("Situação: " + aluno4.verificarAprovacao());

        Aluno aluno5 = new Aluno();
        aluno5.setNome("Paulo");
        aluno5.setIdade(20);
        aluno5.setNota1(7);
        aluno5.setNota2(8);
        aluno5.calcularMedia();

        System.out.println("Situação: " + aluno5.verificarAprovacao());
        System.out.println("Nome: " + aluno5.getNome() + " - Nota 1: " + aluno5.getNota1() + " - Nota 2: " + aluno5.getNota2() + " - Média: " + aluno5.getMedia());

        Aluno aluno6 = new Aluno();
        aluno6.setNome("Juliana");
        aluno6.setIdade(22);
        aluno6.setNota1(9);
        aluno6.setNota2(7);
        aluno6.calcularMedia();
        aluno6.setNota1(1); // Tentativa de definir uma apos o calculo da média, o que deve invalidar a média calculada anteriormente

        System.out.println("Nome: " + aluno6.getNome() + " - Nota 1: " + aluno6.getNota1() + " - Nota 2: " + aluno6.getNota2() + " - Média: " + aluno6.getMedia());
        System.out.println("Situação: " + aluno6.verificarAprovacao());
    }
}
