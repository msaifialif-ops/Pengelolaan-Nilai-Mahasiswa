import java.util.Scanner;
public class PengelolaanNilaiMahasiswa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		java.util.Scanner input = new Scanner(System.in);
		int pilihan;
		char ulang;
		
		do {
			System.out.println("=== MENU PENGELOLAAN NILAI MAHASISWA ===");
			System.out.println("1. Input dan Hitung Nilai");
			System.out.println("2. Keluar");
			System.out.print("Pilih menu: ");
			pilihan = input.nextInt();
			input.nextLine();
			switch (pilihan) {
			case 1:
				System.out.print("NIM   : ");
				String nim = input.nextLine();
				
				System.out.print("Nama  : ");
				String nama = input.nextLine();
				
				System.out.print("Jurusan : ");
				String jurusan = input.nextLine();
				double totalNilai = 0;
				
				for (int i = 1; i <= 3; i++) {
					System.out.print("Masukkan nilai ke-" + i + ": ");
					double nilai = input.nextDouble();
					
					
					if (nilai >= 0 && nilai <=100) {
						totalNilai += nilai;
					}else {
						System.out.println("Nilai tidak valid, dianggap 0");
					}
				}
				input.nextLine();
				
				
				double nilaiAkhir = totalNilai / 3;
				String grade;
				
				
				if (nilaiAkhir >= 85) {
					grade = "A";
				}else if (nilaiAkhir >= 75) {
					grade = "B";
				}else if (nilaiAkhir >= 65) {
					grade = "C";
				}else if (nilaiAkhir >= 50) {
					grade = "D";
				}else {
					grade = "E";
				}
				
				
				System.out.println("\n=== HASIL PENILAIAN ===");
				System.out.println("NIM         : " + nim);
				System.out.println("Nama        : " + nama);
				System.out.println("Jurusan     : " + jurusan);
				System.out.println("Nilai Akhir  : " + nilaiAkhir);
				System.out.println("Grade       : " + grade);
				break;
				
			case 2:
				System.out.println("Program selesai.");
				break;
				
			default:
				System.out.println("Pilihan tidak valid.");
			}
			
			
			System.out.print("\nUlangi program? (y/n):");
			ulang = input.next().charAt(0);
			input.nextLine();
			
		}while (ulang == 'y' || ulang == 'Y');
		
        input.close();
	}

}
