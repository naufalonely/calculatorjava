/**
 * Kelas User merepresentasikan data pengguna.
 */
public class User {
    private String name;
    private int age;

    /**
     * Konstruktor untuk membuat objek User.
     * @param name nama pengguna
     * @param age umur pengguna
     */
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Mengambil nama user.
     * @return nama user
     */
    public String getName() {
        return name;
    }

    /**
     * Mengambil umur user.
     * @return umur user
     */
    public int getAge() {
        return age;
    }
}
