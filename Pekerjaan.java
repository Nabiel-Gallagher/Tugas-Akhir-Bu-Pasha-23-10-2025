//object Class
public class Pekerjaan {
    //Atribut/Property/Variabel
    public String JudulPekerjaan;
    public String Tempat;
    public int Gaji;

    //Constructor
    public Pekerjaan () {
        JudulPekerjaan = "Pekerjaan";
        Tempat = "Sekolah";
        Gaji = 90;
    }

    //Constructor Parameter
    public Pekerjaan (String JP, String T, int G) {
        JudulPekerjaan = JP;
        Tempat = T;
        Gaji = G;

    }

    //Setter & Getter
    public String getJudulPekerjaan() {
        return JudulPekerjaan;
    }
            public void setJudulPekerjaan(String JudulPekerjaan) {
            this.JudulPekerjaan = JudulPekerjaan;
            }

    public String getTempat() {
        return Tempat;
    }
            public void setTempat(String Tempat) {
            this.Tempat = Tempat;
            }

    public int getGaji() {
        return Gaji;
    }
            public void setGaji(int Gaji) {
            this.Gaji = Gaji;
            }

    //Method Print
    public void print() {
        System.out.println("Nama Pekerjaan : " + JudulPekerjaan);
        System.out.println("Tempat Kerja : " + Tempat);
        System.out.println("Gaji : " + Gaji);
    }
}
