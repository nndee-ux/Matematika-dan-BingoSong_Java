public class MatematikaBeraksi{
    public static void main(String[] args){
        InterfaceMatematika m = new Matematika();

        int tambah = m.pertambahan(20, 10);
        int kurang = m.pengurangan(10, 5);
        int kali = m.perkalian(10, 3);
        int bagi = m.pembagian(21, 2);

        System.out.println("Pertambahan : 20 + 10 = " + tambah);
        System.out.println("Pengurangan : 10 - 5 = " + kurang);
        System.out.println("Perkalian   : 10 * 3 = " + kali);
        System.out.println("Pembagian   : 21 / 2 = " + bagi);
    }
}