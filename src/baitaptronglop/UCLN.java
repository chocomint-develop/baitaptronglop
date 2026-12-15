package baitaptronglop;
import java.util.Scanner;
public class UCLN {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
        int a, b;
        System.out.println("nhap a: ");
        a = scan.nextInt();
        System.out.println("nhap b: ");
        b = scan.nextInt();


        int UCLN = 0;
        for (int i = 1; i <= a; i++ ) {
            if(a % i == 0) {
                if (b % i == 0) {
                    UCLN = i;
                }
            }
        }
        System.out.println("uoc chung lon nhat la: "+UCLN);
        scan.close();
	}

}
 