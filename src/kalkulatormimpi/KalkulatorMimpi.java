package kalkulatormimpi;
import java.util.Scanner;
public class KalkulatorMimpi {
    public static void main(String[] args) {
        Scanner fira = new Scanner (System.in);
        System.out.println("SELAMAT DATANG DI KALKULATOR HARAPAN");  
              
//nilai barang yang ingin dibeli
        System.out.print("APA YANG INGIN ANDA BELI\t\t: ");
        String barang = fira.nextLine();
        System.out.print("Berapa nilainya " + barang + " Anda ?\t\t: ");
        double harga = fira.nextDouble();
        
//nilai gaji atau penghasilan
        System.out.print("Berapa penghasilan Harian Anda ?\t\t: ");
        double gaji = fira.nextDouble();
        double hari = harga/gaji;
        
//array waktu
        double waktu[]= {7,1,(1/24),(1/1440),(1/86400)};
        String satuan[]= {"Minggu","Hari","Jam","Menit","Detik"} ; 
        int f = 0;
        while (hari/waktu[f]>=1){
            System.out.println("Anda harus bekerja selama " + (hari/waktu[f]) + " " + satuan [f] +" agar bisa membeli " + barang);
            if (f<waktu.length){
                f++;
            }
        }
    }
}
