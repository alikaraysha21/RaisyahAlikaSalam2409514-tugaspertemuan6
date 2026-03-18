package persegipanjang;

public class PersegiPanjang {

    int panjang;
    int lebar;

    public PersegiPanjang() {
    }

    public PersegiPanjang(int panjangBaru, int lebarBaru) {
        panjang = panjangBaru;
        lebar = lebarBaru;
    }

    public void setPanjang(int panjangBaru) {
        panjang = panjangBaru;
    }

    public void setLebar(int lebarBaru) {
        lebar = lebarBaru;
    }

    public int getLuas() {
        return panjang * lebar;
    }

    public int getKeliling() {
        return 2 * (panjang + lebar);
    }
}