public class Teknisi extends Pekerjaan {
    public String Departemen;
    public String AlatKerja;

    public Teknisi() {
        super();
        super.setJudulPekerjaan("Teknisi");
        super.setTempat("Bengkel");
        super.setGaji(50);  
        Departemen = "Mesin";
        AlatKerja = "Obeng";
    }

    public Teknisi (String JP, String T, int G) {
        JudulPekerjaan = JP;
        Tempat = T;
        Gaji = G;
    }

    public String getDepartemen() {
        return Departemen;
    }

            public void setDepartemen(String Departemen) {
            this.Departemen = Departemen;
            }

    public String getAlatKerja() {
        return AlatKerja;
    }

            public void setAlatKerja(String AlatKerja) {
            this.AlatKerja = AlatKerja;
            }

    public void print() { 
        super.print();
        System.out.println("Departemen : " + Departemen);
        System.out.println("Alat Untuk Bekerja : " + AlatKerja);
    }
}
    

