
import java.util.Scanner;

public class VerificarNota {
    public static void main(String[] args) {
        
        // double x1 = 8;
        // double x2 = 7;
        // double x3 = 9.5;
        // double media = x1+x2+x3/3;

        // if(media>= 7){
        //     System.out.println("Passado!!!" + media);
        // }

        // else{
        //     System.out.println("Reprovou...");
        // }

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a nota do aluno");
        int nota = scanner.nextInt();


        if(nota >= 7){
            System.out.println("Passado!!!");
        }

        else if(nota == 5){
            System.out.println("Sinto muito, você tirou 5, mais sorte na próxima");  

        }

        else{
            System.out.println("Reprovou...");
        }

    }
}
