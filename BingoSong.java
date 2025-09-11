public class BingoSong{

    public BingoSong() throws InterruptedException {
        for (int ganti = 0; ganti <= 5; ganti++){
            cetak("");
            Thread.sleep(800);
            cetak("There was a farmer who had a dog,");
            Thread.sleep(1500);
            cetak("And Bingo was his name-o.");
            Thread.sleep(1200);

            for (int i = 0; i < 3; i++){
                String baris = "";
                for (int j = 0; j < 5; j++){
                    if (j > 0) baris += "-";
                    if (j < ganti){
                        baris += "(clap)";
                    }else{
                        baris += huruf(j);
                    }
                }
                cetak(baris);
                Thread.sleep(800);
            }
            cetak("And Bingo was his name-o.");
        }
    }

    private String huruf(int index){
        String[] huruf = {"B", "I", "N", "G", "O"};
        return huruf[index];
    }

    private void cetak(String teks){
        System.out.println(teks);
        try{
            Thread.sleep(1000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        new BingoSong();
    }
}
