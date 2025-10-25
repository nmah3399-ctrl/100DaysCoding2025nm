import java.util.Scanner;

public class Day48 {
    public static void main(String[] args) {
        
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka pertama\t:");
        double angka = n.nextDouble();
        
        System.out.print("masukkan operator\t:");
        char operator = n.next().charAt(0);
        
        System.out.print("masukkan angka kedua\t:");
        double bilangan = n.nextDouble();
        double hasil = 0;
        
        switch (operator){
            case '+':
                hasil = angka + bilangan;
                break;
            case '-':
                hasil = angka - bilangan;
                break;
            case '*':
                hasil = angka * bilangan;
                break;
            case '/':
            if (bilangan != 0){
                hasil = angka / bilangan;
            } else {    
                System.out.println(" tidak bisa dibagi nol");
                return;
            }
               break;
            default:
             System.out.println("operator tidak valid");
             break;
           
        } 
                System.out.println("hasinya: "+ hasil);        
    }
}
