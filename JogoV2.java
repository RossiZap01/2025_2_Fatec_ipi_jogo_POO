import java.util.Random;

public class JogoV2{
    public static void main(String [] arg) throws Exception{

        var gerador = new Random();

        var p1 = new Personagem(5 , 10 , 2);
        var p2 = new Personagem(1 , 3 , 10);
        var p3 =  new Personagem();


        p1.nome = "Joao";
        p2.nome = "Branch";
        p3.nome = "Antonio";

        while(true){
            
            var PrimeiraAcao = gerador.nextInt(1,4);

            switch(PrimeiraAcao){
                case 1:
                    p1.cacar();
                    break;
                case 2:
                    p1.comer();
                    break;
                case 3:
                    p1.dormir();
                    break;
            }
            System.out.println(p1);
            System.out.println("***************************************");
            Thread.sleep(3000);
        }

    }
}