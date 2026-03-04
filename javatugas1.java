import java.util.Scanner;
import java.net.InetAddress;

public class javatugas1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        for (;;) {
            try {
                System.out.print("Masukkan alamat URL : ");
                String data = s.nextLine();

                InetAddress ia = InetAddress.getByName(data);
                String ip = ia.getHostAddress();

                System.out.println("Alamat IP nya adalah " + ip);

                // Memecah IP menjadi 4 blok
                String[] blok = ip.split("\\.");
                int a = Integer.parseInt(blok[0]);
                int b = Integer.parseInt(blok[1]);
                int c = Integer.parseInt(blok[2]);
                int d = Integer.parseInt(blok[3]);

                System.out.println("Blok 1 adalah " + a);
                System.out.println("Blok 2 adalah " + b);
                System.out.println("Blok 3 adalah " + c);
                System.out.println("Blok 4 adalah " + d);

                if (a >= 0 && a <= 127) {
                    System.out.println("Kelas A");
                } else if (a >= 128 && a <= 191) {
                    System.out.println("Kelas B");
                } else if (a >= 192 && a <= 223) {
                    System.out.println("Kelas C");
                } else if (a >= 224 && a <= 247) {
                    System.out.println("Kelas D");
                } else if (a >= 248 && a <= 255) {
                    System.out.println("Kelas E");
                } else {
                    System.out.println("Maaf, alamat salah!");
                }

                String biner1 = Integer.toBinaryString(a);
                String nol1 = "";
                for (int i = 1; i <= (8 - biner1.length()); i++) {
                    nol1 += "0";
                }
                String hasilBiner1 = nol1 + biner1;
                String biner2 = Integer.toBinaryString(b);
                String nol2 = "";
                for (int i = 1; i <= (8 - biner2.length()); i++) {
                    nol2 += "0";
                }
                String hasilBiner2 = nol2 + biner2;

                String biner3 = Integer.toBinaryString(c);
                String nol3 = "";
                for (int i = 1; i <= (8 - biner3.length()); i++) {
                    nol3 += "0";
                }
                String hasilBiner3 = nol3 + biner3;

                String biner4 = Integer.toBinaryString(d);
                String nol4 = "";
                for (int i = 1; i <= (8 - biner4.length()); i++) {
                    nol4 += "0";
                }
                String hasilBiner4 = nol4 + biner4;

                System.out.println("Biner dari Blok 1: " + hasilBiner1);
                System.out.println("Biner dari Blok 2: " + hasilBiner2);
                System.out.println("Biner dari Blok 3: " + hasilBiner3);
                System.out.println("Biner dari Blok 4: " + hasilBiner4);

                System.out.println("Hasil Gabungan Biner: ");
                System.out.println(hasilBiner1 + "." + hasilBiner2 + "." + hasilBiner3 + "." + hasilBiner4);

            } catch (Exception e) {
                System.out.println("Maaf, URL tidak dapat dihubungi!!");
            }
        }
    }
}