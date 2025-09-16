import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //1
        ArrayList<String> lista = new ArrayList<>();
        lista.add("Bem-vindo");
        lista.add("Boa noite");
        lista.add("Bom dia");

        for (String string : lista){
            System.out.println(string);
        }

        System.out.println("-------------");

        //2
        Animal cachorro1 = new Cachorro("Cachorro", 9);
        Animal animal = (Animal) cachorro1; //casting de cachorro para animal
        animal.fichaAnimal();

        //3
        //verificação usando instanceof
        if (animal instanceof Cachorro){
            Cachorro cachorro = (Cachorro) animal;
            cachorro.Som();
        }

        System.out.println("-------------");

        //4
        Produto produto1 = new Produto("Kit 3 panelas", 20.00);
        Produto produto2 = new Produto("Garrafa", 24.90);
        Produto produto3 = new Produto("Espelho", 49.99);

        ArrayList<Produto> listaDeProdutos = new ArrayList<>();
        listaDeProdutos.add(produto1);
        listaDeProdutos.add(produto2);
        listaDeProdutos.add(produto3);

        for (Produto produto : listaDeProdutos){
            double media = 0;
            media += produto.preco / listaDeProdutos.size();
            System.out.printf("Preço da média de %s é %s \n", produto.nome, media);
        }

        System.out.println("-------------");

        //5
        contaBancaria c1 = new contaBancaria(330, 1500);
        contaBancaria c2 = new contaBancaria(712, 200);
        contaBancaria c3 = new contaBancaria(999, 12);

        ArrayList<contaBancaria> listaDeContas = new ArrayList<>();
        listaDeContas.add(c1);
        listaDeContas.add(c2);
        listaDeContas.add(c3);
        System.out.println(listaDeContas);

        for (contaBancaria conta : listaDeContas){
            if (conta.saldo > 500){
                System.out.printf("O maior saldo é da conta %s com %s", conta.numeroDaConta, conta.saldo);
            }

        }
        }
    }