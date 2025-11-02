import java.util.Scanner;
public class smart_billing_system {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //STORE ITEMS AND PRICES

        String[] items = {"Pen" , "Pencil" , "Notebook" , "Eraser", "Sharpener"};
        Double[] prices = {10.0, 10.0 ,30.0 ,5.0 ,5.0 };
        int[] quantity = new int[items.length];

        System.out.println("------SMART BILLING SYSTEM------");
        System.out.println("Available items: ");
        for(int i =0 ;i<items.length ;i++){
            System.out.println((i+1) + " . " + items[i] + " - ₹" + prices[i]);
        }


        // TAKE USER INPUT

        System.out.println("\nEnter the quantity of each items:");
        for(int i=0 ; i< items.length ; i++){
            System.out.println(items[i] + ": ");
            quantity[i] = sc.nextInt();
        }

        //CALCULATE TOTAL BILL


        double total =0;
        System.out.println("\n------BILL RECEIPT------");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Item", "Price", "Qty", "Total");

        for(int i =0 ; i< items.length ; i++) {
            if (quantity[i] > 0) {
                double itemTotal = prices[i] * quantity[i];
                total = total + itemTotal;
                System.out.printf("%-15s %-10.2f %-10d %-10.2f\n", items[i], prices[i], quantity[i], itemTotal);
            }
        }

            //ADD DISCOUNT


            double discount=0;
            if(total>200){
                discount = total * 0.1 ;  //10% discount
                System.out.println("\n You Got a 10% Discount on Your Purchase");
            }


            //DISPLAY FINAL AMOUNT


            double finalamount= total - discount ;
            System.out.println("----------------------------");
            System.out.println("Total Amount : " +total);
            System.out.println("Discount : " +discount);
            System.out.println("Total Payable : " +finalamount);
            System.out.println("======THANK YOU! VISIT AGAIN======");

    }
}