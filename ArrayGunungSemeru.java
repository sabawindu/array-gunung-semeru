public class ArrayGunungSemeru {
    public static void main(String[] args) {

        int[][] peta = {
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1 },
                { 1, 0, 1, 1, 1, 0, 0, 1, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 1 },
                { 1, 1, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1 },
                { 1, 1, 0, 1, 1, 0, 1, 0, 0, 0, 0, 1 },
                { 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 1 }
        };

        int[][] lokasiPos = {
                { 5, 11 }, { 4, 6 }, { 1, 7 }, { 2, 5 }, { 5, 0 }, { 3, 1 }, { 5, 3 }
        };

        int tenaga = 12;
        int baris = 5;
        int kolom = 11;
        char[] jalur = { 'L', 'L', 'L', 'L', 'L', 'U', 'U', 'U', 'L', 'r', 'L', 'D', 'D', 'L', 'D', 'r', 'U', 'U', 'L',
                'L', 'L', 'U', 'U', 'U' };
        String hasil = "";

        for (int i = 0; i < jalur.length; i++) {
            if (jalur[i] == 'L') {
                kolom = kolom - 1;
                tenaga = tenaga - 1;
            } else if (jalur[i] == 'R') {
                kolom = kolom + 1;
                tenaga = tenaga - 1;
            } else if (jalur[i] == 'U') {
                baris = baris - 1;
                tenaga = tenaga - 1;
            } else if (jalur[i] == 'D') {
                baris = baris + 1;
                tenaga = tenaga - 1;
            } else if (jalur[i] == 'r') {
                boolean adaDiPos = false;
                for (int j = 0; j < lokasiPos.length; j++) {
                    if (lokasiPos[j][0] == baris && lokasiPos[j][1] == kolom) {
                        adaDiPos = true;
                    }
                }
                if (adaDiPos == true) {
                    tenaga = tenaga + 10;
                } else {
                    hasil = "Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia";
                    break;
                }
            }

            if (baris < 0 || baris > 5 || kolom < 0 || kolom > 11) {
                hasil = "Jalur anda salah, anda masuk ke jurang";
                break;
            } else if (peta[baris][kolom] == 0) {
                hasil = "Jalur anda salah, anda masuk ke jurang";
                break;
            }

            if (tenaga <= 0) {
                hasil = "Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu";
                break;
            }
            if (baris == 0 && kolom == 0) {
                hasil = "Selamat! Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga;
                break;
            }
        }

        System.out.println(hasil);
    }
}