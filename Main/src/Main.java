public class Main {

    public static void main(String[] args) {

        PersegiPanjang pp1 = new PersegiPanjang();
        pp1.setPanjang(1);
        pp1.setLebar(1);

        PersegiPanjang pp2 = new PersegiPanjang(30, 40);
        PersegiPanjang pp3 = new PersegiPanjang(25, 35);

        System.out.println("=== Persegi Panjang 1 ===");
        System.out.println("Luas: " + pp1.getLuas());
        System.out.println("Keliling: " + pp1.getKeliling());

        System.out.println("\n=== Persegi Panjang 2 ===");
        System.out.println("Luas: " + pp2.getLuas());
        System.out.println("Keliling: " + pp2.getKeliling());

        System.out.println("\n=== Persegi Panjang 3 ===");
        System.out.println("Luas: " + pp3.getLuas());
        System.out.println("Keliling: " + pp3.getKeliling());
    }
}

// class kedua (boleh dalam 1 file, asal bukan public)
class PersegiPanjang {

    int panjang;
    int lebar;

    public PersegiPanjang() {}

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