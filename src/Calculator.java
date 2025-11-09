/**
 * Kelas Calculator berisi operasi aritmatika dasar.
 */
public class Calculator {

    /**
     * Melakukan operasi penjumlahan dua angka.
     * @param a angka pertama
     * @param b angka kedua
     * @return hasil penjumlahan a + b
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Melakukan operasi pembagian.
     * @param a angka pembilang
     * @param b angka penyebut
     * @return hasil pembagian a / b
     * @throws ArithmeticException jika b = 0
     */
    public int divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Pembagian dengan 0 tidak diperbolehkan.");
        }
        return a / b;
    }
}
