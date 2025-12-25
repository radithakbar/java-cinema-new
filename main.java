import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        ArrayList<Film> filmList = new ArrayList<>();  //array index/panjangnya ga ditentuin

        int loginUser;


        do {
            System.out.println("╔══════════════════════════════════════════════════════════════╗");
            System.out.println("║                          MENU LOGIN                          ║");
            System.out.println("╠══════════════════════════════════════════════════════════════╣");
            System.out.println("║                                                              ║");
            System.out.println("║                    1.  Akun Admin                            ║");
            System.out.println("║                    2.  Akun Guest                            ║");
            System.out.println("║                    3.  Keluar                                ║");
            System.out.println("║                                                              ║");
            System.out.println("╚══════════════════════════════════════════════════════════════╝");
            System.out.print("                    Masuk Sebagai (1-3): ");loginUser = in.nextInt();
            System.out.println("╚══════════════════════════════════════════════════════════════╝");
            in.nextLine();
            
            if(loginUser == 1){
                boolean login = false;
                int percobaan = 0;
                final String PIN_BENAR = "admin123";

                while(percobaan < 3){
                    System.out.print("║ Masukkan Password Admin: ");
                    String pin = in.nextLine();
                    
                    if(pin.equals(PIN_BENAR)){
                        login = true;
                        System.out.println("");
                        System.out.println("║    Selamat Datang Admin!");
                        
                        TampilMenu.tampilInfoAdmin(filmList,in);         //function menu
                        break;
                    } else {
                        percobaan++;
                        System.out.println("║ Password salah, kesempatan tersisa " + (3 - percobaan));
                    }

                }
                if(!login){
                    System.out.println("║═══════════════════════════════════════════════════════════");
                    System.out.println("║ Password salah, Maaf coba ulang lain kali");
                }
            } else if (loginUser == 2) {
                TampilMenu.tampilInfoUser(filmList, in);       //function menu
            } else if (loginUser != 3) {
                System.out.println("║ Harap isi dengan pilihan yang tertera!!!");
                System.out.println("╚═══════════════════════════════════════════════════════════════");
            }
        } while(loginUser != 3);

        in.close();

        System.out.println("Program Selesai...");
    }
}
