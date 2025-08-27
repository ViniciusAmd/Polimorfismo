public class PetShop{
    public static void main(String[] args){
        
        Animal animais[]= {new Gato(), new Cachorro(), new Papagaio()};

        for (int i = 0; i < animais.length; i++){
            System.out.println("Animal " + (i+1) + ":");
            animais[i].falar();
        }

    }
}