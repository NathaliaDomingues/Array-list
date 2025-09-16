public class Cachorro extends Animal{
    public Cachorro(String especie, int idade){
        this.especie = especie;
        this.idade = idade;
    }

    public void Som(){
        System.out.println("Som: Latido");
    }
}