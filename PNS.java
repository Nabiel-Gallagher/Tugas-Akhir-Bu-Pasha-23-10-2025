public class PNS extends Pekerjaan {
    public String Jabatan;
    public String BidangBekerja;

    public PNS() {
        super();
        super.setJudulPekerjaan("Guru");
        super.setTempat("Sekolah");
        super.setGaji(50);
        Jabatan = "Kepala";
        BidangBekerja = "Pendidikan";
    }   

    public void print() { 
        super.print();
        System.out.println("Jabatan : " + Jabatan);
        System.out.println("Bidang Bekerja : " + BidangBekerja);
    }
}
    

