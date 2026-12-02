# Book API (Spring Boot + MySQL)

API REST quan ly sach, tac gia va the loai. Java 17+, Maven, Spring Data JPA/Hibernate.

## Chay local

1. Cai Java 17 tro len va MySQL 8; tao database:

   ```sql
   CREATE DATABASE book_api CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Tao database va cap quyen cho tai khoan MySQL cua ban (vi du dang nhap MySQL bang tai khoan quan tri):

   ```sql
   CREATE DATABASE book_api CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   CREATE USER 'book_api_user'@'localhost' IDENTIFIED BY 'doi_mat_khau_nay';
   GRANT ALL PRIVILEGES ON book_api.* TO 'book_api_user'@'localhost';
   ```

   Profile `dev` mac dinh ket noi `localhost:3306` voi user `root`, password rong. Nen dung user rieng nhu vi du tren; dat thong tin ket noi trong PowerShell:

   ```powershell
   $env:DB_USERNAME = 'book_api_user'
   $env:DB_PASSWORD = 'doi_mat_khau_nay'
   ```

3. Cai Maven 3.9+ va chay tu thu muc project: `mvn spring-boot:run`. Hoac build artifact bang `mvn -DskipTests package`, sau do chay `java -jar target/book-api-0.0.1-SNAPSHOT.jar`.

## API

| Method | URL | Mo ta |
|---|---|---|
| GET | `/api/books` | Danh sach sach |
| GET | `/api/books/{id}` | Chi tiet sach |
| POST | `/api/books` | Tao sach |
| PUT | `/api/books/{id}` | Cap nhat sach |
| DELETE | `/api/books/{id}` | Xoa sach |
| GET/POST | `/api/authors` | Xem / tao tac gia |
| GET/POST | `/api/categories` | Xem / tao the loai |

Tao tac gia: `POST /api/authors` voi `{"name":"Nguyen Van A"}`. Tao the loai: `POST /api/categories` voi `{"name":"Cong nghe"}`. Sau do tao sach:

```json
{"title":"Spring Boot co ban","price":120000,"authorId":1,"categoryId":1}
```

## Profile

- `dev` duoc chon mac dinh; Hibernate cap nhat schema (`ddl-auto=update`) va hien SQL.
- `local`: dung H2 trong bo nho de chay thu nhanh ma khong can cai database hay tai khoan MySQL. Du lieu bi xoa khi dung ung dung; console tai `/h2-console`.
- `prod`: dat `SPRING_PROFILES_ACTIVE=prod`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`. Profile nay chi validate schema (`ddl-auto=validate`), khong tu sua database.

Quan he: mot tac gia/the loai co the co nhieu sach; moi sach bat buoc thuoc mot tac gia va mot the loai.
