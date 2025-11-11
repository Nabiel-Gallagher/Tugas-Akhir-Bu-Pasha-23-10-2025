public class TeknisiKomputer extends Teknisi {
    public String BahasaPemrograman;
    public String Tugas;

    public TeknisiKomputer() {
        super();
        super.setJudulPekerjaan("Teknisi Komputer");
        super.setTempat("Kantor");
        super.setGaji(90);
        super.setDepartemen("Informatika");
        super.setAlatKerja("Laptop");
        BahasaPemrograman = "Java Script";
        Tugas = "Tampilan Web";

    }

    public void print() {
        super.print();
        System.out.println("Bahasa Yang Dikuasai : " + BahasaPemrograman);
        System.out.println("Tugas : " + Tugas);
    }
    
}
