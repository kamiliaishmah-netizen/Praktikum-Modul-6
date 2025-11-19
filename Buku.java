public class Buku {
     public static void main(String[] args) {
        Teknologi bukuTeknologi1 = new Teknologi("Pemrograman Java", new String[]{"Lionel", "Diego"});
        Teknologi bukuTeknologi2 = new Teknologi("Dasar-Dasar AI", new String[]{"Stephen", "Caroline"});
        Teknologi bukuTeknologi3 = new Teknologi("Jaringan Komputer", new String[]{"Jordan", "Jessi"});
        Teknologi bukuTeknologi4 = new Teknologi("Keamanan Siber", new String[]{"Alvarez", "Gavi"});
        Teknologi bukuTeknologi5 = new Teknologi("Pengembangan Web", new String[]{"Greysia", "Shino"});
        System.out.println("\n=== Informasi Buku Teknologi ===");
        bukuTeknologi1.displayInfo();
        bukuTeknologi2.displayInfo();
        bukuTeknologi3.displayInfo();
        bukuTeknologi4.displayInfo();
        bukuTeknologi5.displayInfo();
        System.out.println("================================");


        System.out.println("\n=== Informasi Buku Filsafat ===");
        Filsafat bukuFilsafat1 = new Filsafat("Filsafat Barat", new String[]{"Ellen", "Lucas"});
        Filsafat bukuFilsafat2 = new Filsafat("Filsafat Timur", new String[]{"Alexis", "Mark"});
        Filsafat bukuFilsafat3 = new Filsafat("Etika dan Moral", new String[]{"Zayco", "Chelsea"});
        Filsafat bukuFilsafat4 = new Filsafat("Logika Dasar", new String[]{"Vira", "William"});
        Filsafat bukuFilsafat5 = new Filsafat("Filsafat Ilmu", new String[]{"Xavier", "Yosef"});
        bukuFilsafat1.displayInfo();
        bukuFilsafat2.displayInfo();
        bukuFilsafat3.displayInfo();
        bukuFilsafat4.displayInfo();
        bukuFilsafat5.displayInfo();
        System.out.println("================================");
        
        
        System.out.println("\n=== Informasi Buku Sejarah ===");
        Sejarah bukuSejarah1 = new Sejarah("Sejarah Dunia", new String[]{"Gregoria", "Liliyana"});
        Sejarah bukuSejarah2 = new Sejarah("Peradaban Kuno", new String[]{"Vernon", "Joshua"});
        Sejarah bukuSejarah3 = new Sejarah("Revolusi Industri", new String[]{"Karina", "Irene"});
        Sejarah bukuSejarah4 = new Sejarah("Perang Dunia II", new String[]{"Victor", "Axelsen"});
        Sejarah bukuSejarah5 = new Sejarah("Sejarah Indonesia", new String[]{"Erling", "Haaland"});
        bukuSejarah1.displayInfo();
        bukuSejarah2.displayInfo();
        bukuSejarah3.displayInfo();
        bukuSejarah4.displayInfo();
        bukuSejarah5.displayInfo();
        System.out.println("================================");


        System.out.println("\n=== Informasi Buku Agama ===");
        Agama bukuAgama1 = new Agama("Agama dan Spiritualitas", new String[]{"Ziyan", "Kina"});
        Agama bukuAgama2 = new Agama("Sejarah Agama Dunia", new String[]{"Lina", "Mira"});
        Agama bukuAgama3 = new Agama("Etika dalam Agama", new String[]{"Nina", "Oka"});
        Agama bukuAgama4 = new Agama("Agama dan Masyarakat", new String[]{"Putu", "Kiran"});
        Agama bukuAgama5 = new Agama("Agama Kontemporer", new String[]{"Rina", "Sari"});
        bukuAgama1.displayInfo();
        bukuAgama2.displayInfo();
        bukuAgama3.displayInfo();
        bukuAgama4.displayInfo();
        bukuAgama5.displayInfo();
        System.out.println("================================");


        System.out.println("\n=== Informasi Buku Psikologi ===");
        Psikologi bukuPsikologi1 = new Psikologi("Psikologi Dasar", new String[]{"Bryant", "Chesilia"});
        Psikologi bukuPsikologi2 = new Psikologi("Perkembangan Anak", new String[]{"Lovina", "aJames"});
        Psikologi bukuPsikologi3 = new Psikologi("Psikologi Sosial", new String[]{"Zinta", "Leryn"});
        Psikologi bukuPsikologi4 = new Psikologi("Kesehatan Mental", new String[]{"Lindan", "Bruno"});
        Psikologi bukuPsikologi5 = new Psikologi("Psikologi Klinis", new String[]{"Valente", "Munster"});
        bukuPsikologi1.displayInfo();
        bukuPsikologi2.displayInfo();
        bukuPsikologi3.displayInfo();
        bukuPsikologi4.displayInfo();
        bukuPsikologi5.displayInfo();
        System.out.println("================================");


        System.out.println("\n=== Informasi Buku Politik ===");
        Politik bukuPolitik1 = new Politik("Teori Politik", new String[]{"Fani", "Gilang"});
        Politik bukuPolitik2 = new Politik("Sistem Pemerintahan", new String[]{"Hana", "Irfan"});
        Politik bukuPolitik3 = new Politik("Hubungan Internasional", new String[]{"Jeni", "Kris"});
        Politik bukuPolitik4 = new Politik("Politik Indonesia", new String[]{"Luki", "Maya"});
        Politik bukuPolitik5 = new Politik("Kebijakan Publik", new String[]{"Nico", "Olin"});
        bukuPolitik1.displayInfo();
        bukuPolitik2.displayInfo();
        bukuPolitik3.displayInfo();
        bukuPolitik4.displayInfo();
        bukuPolitik5.displayInfo();
        System.out.println("================================");


        System.out.println("\n=== Informasi Buku Fiksi ===");
        Fiksi bukuFiksi1 = new Fiksi("Petualangan di Hutan", new String[]{"Zaki", "Luna"});
        Fiksi bukuFiksi2 = new Fiksi("Misteri Kota Tua", new String[]{"Jake", "Citra"});
        Fiksi bukuFiksi3 = new Fiksi("Cinta dan Persahabatan", new String[]{"Dina", "Evan"});
        Fiksi bukuFiksi4 = new Fiksi("Dunia Fantasi", new String[]{"Fira", "Gilang"});
        Fiksi bukuFiksi5 = new Fiksi("Perjalanan Waktu", new String[]{"Hana", "Garnacho"});
        bukuFiksi1.displayInfo();
        bukuFiksi2.displayInfo();
        bukuFiksi3.displayInfo();
        bukuFiksi4.displayInfo();
        bukuFiksi5.displayInfo();
        System.out.println("================================");
     }
}