public class Personagem{
    
    String nome;
    private int energia;
    private int fome;
    private int sono;

    Personagem(String nome , int energia , int , fome , int sono){
        this(energia , fome , sono);
        this.nome = nome;
    }

    Personagem(String nome){
        this();
        this.nome = nome;
    }

    //exemplo de overload.
    Personagem(){
        energia = 10;
        fome = 0;
        sono = 0;
    }

    Personagem(int energia,int fome int sono){
        
        if(energia >= 0 && energia <= 10){
            this.energia = energia;
        }
        

        if(fome >= 0 && fome <= 10){
            this.fome = fome;
        }

        if(sono >= 0 && sono <= 10){
            this.sono = sono;
        }
    }

    void cacar(){
        //so pode caçar com 2 pontos ou mais e perde um ponto de sono e de fome quando caça
        if(energia >= 2){
            System.out.println(nome + " Cacando");
            energia -= 2;
        }
        else{
            System.out.println(nome + " Esta sem energia para cacar.");
        }
        sono = Math.min(fome + 1 , 10);
        fome = Math.min(fome + 1 , 10);
        
    }

    void comer(){
        //quando ele come ele reduz a fome em um sono e ganha um de energia
        if(fome > 0){
            System.out.println(nome + " Comendo");
            fome--;
            energia = Math.min(energia + 1 , 10);
        }
        else{
            System.out.println(nome + " Esta sem fome");
        }
    }

    void dormir(){
        //reduzir um ponto seu nivel de sono e ganha 1 ponto de energia
        if(sono > 0){
            System.out.println(nome + " Dormindo");
            sono--;
            energia = Math.min(energia + 1 , 10);
        }
        else{
            System.out.println(nome + " Esta sem sono");
        }
    }
    
    public String toString(){
        return String.format("e: %d , f: %d , s: %d",energia , fome , sono);

}

}
