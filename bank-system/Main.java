import java.util.Arrays;
import java.util.Scanner;
    public class Main{
        static int findClient(String[] names,String nameToFind){
            for(int i=0;i<names.length;i++){
                if(names[i].equals(nameToFind)){
                    return i;
                }
            }return -1;
        }
        static int transfer(double[] balances,int fromIdx,int toIdx, double amount ){//0 - success,1- lack of funds,2 - incorrect amount
            if(amount <=0 ){
                return 2;
            }else if(balances[fromIdx]<amount){
                return 1;
            }
            balances[fromIdx]-=amount;
            balances[toIdx]+=amount;
            return 0;
        }
        static void main(String[] args) {
            int senderIdx,receiverIdx;
            String[] clients = {"Олег", "Анна", "Іван", "Марія"};
            double[] balances = {1000.0, 700.0, -3000.0, 300.0};
            Scanner sc = new Scanner(System.in);
            while(true) {

                System.out.print("Введіть ім'я відправника(або \"exit\" для виходу): ");
                String sender = sc.nextLine();
                if(sender.equals("exit")){
                    System.out.println("Завершення програми...");
                    break;
                }senderIdx=findClient(clients,sender);
                if (senderIdx == -1) {
                    System.out.println("Помилка: Користувача не знайдено");
                    continue;
                }
                System.out.print("Введіть ім'я отримувача: ");
                String receiver = sc.nextLine();
                receiverIdx=findClient(clients,receiver);
                if (receiverIdx == -1) {
                    System.out.println("Помилка: Користувача не знайдено");
                    continue;
                }
                if(sender.equals(receiver)){
                    System.out.println("Помилка: Надсилати кошти самому собі заборонено!");
                    continue;
                }
                System.out.print("Введіть суму: ");
                double amount = sc.nextDouble();
                sc.nextLine();

                int status=(transfer(balances, senderIdx, receiverIdx, amount));
                switch (status) {
                    case 0:
                        System.out.println("Транзакція успішна!");
                        for(int i=0;i<clients.length;i++){
                            System.out.printf("%-7s %.1f%n",clients[i],balances[i]);
                        }
                        break;
                    case 1:
                        System.out.println("Помилка: Недостатньо коштів");
                        break;
                    case 2:
                        System.out.println("Помилка: Некоректна сума переказу");
                }
            }
        }
    }

