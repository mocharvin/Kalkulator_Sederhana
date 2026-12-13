# Kalkulator Sederhana (Java Swing GUI)



Aplikasi kalkulator desktop sederhana berbasis Java Swing yang mendukung operasi aritmatika dasar dengan tata letak grid 4x4.



## 5 Komponen Utama GUI (Class / Interface)

1. **`JFrame` (Class)** — Jendela utama aplikasi yang menampung seluruh elemen antarmuka kalkulator.
<div align="center">
   <img width="350" height="122" alt="image" src="https://github.com/user-attachments/assets/24f286ae-2ae1-41ac-b1fe-728945c70c30" />
</div>

2. **`JTextField` (Class)** — Layar tampilan di bagian atas untuk menampilkan angka yang dimasukkan serta hasil perhitungan.
<div align="center">
   <img width="333" height="58" alt="image" src="https://github.com/user-attachments/assets/06da1403-b32b-497a-8e8c-4a77fa8a710b" />
</div>

3. **`JPanel` (Class)** — Wadah kontainer bagian tengah yang menampung dan mengelompokkan seluruh tombol angka dan operator.
<div align="center">
   <img width="477" height="62" alt="image" src="https://github.com/user-attachments/assets/617bae14-067a-419a-9516-7ea004404fc3" />
</div>

4. **`JButton` (Class)** — Komponen tombol interaktif untuk angka (`0`–`9`), operator (`+`, `-`, `*`, `/`), reset (`C`), dan sama dengan (`=`).
<div align="center">
   <img width="338" height="43" alt="image" src="https://github.com/user-attachments/assets/da24e1e7-7db2-4b69-87df-e2c8f38a8988" />
</div>

5. **`ActionListener` (Interface)** — Antarmuka penanganan event untuk menangkap dan merespons setiap klik tombol dari pengguna melalui method `actionPerformed()`.
<div align="center">
   <img width="223" height="41" alt="image" src="https://github.com/user-attachments/assets/fc6d05d6-c299-4a0d-befe-d728adad6e33" />
</div>
