import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();

        buscarDados(numero);

        scanner.close();
    }

    public static void buscarDados(int numero){

        if (numero == 1021){

            String nome = "Vinicius";
            String tipoConta = "Corrente";
            double saldo = 1209.00;

            System.out.println("Olá " + nome +
                    ", obrigado por criar uma conta em nosso banco, sua agência é "
                    + tipoConta + ", conta " + numero +
                    " e seu saldo R$" + saldo +
                    " já está disponível para saque.");

        } else {
            System.out.println("Usuário não encontrado.");
        }
    }
}