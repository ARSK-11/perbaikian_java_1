# Dokumentasi Tugas 1 Java

Program ini mendemonstrasikan penggunaan berbagai tipe data dan struktur data dasar dalam Java, termasuk variabel primitif, String, Array (1D & 2D), serta Linked List.

## Penjelasan Kode

### 1. Variabel Float
Menggunakan tipe data `float` untuk menyimpan angka desimal. Nilai yang dideklarasikan adalah `10.5f`.

### 2. Variabel String
Menggunakan kelas `String` untuk menyimpan teks. Nilai yang disimpan adalah `"Pemrograman Struktur Data Java"`.

### 3. Array Integer (1 Dimensi)
Mendeklarasikan array integer bernama `DelapanAngka` yang berisi 8 elemen angka. Program menampilkan elemen-elemen ini menggunakan perulangan *for-each*.

### 4. Array Dua Dimensi (String)
Membuat matriks 3x3 menggunakan array dua dimensi bertipe `String`. Program menggunakan perulangan bersarang (*nested loop*) untuk mencetak data dalam bentuk baris dan kolom.

### 5. Linked List
Menggunakan koleksi `LinkedList` dari pustaka `java.util` untuk menyimpan urutan angka secara dinamis. Lima angka ditambahkan ke dalam list dan ditampilkan secara keseluruhan.

---

## Cara Menjalankan Program

Pastikan Anda sudah menginstal Java Development Kit (JDK) di sistem Anda.

### 1. Menggunakan Fitur "Single-File Source-Code" (Java 11+)
Jika Anda menggunakan Java versi 11 ke atas, Anda bisa langsung menjalankan file tanpa perlu melakukan kompilasi manual terlebih dahulu:

```bash
java Tugas1.java
```

### 2. Cara Tradisional (Kompilasi & Jalankan)
Jika ingin melakukan kompilasi secara terpisah:

1. Kompilasi file:
   ```bash
   javac Tugas1.java
   ```
2. Jalankan program yang sudah dikompilasi:
   ```bash
   java Tugas1
   ```

---

## Output Program
Setelah dijalankan, program akan menampilkan output sebagai berikut:

```text
=== HASIL TUGAS JAVA ===

1. Variabel Float
10.5

2. Variabel String
Pemrograman Struktur Data Java

3. Array Integer
10 12 18 23 33 58 67 82 

4. Array Dua Dimensi
2 4 6 
8 10 12 
14 16 18 

5. Linked List
[15, 28, 33, 47, 59]
```
