
import java.util.Scanner;

public class perpustakaan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // LOGIN
        String username, password;

        System.out.println("=== LOGIN PERPUSTAKAAN ===");
        System.out.print("Username: ");
        username = input.nextLine();

        System.out.print("Password: ");
        password = input.nextLine();

        if (username.equals("admin") && password.equals("12345")) {
            System.out.println("\nLogin Berhasil!");
            System.out.println("Selamat Datang di Perpustakaan!");

            String[] judul = new String[50];
            String[] status = new String[50];

            int jumlah = 2;
            int pilih;

            judul[0] = "AI, Teknologi Informasi dan Media Sosial dalam Pendidikan";
            status[0] = "Tersedia";

            judul[1] = "PROSIDING SEMINAR NASIONAL HARVEST THEOLOGY";
            status[1] = "Tersedia";

            do {
                System.out.println("\n=== PERPUSTAKAAN ===");
                System.out.println("1. Daftar Buku");
                System.out.println("2. Tambah Buku");
                System.out.println("3. Pinjam Buku");
                System.out.println("4. Kembalikan Buku");
                System.out.println("5. Ubah Buku");
                System.out.println("6. Hapus Buku");
                System.out.println("7. Cari Buku");
                System.out.println("8. Keluar");
                System.out.print("Pilih menu: ");

                pilih = input.nextInt();
                input.nextLine();

                if (pilih == 1) {
                    System.out.println("\n=== DAFTAR BUKU ===");

                    for (int i = 0; i < jumlah; i++) {
                        System.out.println("\n" + (i + 1) + ". " + judul[i]);
                        System.out.println("Status: " + status[i]);
                    }
                }

                else if (pilih == 2) {
                    if (jumlah < 50) {
                        System.out.print("Masukkan judul buku: ");
                        judul[jumlah] = input.nextLine();

                        status[jumlah] = "Tersedia";
                        jumlah++;

                        System.out.println("Buku berhasil ditambahkan!");
                    } else {
                        System.out.println("Daftar buku penuh!");
                    }
                }

                else if (pilih >= 3 && pilih <= 7) {
                    System.out.print("Masukkan judul buku: ");
                    String cari = input.nextLine();

                    boolean ditemukan = false;

                    for (int i = 0; i < jumlah; i++) {
                        if (judul[i].trim().equalsIgnoreCase(cari.trim())) {
                            ditemukan = true;

                            if (pilih == 3) {
                                if (status[i].equals("Tersedia")) {
                                    status[i] = "Dipinjam";
                                    System.out.println("Buku berhasil dipinjam!");
                                    System.out.println("Judul buku: " + judul[i]);
                                } else {
                                    System.out.println("Buku sedang dipinjam!");
                                }
                            }

                            else if (pilih == 4) {
                                if (status[i].equals("Dipinjam")) {
                                    status[i] = "Tersedia";
                                    System.out.println("Buku berhasil dikembalikan!");
                                } else {
                                    System.out.println("Buku belum dipinjam!");
                                }
                            }

                            else if (pilih == 5) {
                                System.out.print("Masukkan judul baru: ");
                                judul[i] = input.nextLine();
                                System.out.println("Buku berhasil diubah!");
                            }

                            else if (pilih == 6) {
                                if (status[i].equals("Dipinjam")) {
                                    System.out.println("Buku sedang dipinjam!");
                                } else {
                                    for (int j = i; j < jumlah - 1; j++) {
                                        judul[j] = judul[j + 1];
                                        status[j] = status[j + 1];
                                    }

                                    jumlah--;
                                    System.out.println("Buku berhasil dihapus!");
                                }
                            }

                            else if (pilih == 7) {
                                System.out.println("Judul: " + judul[i]);
                                System.out.println("Status: " + status[i]);
                            }

                            break;
                        }
                    }

                    if (ditemukan == false) {
                        System.out.println("Buku tidak ditemukan!");
                    }
                }

                else if (pilih == 8) {
                    System.out.println("Terima kasih!");
                }

                else {
                    System.out.println("Pilihan tidak tersedia!");
                }

            } while (pilih != 8);

        } else {
            System.out.println("\nLogin Gagal!");
            System.out.println("Username atau Password salah!");
        }

        input.close();
    }
}
