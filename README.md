# Kalkulator Sederhana (Java Swing GUI)



Aplikasi kalkulator desktop sederhana berbasis Java Swing yang mendukung operasi aritmatika dasar dengan antarmuka tombol grid 4x4.



## Fitur

- Operasi matematika dasar: Penjumlahan (`+`), Pengurangan (`-`), Perkalian (`*`), dan Pembagian (`/`).

- Penanganan pembagian dengan nol (menampilkan status `Error`).

- Tombol reset (`C`) untuk mengembalikan tampilan layar ke `0`.

- Format angka otomatis (menghilangkan `.0` apabila hasil perhitungan merupakan bilangan bulat).



## Konsep yang Diterapkan

- **Java Swing (`JFrame`, `JPanel`, `JTextField`, `JButton`)**: Membangun komponen antarmuka pengguna grafis.

- **Layout Manager (`BorderLayout` & `GridLayout`)**: Mengatur tata letak layar angka di bagian atas dan 16 tombol kalkulator secara rapi di bagian tengah.

- **Event Handling (`ActionListener`)**: Menangani interaksi klik seluruh tombol dalam satu method terpusat menggunakan `e.getActionCommand()`.



## Prasyarat

- Java Development Kit (JDK) versi 8 atau yang lebih baru.



## Cara Menjalankan

1. Pastikan file bernama `KalkulatorSederhana.java`.

2. Buka terminal atau command prompt di direktori tempat file disimpan.

3. Kompilasi dan jalankan program:

   ```bash

   javac KalkulatorSederhana.java

   java KalkulatorSederhana

   ```
