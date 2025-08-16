//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Lucas Silva", "202401");
        System.out.println("Nome do aluno: " + aluno1.getNome());
        System.out.println("Matrícula: " + aluno1.getMatricula());

        Produto caneca = new Produto("Caneca de Café");
        caneca.setPreco(25.50);
        System.out.println("Preço da caneca: R$" + caneca.getPreco());

        caneca.setPreco(-10.0); // Tentativa de atribuir preço inválido
        System.out.println("Preço final da caneca: R$" + caneca.getPreco());


    }
}