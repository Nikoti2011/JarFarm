import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static int Money = 0;
    static int CPS = 1;
    static int CPS_COST = 10;

    static int FARMERS = 0;
    static int FARMERS_WORK = 10;
    static int FARMERS_MULT = 1;
    static int FARMERS_MULT_COST = 100;
    static int FARMERS_COST = 20;

    public static void main(String[] args){
        System.out.println("Hello World");
        loop();
    }

    public static  void  Shop(int page){
        if (page == 1){
            System.out.println("Money: " + Money);
            System.out.println("--Upgrade Shop--");
            System.out.println("CPS + 1 : " + CPS_COST + "$ - 1");
            System.out.println("Farmers + 1 : " + FARMERS_COST + "$ - 2");
            System.out.println("----------------");
            System.out.println("Back (B) | Page 1 | Next (N)");
            if (input.next().equals("1")) {
                if (Money >= CPS_COST){
                    CPS = CPS + 1;
                    Money = Money -CPS_COST;
                    CPS_COST += 5;
                    loop();
                }
                else{
                    System.out.println("Not enough money");
                    loop();
                }
            }
            else if (input.next().equals("2")) {
                if (Money >= FARMERS_COST){
                    FARMERS += 1;
                    Money = Money -FARMERS_COST;
                    FARMERS_COST += 5;
                    loop();
                }
                else{
                    System.out.println("Not enough money");
                    loop();
                }
            }
            else if (input.next().equals("B")) {
                Shop(1);
            } else if (input.next().equals("N")) {
                Shop(2);
            }
        }
        else if (page == 2){
            System.out.println("Money: " + Money);
            System.out.println("--Multiplier Shop--");
            System.out.println("Farmers Work MULT + 1 : " + FARMERS_MULT_COST + "$ - 1");
            System.out.println("----------------");
            System.out.println("Back (B) | Page 2 | Next (N)");
            if (input.next().equals("1")) {
                if (Money >= FARMERS_MULT_COST){
                    FARMERS_MULT += 1;
                    Money = Money -FARMERS_MULT_COST;
                    FARMERS_MULT_COST += 5;
                    loop();
                }
                else{
                    System.out.println("Not enough money");
                    loop();
                }
            }
            else if (input.next().equals("B")) {
                Shop(1);
            } else if (input.next().equals("N")) {
                Shop(3);
            }
        }
    }

    public static void loop(){
        if (FARMERS > 0){
            Money += (FARMERS_WORK*FARMERS_MULT)*FARMERS;
        }

        System.out.print("C - Click, S - Shop, E - Exit");

        if (input.next().equals("C")) {
            Money = Money + CPS;
            System.out.println("Money: " + Money);
            loop();
        }
        else if (input.next().equals("S")) {
            Shop(1);
        }
        else if (input.next().equals("E")) {
            System.out.println("BYE");
        }
    }
}