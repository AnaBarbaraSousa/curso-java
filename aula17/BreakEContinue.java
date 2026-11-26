import java.util.Scanner;


public class BreakEContinue {

    public static void main(String[] args) {
        
        /*Scanner scanner = new Scanner(System.in);

        System.out.println("Entre com um número");
        int num = scanner.nextInt();

        System.out.println("Entre com um limite");
        int max = scanner.nextInt();

        for (int i = num; i <= max; i++){
            System.out.println(i);

            if (i % 7 == 0){
                System.out.println("O valor de i é: "+ i);
                break;

            }
        }*/

            /*for (int i = 0; i < 4; i++){
                rotulo1: {
                    rotulo2: {
                        rotulo3: {
                            if (i == 1) {
                                break rotulo1;
                            }
                            if (i == 2) {
                                break rotulo2;
                            }
                            if (i == 3) {
                                break rotulo3;
                            }
                            System.out.println("rotulo3");
                }
                System.out.println("rotulo2");
    }
    System.out.println("rotulo1");
}

System.out.println(i);
          }/* */


          Scanner scanner = new Scanner(System.in);

        System.out.println("Entre com um número");
        int num = scanner.nextInt();

        System.out.println("Entre com um limite");
        int max = scanner.nextInt();

        for (int i = num; i <= max; i++){
            if (i % 7 == 0){
                continue;

                //se o número for divisível por 7, ele não vai imprimir o valor de i, e vai continuar para a próxima iteração do loop

            }
            System.out.println("O valor de i é: " + i);  


    }

    }

}
