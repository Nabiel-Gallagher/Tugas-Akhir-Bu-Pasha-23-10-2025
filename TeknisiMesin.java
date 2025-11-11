public class TeknisiMesin extends Teknisi{
    public String Keahlian;
    public String JenisMesin;

    public TeknisiMesin() {
        super();
        super.setJudulPekerjaan("Teknisi Mesin");
        super.setTempat("Bengkel");
        super.setGaji(50);
        super.setDepartemen("Mesin");
        super.setAlatKerja("CNC");
        Keahlian = "Bore up";
        JenisMesin = "V Twin";

    }

    public void print() { 
        super.print();
        System.out.println("Keahlian : " + Keahlian);
        System.out.println("Jenis Mesin Yang Dikerjakan : " + JenisMesin);
        
    }
}
