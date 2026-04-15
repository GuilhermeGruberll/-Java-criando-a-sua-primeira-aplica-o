import java.util.Scanner;

public class Controle {
    static void main(String[] args) {
        String Donodaconta= "Guilherme";
        double valorconta = 2000;
        int escolha=0;
        double trans=0;
        double pag=0;

         System.out.println("Escolha");
         System.out.println("1:Verificar Saldo de conta");
         System.out.println("2:Transferir Valor");
         System.out.println("3:Receber valor");
         System.out.println("4:Sair");
               Scanner leitura = new Scanner(System.in);
               escolha = leitura.nextInt();
        while (escolha!=4){
        switch (escolha) {
            case 1:
                System.out.println("valor em conta eh " + valorconta);

                break;
            case 2:
                System.out.println("Valor a ser Transferido:");
                Scanner tranferencia = new Scanner(System.in);
                trans = tranferencia.nextDouble();
                if (trans <= valorconta) {
                    double resultado = valorconta - trans;
                    System.out.println("Saldo restante:" + resultado);
                } else {
                    System.out.println("Saldo de conta Insuficiente");
                }
                break;
            case 3:
                System.out.println("Valor a ser recebido");
                Scanner pagamento = new Scanner(System.in);
                pag = pagamento.nextDouble();
                if (pag > 0) {
                    double resultado = valorconta + pag;
                    System.out.println("Saldo em conta" + resultado);
                } else {
                    System.out.println("Valor impossivel");
                }
                break;
            case 4:
                break;

        } break;
        }
    }
}
