/**
 * Kelas Main adalah titik awal eksekusi program.
 * Program ini mendemonstrasikan penggunaan kelas Calculator dan User.
 */
public class Main {

    /**
     * Metode main untuk menjalankan program.
     * @param args argumen dari command line (tidak digunakan)
     */
    public static void main(String[] args) {
        User user = new User("Naufal", 20);
        Calculator calc = new Calculator();

        System.out.println("User: " + user.getName());
        System.out.println("Umur: " + user.getAge());
        System.out.println("Penjumlahan 10 + 5 = " + calc.add(10, 5));
        System.out.println("Pembagian 10 / 2 = " + calc.divide(10, 2));
    }
}
