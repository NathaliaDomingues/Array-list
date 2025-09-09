import java.util.ArrayList;

public class Atividade {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        pessoa1.nome = "Romário";
        pessoa1.idade = 70;

        Pessoa pessoa2 = new Pessoa();
        pessoa2.nome = "Paula";
        pessoa2.idade = 26;

        Pessoa pessoa3 = new Pessoa();
        pessoa3.nome = "Lous";
        pessoa3.idade = 18;

        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();
        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);
        System.out.println("Tamanho da lista: " + listaDePessoas.size());
        System.out.println("Primeira pessoa: " + listaDePessoas.get(0).getNome() + "\n" + "Idade: " + pessoa1.getIdade());
        System.out.println(listaDePessoas);
    }
}