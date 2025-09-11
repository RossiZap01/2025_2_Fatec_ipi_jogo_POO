import java.util.Random;

public class JogoV2{
    public static void main(String [] arg) throws Exception{

        var gerador = new Random();

        var p1 = new Personagem();
        var p2 = new Personagem();
        p1.nome = "Joao";
        p2.nome = "Branch";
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