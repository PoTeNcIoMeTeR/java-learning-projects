import java.util.Scanner;
public class CinemaSystem {
static void showRoom(int[][] room){
    System.out.print("    ");
    for(int i=1;i<=room.length;i++){
        System.out.print("   "+(i));
    }
    System.out.println();
    System.out.println("   ______________________");
    for(int i=0;i<room.length;i++){
        System.out.print("   "+(i+1)+"| ");
    for(int j=0;j<room[i].length;j++){
        if(room[i][j]==0){
            System.out.print("[ ] ");
        }else{
            System.out.print(" X  ");
        }
    }
    System.out.println();
    }
}
static int buyTicket(int[][] room, int row,int seat){//0 - успіх,1 - вже зайняте,2 - неправильний номер місця
    if(row>=0 && row<room.length && seat>=0 && seat<room.length){
        if(room[row][seat]==1){
            return 1;
        }else if(room[row][seat]==0){
            room[row][seat]=1;
            return 0;
        }
    }
    return 2;
}
static int calculatePrice(int row){
    int price=0;
    if(row >=0 && row < 2){
       price = 200;
    }else if(row>=2 && row<5){
        price = 100;
        }
    return price;
}
static void printStats(int[][] room){
    double soldTickets=0;
    int revenue=0;
    double occupancy;
    double elementsCount=0;
    for(int i=0;i< room.length;i++){
    for(int j=0;j<room[i].length;j++){
        if(room[i][j]==1){
            soldTickets++;
            revenue+=calculatePrice((i));
        }
    }
        elementsCount+=room[i].length;
}
    occupancy=(soldTickets/elementsCount);
    System.out.println("Статистика:");
    System.out.println("Продано квитків: "+soldTickets+" на суму "+revenue+" грн");
    System.out.println("Відсоток заповненості залу: "+occupancy*100+" %");
}

    static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int userInput;
    int row;
    int seat;
    int[][] room= new int[5][5];
    while (true) {
        System.out.println("1. Показати зал");
        System.out.println("2. Купити квиток");
        System.out.println("3. Статистика");
        System.out.println("4. Вихід");
        System.out.println("_______________________________");
        System.out.print("Оберіть дію: ");

        userInput = sc.nextInt();
        sc.nextLine();
        switch(userInput){
            case 1:
                showRoom(room);
                break;
            case 2:
                do{
                   System.out.print("Виберіть ряд: ");
                   row = sc.nextInt()-1;
                   System.out.print("Виберіть місце: ");
                   seat = sc.nextInt()-1;
                   int status=buyTicket(room,row,seat);
                   if (status == 1) {
                       System.out.println("Це місце вже придбав хтось інший");
                   }else if(status == 2){
                       System.out.println("Такого місця не існує");
                   }else if(status == 0){
                       int tcktprice=calculatePrice(row);
                       System.out.println("   Успішно!");
                       System.out.println("Ваше місце: " + (seat+1)+", ряд: "+(row+1));
                       System.out.println("До сплати: "+ tcktprice+" грн");
                       break;
                   }

               }while(buyTicket(room, row, seat)!=0);
                break;
            case 3:
                printStats(room);
                break;
            case 4:
                System.out.println("Завершення роботи програми...");
                return;
            default:
                System.out.println("Некоректний ввід, спробуйте ще раз");
        }

    }
    }
}