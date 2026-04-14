package pbo;

// Class Induk
class Authentikasi {
    public void login() {
        System.out.println("Login umum: Memasukkan kredensial...");
    }
}

// Class Anak yang melakukan Overriding
class LoginAdmin extends Authentikasi {
    @Override
    public void login() {
        System.out.println("Login khusu Admin: Memasukkan kredensial dan cek akses keamanan tinggi.");
    }
}

public class MainOverriding {
    public static void main(String[] args) {
        // Menggunakan Polimorfisme (Opsional, tapi sangat disarankan dalam PBO)
        Authentikasi userBiasa = new Authentikasi();
        Authentikasi userAdmin = new LoginAdmin(); 

        userBiasa.login(); // Output: Login umum...
        userAdmin.login(); // Output: Login khusus Admin...
    }
}