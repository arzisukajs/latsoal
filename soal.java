import java.util.Scanner;

public class soal {
    public static void main(String[] args) {
        Scanner arzi = new Scanner(System.in);

        String[] nama = new String[3];
        int[] nilai = new int[3];
        boolean sudahInput = false;
        boolean running = true;

        while (running) {
            System.out.println("Menu Program:");
            System.out.println("1. Input Nilai Mahasiswa");
            System.out.println("2. Tampilkan Semua Nilai Mahasiswa");
            System.out.println("3. Hitung Jumlah Mahasiswa Lulus dan Tidak Lulus");
            System.out.println("4. Keluar Program");
            System.out.print("Pilih menu (1-4): ");
            int pilihan = arzi.nextInt();
            
            arzi.nextLine(); 

            switch (pilihan) {
                case 1:
                    for (int i = 0; i <= 3; i++) {
                        System.out.print("Nama mahasiswa ke-" + (i + 1) + ": ");
                        nama[i] = arzi.nextLine();

                        System.out.print("Nilai akhir mahasiswa ke-" + (i + 1) + ": ");
                        nilai[i] = arzi.nextInt();
                        arzi.nextLine();
                    }
                    sudahInput = true;
                    break;

                case 2:
                    if (!sudahInput) {
                        System.out.println("Data belum tersedia");
                    } else {
                        for (int i = 0; i <= 3; i++) {
                            System.out.println( "Mahasiswa: " + nama[i] + ", Nilai Akhir: " + nilai[i]);
                        }
                    }
                    break;

                case 3:
                    if (!sudahInput) {
                        System.out.println("Data belum tersedia");
                    } else {
                        int lulus = 0; 
                        int tidakLulus = 0;

                        for (int i = 0; i <= 3; i++) {
                            if (nilai[i] >= 60) {
                                lulus++;
                            } else {
                                tidakLulus++;
                            }
                        }

                        System.out.println("Jumlah Mahasiswa Lulus: " + lulus);
                        System.out.println("Jumlah Mahasiswa Tidak Lulus: " + tidakLulus);
                    }
                    break;

                case 4:
                    running = false;
                    break;

                default:
                    System.out.println("Pilihan menu tidak valid");
            }

            if (running) {
                System.out.print("Apakah ingin mengulang program? (ya/tidak): ");
                if (!arzi.nextLine().equalsIgnoreCase("ya")) {
                    running = false;
                }
            }
        }

        arzi.close();
        System.out.println("Program selesai.");
    }
}