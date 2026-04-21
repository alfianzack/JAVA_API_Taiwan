# Java API - Simple Auth Backend

Backend API sederhana menggunakan Java 17 dan Spring Boot dengan penyimpanan in-memory.

## Fitur

- Register user dengan `email` dan `password`
- Login user dengan validasi kredensial
- Data disimpan di memory (tidak pakai database)
- Error handling untuk kasus umum (duplicate email, email tidak ada, password salah, dan input tidak valid)

## Tech Stack

- Java 17
- Spring Boot 3
- Maven
- JUnit + MockMvc (integration test)

## Requirement

- JDK 17
- Maven 3.9+

Cek versi:

```bash
java -version
javac -version
mvn -version
```

## Menjalankan Aplikasi

Di root project, jalankan:

```bash
mvn spring-boot:run
```

Default port: `8080`

Jika port 8080 sedang dipakai, bisa jalankan di port lain:

```bash
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

## Menjalankan Test

```bash
mvn test
```

Test mencakup skenario:

- register sukses
- register duplicate email
- register password lemah
- register missing field
- login sukses
- login email tidak ditemukan
- login password salah
- login missing field

## API Endpoints

Semua endpoint menerima:

- Method: `POST`
- Content-Type: `application/x-www-form-urlencoded`

### 1) Register

- URL: `/register`
- Body (x-www-form-urlencoded):
  - `email`
  - `password`

Contoh request:

```bash
curl -X POST "http://localhost:8080/register" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=test@example.com&password=Abcd!23456"
```

Response sukses:

```json
{
  "message": "User registered successfully."
}
```

Kemungkinan error:

- `400 Bad Request`:
  - email/password kosong
  - password tidak memenuhi policy
- `409 Conflict`:
  - email sudah terdaftar

### 2) Login

- URL: `/login`
- Body (x-www-form-urlencoded):
  - `email`
  - `password`

Contoh request:

```bash
curl -X POST "http://localhost:8080/login" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "email=test@example.com&password=Abcd!23456"
```

Response sukses:

```json
{
  "message": "Login successful"
}
```

Kemungkinan error:

- `400 Bad Request`:
  - parameter wajib tidak dikirim / kosong
- `404 Not Found`:
  - email tidak ditemukan
- `401 Unauthorized`:
  - password tidak cocok

## Password Policy

Password minimal 10 karakter dan harus mengandung:

- huruf kecil
- huruf besar
- angka
- karakter punctuation (contoh: `!@#$%^&*`)

Contoh valid: `Abcd!23456`

## Postman Quick Setup

1. Buat request baru `POST`
2. URL:
   - `http://localhost:8080/register` atau `http://localhost:8081/register`
   - `http://localhost:8080/login` atau `http://localhost:8081/login`
3. Pilih tab **Body** -> **x-www-form-urlencoded**
4. Tambahkan key:
   - `email`
   - `password`
5. Klik **Send**

