package pbo;
class Verifikasi {

    // Method Overloading 1: Pakai Username
    public void login(String username, String password) {
        System.out.println("Login berhasil menggunakan Username: " + username);
    }

    // Method Overloading 2: Pakai Email & Tipe Akun
    public void login(String email, String password, String tipeAkun) {
        System.out.println("Login " + tipeAkun + " berhasil menggunakan Email: " + email);
    }
    
    // Method Overloading 3: Pakai Nomor HP (Long) & OTP
    public void login(long nomorHP, int kodeOTP) {
        System.out.println("Login berhasil menggunakan Nomor HP: +" + nomorHP + " dengan OTP: " + kodeOTP);
    }
}

public class MainLogin {
    public static void main(String[] args) {
        Verifikasi auth = new Verifikasi();

        // Memanggil berbagai versi method login
        auth.login("user", "pass123");
        auth.login("admin@toko.com", "admin123", "Administrator");
        auth.login(628123456789L, 5521); // L di belakang angka itu penting untuk tipe data long
    }
}