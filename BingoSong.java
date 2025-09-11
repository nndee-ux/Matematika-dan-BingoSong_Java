public class BingoSong{

    public BingoSong(){
        for (int ganti = 0; ganti <= 5; ganti++){
            cetak("");
            cetak("There was a farmer who had a dog,");
            cetak("And Bingo was his name-o.");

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
            Thread.sleep(500);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new BingoSong();
    }
}
