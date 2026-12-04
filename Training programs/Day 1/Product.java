import java.util.Scanner;
public class Product {
    public static void main(String [] args) {
        Scanner sc = new Scanner (System.in);
        int product;
        System.out.println("Enter the number of Products:");
        product = sc.nextInt();
        System.out.println("Product Prices:");
        int products[] = new int[product];
        for(int i=0;i<product;i++){
            products[i] = sc.nextInt();
        }
        for(int i=0;i<product;i++){
            products[i] = (int)(products[i] * 1.10);
            System.out.println("Updated Price: "+products[i]);
        }
        sc.close();
    }
}