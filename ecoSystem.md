1. BUILD TOOLS
1.1 - Tổng quan

- Build Tool là công cụ tự động hóa quá trình biên dịch, kiểm thử, đóng gói và triển khai dự án Java.
- Vai trò chính:
	+ Quản lý dependencies: tải thư viện từ repository về, xử lý transitive dependencies.
	+ Build lifecycle: compile -> test -> package -> install -> deploy.
	+ Chuẩn hóa cấu trúc dự án: mọi thành viên trong team dùng chung cấu trúc.
	+ Tích hợp CI/CD: Jenkins, GitHub Actions đều hiểu Maven/Gradle.
- Hai build tool phổ biến nhất trong Java: Maven và Gradle.


1.2 - Maven

- Maven dùng file cấu hình XML: pom.xml (Project Object Model).
- Cấu trúc thư mục chuẩn Maven:
	my-project/
	├── pom.xml
	├── src/
	│   ├── main/
	│   │   ├── java/          <- source code chính
	│   │   └── resources/     <- file config, properties, SQL...
	│   └── test/
	│       ├── java/          <- source code test
	│       └── resources/     <- resources dùng riêng cho test
	└── target/                <- output sau khi build (tự sinh ra)

- Cấu trúc pom.xml cơ bản:
	<?xml version="1.0" encoding="UTF-8"?>
	<project xmlns="http://maven.apache.org/POM/4.0.0"
	         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
	                             http://maven.apache.org/xsd/maven-4.0.0.xsd">
	    <modelVersion>4.0.0</modelVersion>

	    <!-- Định danh dự án -->
	    <groupId>com.example</groupId>       <!-- tên tổ chức / domain ngược -->
	    <artifactId>my-project</artifactId>  <!-- tên project -->
	    <version>1.0.0-SNAPSHOT</version>    <!-- version hiện tại -->
	    <packaging>jar</packaging>           <!-- jar / war / pom -->

	    <properties>
	        <maven.compiler.source>17</maven.compiler.source>
	        <maven.compiler.target>17</maven.compiler.target>
	        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
	    </properties>

	    <dependencies>
	        <!-- Khai báo thư viện cần dùng -->
	        <dependency>
	            <groupId>org.postgresql</groupId>
	            <artifactId>postgresql</artifactId>
	            <version>42.7.3</version>
	        </dependency>
	    </dependencies>
	</project>

- Ví dụ khai báo dependency với scope:
	<!-- JDBC driver PostgreSQL - chỉ cần lúc runtime -->
	<dependency>
	    <groupId>org.postgresql</groupId>
	    <artifactId>postgresql</artifactId>
	    <version>42.7.3</version>
	    <scope>runtime</scope>
	</dependency>

	<!-- JUnit - chỉ cần lúc test -->
	<dependency>
	    <groupId>org.junit.jupiter</groupId>
	    <artifactId>junit-jupiter</artifactId>
	    <version>5.10.2</version>
	    <scope>test</scope>
	</dependency>

- Maven Build Lifecycle - 3 lifecycle chính:
	+ default (build chính):
		validate   -> compile -> test -> package -> verify -> install -> deploy
	+ clean:
		pre-clean  -> clean -> post-clean
	+ site:
		pre-site   -> site -> post-site -> site-deploy

- Các lệnh Maven thường dùng:
	mvn compile              // biên dịch source code
	mvn test                 // chạy unit test
	mvn package              // đóng gói thành .jar / .war
	mvn install              // đóng gói + lưu vào local repository (~/.m2)
	mvn clean                // xóa thư mục target/
	mvn clean package        // xóa rồi đóng gói lại (dùng nhiều nhất)
	mvn clean install -DskipTests // build không chạy test
	mvn dependency:tree      // xem toàn bộ dependency tree
	mvn dependency:resolve   // tải tất cả dependency về local

- Transitive Dependency:
	+ Khi khai báo A, nếu A phụ thuộc B thì Maven tự tải B về (dependency của dependency).
	+ Xung đột phiên bản: Maven dùng "nearest definition" — dependency gần nhất trong tree thắng.
	+ Loại trừ dependency không cần:
		<dependency>
		    <groupId>com.example</groupId>
		    <artifactId>library-a</artifactId>
		    <version>1.0</version>
		    <exclusions>
		        <exclusion>
		            <groupId>org.unwanted</groupId>
		            <artifactId>unwanted-lib</artifactId>
		        </exclusion>
		    </exclusions>
		</dependency>

 Lưu ý: 	SNAPSHOT có nghĩa là version đang phát triển, chưa release.			   
			Maven tải lại SNAPSHOT mỗi ngày 1 lần (hoặc khi có -U).				   
			Local repository mặc định: ~/.m2/repository						   
			Central repository: https://repo.maven.apache.org/maven2/			   

- Ưu điểm Maven:
	+ Convention over configuration: cấu trúc chuẩn, ai vào project cũng hiểu ngay.
	+ XML rõ ràng, dễ đọc, dễ audit dependency.
	+ Hệ sinh thái plugin phong phú, ổn định lâu năm.
	+ Được hỗ trợ cực tốt bởi mọi IDE (IntelliJ, Eclipse, VS Code).
	+ Phổ biến nhất trong doanh nghiệp Java truyền thống và Spring Boot.
	+ Tài liệu, Stack Overflow nhiều -> dễ tra cứu khi gặp vấn đề.

- Nhược điểm Maven:
	+ XML verbose: file pom.xml dài, nhiều boilerplate cho dự án phức tạp.
	+ Tốc độ build chậm hơn Gradle: không có incremental build, không có build cache mạnh.
	+ Kém linh hoạt: khó tùy chỉnh build logic ngoài convention có sẵn.
	+ Không hỗ trợ tốt multi-project build phức tạp như Gradle.

- Khi nào dùng Maven:
	+ Dự án Java enterprise, team lớn cần chuẩn hóa.
	+ Khi join project cũ đã dùng Maven (đừng migrate chỉ vì thích Gradle).
	+ Fresher/Intern: Maven phổ biến hơn trong JD tuyển dụng Java backend.
	+ Khi cần tài liệu nhiều, cộng đồng lớn để học.


1.3 - Gradle

- Gradle dùng file cấu hình bằng Groovy DSL (build.gradle) hoặc Kotlin DSL (build.gradle.kts).
- Nhanh hơn Maven nhờ incremental build và build cache (chỉ build lại phần thay đổi).
- Cấu trúc thư mục: giống Maven (src/main/java, src/test/java).

- Cấu trúc build.gradle (Groovy DSL) cơ bản:
	plugins {
	    id 'java'
	    id 'application'
	}

	group = 'com.example'
	version = '1.0.0'
	sourceCompatibility = '17'

	repositories {
	    mavenCentral() // nơi tải dependency
	}

	dependencies {
	    // compile + runtime
	    implementation 'org.postgresql:postgresql:42.7.3'

	    // chỉ dùng lúc test
	    testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2'

	    // runtime only (không cần lúc compile)
	    runtimeOnly 'org.slf4j:slf4j-simple:2.0.12'
	}

	test {
	    useJUnitPlatform()
	}

- Cấu trúc build.gradle.kts (Kotlin DSL) - được khuyến khích hơn vì type-safe:
	plugins {
	    java
	    application
	}

	group = "com.example"
	version = "1.0.0"

	repositories {
	    mavenCentral()
	}

	dependencies {
	    implementation("org.postgresql:postgresql:42.7.3")
	    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
	}

- Gradle Dependency Configuration (tương đương Maven scope):
	Configuration       Tương đương Maven scope     Mô tả
	implementation      compile                     Dùng lúc compile + runtime, không expose ra ngoài
	api                 compile                     Như implementation nhưng expose cho module khác dùng
	testImplementation  test                        Chỉ dùng trong test
	runtimeOnly         runtime                     Chỉ cần lúc runtime
	compileOnly         provided                    Chỉ cần lúc compile (Lombok, Servlet API)
	testRuntimeOnly     -                           Chỉ cần lúc chạy test

- Các lệnh Gradle thường dùng:
	./gradlew build              // build toàn bộ dự án
	./gradlew test               // chạy test
	./gradlew clean              // xóa thư mục build/
	./gradlew clean build        // xóa rồi build lại
	./gradlew dependencies       // xem dependency tree
	./gradlew tasks              // xem tất cả task có thể chạy
	./gradlew build --scan       // build kèm report chi tiết
	./gradlew build -x test      // build bỏ qua test

 Lưu ý: 	Luôn dùng ./gradlew (Gradle Wrapper) thay vì gradle để đảm bảo		   
			mọi người trong team dùng cùng version Gradle.						   
			Gradle nhanh hơn Maven đáng kể ở dự án lớn nhờ build cache.		   
			Maven ổn định hơn, phổ biến hơn trong doanh nghiệp Java truyền thống. 

- Ưu điểm Gradle:
	+ Nhanh hơn Maven đáng kể: incremental build (chỉ build phần thay đổi) + build cache.
	+ Ngôn ngữ DSL linh hoạt: dễ viết custom task, logic build phức tạp.
	+ Kotlin DSL type-safe: IDE autocomplete đầy đủ, bắt lỗi ngay lúc viết config.
	+ Hỗ trợ multi-project build tốt hơn Maven.
	+ Mặc định trong Android, được Google và nhiều công ty lớn dùng.
	+ Tích hợp tốt với các công cụ hiện đại (Kotlin, Spring mới).

- Nhược điểm Gradle:
	+ Đường cong học tập cao hơn: cần hiểu DSL, Groovy hoặc Kotlin.
	+ Build script dễ trở nên phức tạp, khó đọc nếu lạm dụng custom logic.
	+ Debug lỗi build khó hơn Maven (error message đôi khi mơ hồ).
	+ Ít phổ biến hơn trong JD tuyển dụng Java backend truyền thống.
	+ Version Gradle Wrapper phải đồng bộ trong team, dễ gây xung đột.

- Khi nào dùng Gradle:
	+ Dự án Android (bắt buộc).
	+ Dự án Spring Boot mới, microservice cần build nhanh.
	+ Khi dự án có multi-module phức tạp.
	+ Khi team đã quen Kotlin/Groovy DSL.


1.4 - So sánh Maven và Gradle

	Tiêu chí            Maven                       Gradle
	Ngôn ngữ config     XML (pom.xml)               Groovy / Kotlin DSL
	Tốc độ build        Chậm hơn                    Nhanh hơn (cache, incremental)
	Độ phổ biến         Rất phổ biến (enterprise)   Phổ biến (Android, Spring mới)
	Độ dễ học           Dễ đọc hơn (XML rõ ràng)    Cần hiểu DSL
	Tính linh hoạt      Cứng nhắc hơn (convention)  Linh hoạt hơn (custom task dễ)
	IDE support         Rất tốt                     Rất tốt
	Spring Boot default Có hỗ trợ                   Có hỗ trợ
	Khi nào chọn        Dự án enterprise, team lớn  Android, microservice, cần tốc độ


2. DATABASE & SQL
2.1 - Tổng quan PostgreSQL

- PostgreSQL là hệ quản trị cơ sở dữ liệu quan hệ mã nguồn mở, mạnh mẽ và tuân thủ chuẩn SQL.
- Kết nối PostgreSQL:
	Host:     localhost
	Port:     5432 (mặc định)
	Database: tên_database
	User:     postgres (mặc định)
	Password: mật_khẩu

- Kiểu dữ liệu thường dùng trong PostgreSQL:
	Kiểu            Mô tả
	INTEGER         Số nguyên 32-bit
	BIGINT          Số nguyên 64-bit
	SERIAL          Auto-increment integer (tương đương AUTO_INCREMENT)
	BIGSERIAL       Auto-increment bigint
	NUMERIC(p,s)    Số thực chính xác (dùng cho tiền tệ)
	FLOAT / REAL    Số thực xấp xỉ
	VARCHAR(n)      Chuỗi tối đa n ký tự
	TEXT            Chuỗi không giới hạn độ dài
	BOOLEAN         true / false
	DATE            Ngày (yyyy-MM-dd)
	TIMESTAMP       Ngày + giờ
	TIMESTAMPTZ     Timestamp có timezone
	UUID            Chuỗi định danh duy nhất
	JSONB           JSON dạng binary, hỗ trợ index


2.2 - DDL (Data Definition Language) - Định nghĩa cấu trúc

- Tạo bảng:
	CREATE TABLE users (
	    id         BIGSERIAL    PRIMARY KEY,
	    username   VARCHAR(50)  NOT NULL UNIQUE,
	    email      VARCHAR(100) NOT NULL UNIQUE,
	    full_name  VARCHAR(100),
	    age        INTEGER      CHECK (age >= 0),
	    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
	);

- Tạo bảng có khóa ngoại (FOREIGN KEY):
	CREATE TABLE orders (
	    id         BIGSERIAL PRIMARY KEY,
	    user_id    BIGINT    NOT NULL,
	    total      NUMERIC(10, 2),
	    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	    CONSTRAINT fk_orders_user FOREIGN KEY (user_id)
	        REFERENCES users(id)
	        ON DELETE CASCADE    -- xóa user -> xóa luôn order
	        ON UPDATE CASCADE    -- cập nhật id user -> cập nhật luôn
	);

- Chỉnh sửa bảng:
	ALTER TABLE users ADD COLUMN phone VARCHAR(20);          // thêm cột
	ALTER TABLE users DROP COLUMN phone;                     // xóa cột
	ALTER TABLE users ALTER COLUMN full_name SET NOT NULL;   // đặt NOT NULL
	ALTER TABLE users RENAME COLUMN full_name TO name;       // đổi tên cột
	ALTER TABLE users ADD CONSTRAINT uq_phone UNIQUE(phone); // thêm constraint

- Xóa bảng:
	DROP TABLE orders;             // xóa bảng (lỗi nếu có FK tham chiếu đến)
	DROP TABLE orders CASCADE;     // xóa bảng + các FK liên quan
	DROP TABLE IF EXISTS orders;   // xóa nếu tồn tại, không lỗi nếu không có

- Index:
	CREATE INDEX idx_users_email ON users(email);           // tăng tốc tìm kiếm theo email
	CREATE UNIQUE INDEX uq_username ON users(username);     // index + unique constraint
	DROP INDEX idx_users_email;


2.3 - DML (Data Manipulation Language) - CRUD

- INSERT:
	-- Thêm 1 dòng
	INSERT INTO users (username, email, full_name, age)
	VALUES ('lamnhhe', 'lam@example.com', 'Nguyen Huy Lam', 22);

	-- Thêm nhiều dòng cùng lúc
	INSERT INTO users (username, email, age) VALUES
	    ('alice', 'alice@example.com', 25),
	    ('bob',   'bob@example.com',   30);

	-- Thêm và trả về dòng vừa thêm (PostgreSQL specific)
	INSERT INTO users (username, email)
	VALUES ('charlie', 'charlie@example.com')
	RETURNING id, username, created_at;

- SELECT:
	-- Lấy tất cả
	SELECT * FROM users;

	-- Lấy các cột cụ thể
	SELECT id, username, email FROM users;

	-- Lọc với WHERE
	SELECT * FROM users WHERE age > 20;
	SELECT * FROM users WHERE age BETWEEN 20 AND 30;
	SELECT * FROM users WHERE username LIKE 'lam%';    // bắt đầu bằng 'lam'
	SELECT * FROM users WHERE username ILIKE '%lam%';  // chứa 'lam', không phân biệt hoa thường
	SELECT * FROM users WHERE age IN (20, 25, 30);
	SELECT * FROM users WHERE email IS NOT NULL;

	-- Sắp xếp
	SELECT * FROM users ORDER BY age DESC, username ASC;

	-- Giới hạn kết quả (phân trang)
	SELECT * FROM users ORDER BY id LIMIT 10 OFFSET 20; // trang 3 (10 dòng/trang)

	-- Alias (đặt tên tạm)
	SELECT username AS name, age AS tuoi FROM users;

- UPDATE:
	UPDATE users SET age = 23 WHERE id = 1;
	UPDATE users SET age = age + 1, email = 'new@email.com' WHERE username = 'lamnhhe';

	-- Cập nhật và trả về dòng đã cập nhật
	UPDATE users SET age = 24 WHERE id = 1 RETURNING *;

 Lưu ý: 	LUÔN có WHERE khi UPDATE/DELETE, nếu không sẽ cập nhật/xóa toàn bộ bảng!   

- DELETE:
	DELETE FROM users WHERE id = 1;
	DELETE FROM users WHERE created_at < NOW() - INTERVAL '1 year'; // xóa record cũ
	TRUNCATE TABLE users;        // xóa toàn bộ dữ liệu, nhanh hơn DELETE không WHERE
	TRUNCATE TABLE users RESTART IDENTITY; // xóa + reset serial về 1


2.4 - Aggregate Functions & GROUP BY

- Hàm tổng hợp:
	SELECT COUNT(*)            FROM users;               // đếm tổng
	SELECT COUNT(age)          FROM users;               // đếm dòng có age không null
	SELECT AVG(age)            FROM users;               // trung bình
	SELECT SUM(age)            FROM users;               // tổng
	SELECT MAX(age), MIN(age)  FROM users;               // lớn nhất, nhỏ nhất

- GROUP BY — nhóm dữ liệu:
	-- Đếm số user theo từng độ tuổi
	SELECT age, COUNT(*) AS total
	FROM users
	GROUP BY age
	ORDER BY age;

	-- HAVING — lọc sau khi GROUP BY (không dùng WHERE với aggregate)
	SELECT age, COUNT(*) AS total
	FROM users
	GROUP BY age
	HAVING COUNT(*) > 2    -- chỉ lấy nhóm có hơn 2 người
	ORDER BY total DESC;

 Lưu ý: 	WHERE lọc trước GROUP BY (lọc từng dòng).						   
			HAVING lọc sau GROUP BY (lọc từng nhóm).						   
			Cột trong SELECT phải có trong GROUP BY hoặc là aggregate function.   


2.5 - JOIN

- INNER JOIN — chỉ lấy dòng khớp ở cả 2 bảng:
	SELECT u.username, o.id AS order_id, o.total
	FROM users u
	INNER JOIN orders o ON u.id = o.user_id;

- LEFT JOIN — lấy tất cả bên trái, NULL nếu bên phải không khớp:
	SELECT u.username, o.id AS order_id
	FROM users u
	LEFT JOIN orders o ON u.id = o.user_id;
	-- User không có order -> order_id = NULL

- RIGHT JOIN — lấy tất cả bên phải, NULL nếu bên trái không khớp:
	SELECT u.username, o.id AS order_id
	FROM users u
	RIGHT JOIN orders o ON u.id = o.user_id;

- FULL OUTER JOIN — lấy tất cả cả 2 bảng, NULL ở bên không khớp:
	SELECT u.username, o.id AS order_id
	FROM users u
	FULL OUTER JOIN orders o ON u.id = o.user_id;

- Minh họa trực quan:
	users:  [A, B, C]      orders: [B, C, D]
	INNER:  [B, C]                          chỉ khớp
	LEFT:   [A, B, C]                       tất cả users, D không có
	RIGHT:  [B, C, D]                       tất cả orders, A không có
	FULL:   [A, B, C, D]                    tất cả cả 2

- JOIN nhiều bảng:
	SELECT u.username, o.id, p.name AS product_name
	FROM users u
	INNER JOIN orders o   ON u.id = o.user_id
	INNER JOIN products p ON o.product_id = p.id
	WHERE o.total > 100
	ORDER BY o.created_at DESC;

 Lưu ý: 	Dùng alias (u, o, p) để tránh viết tên bảng dài.				   
			INNER JOIN = JOIN (có thể viết tắt).							   
			Luôn chỉ định bảng khi tên cột trùng nhau: u.id thay vì chỉ id.   


2.6 - Subquery và CTE

- Subquery (truy vấn con):
	-- Lấy user có tuổi lớn hơn tuổi trung bình
	SELECT * FROM users
	WHERE age > (SELECT AVG(age) FROM users);

	-- Subquery trong FROM (derived table)
	SELECT avg_data.avg_age
	FROM (SELECT AVG(age) AS avg_age FROM users) AS avg_data;

- CTE (Common Table Expression) — dùng WITH, dễ đọc hơn subquery lồng nhau:
	WITH active_users AS (
	    SELECT * FROM users WHERE age BETWEEN 18 AND 35
	),
	user_orders AS (
	    SELECT user_id, COUNT(*) AS order_count
	    FROM orders
	    GROUP BY user_id
	)
	SELECT u.username, uo.order_count
	FROM active_users u
	JOIN user_orders uo ON u.id = uo.user_id
	ORDER BY uo.order_count DESC;


2.7 - Transaction

- Transaction đảm bảo tính toàn vẹn dữ liệu (ACID).
- Cú pháp:
	BEGIN;                              -- bắt đầu transaction
	    UPDATE accounts SET balance = balance - 500 WHERE id = 1;
	    UPDATE accounts SET balance = balance + 500 WHERE id = 2;
	COMMIT;                             -- xác nhận, lưu thay đổi

	-- Nếu có lỗi
	ROLLBACK;                           -- hủy toàn bộ thay đổi trong transaction

- SAVEPOINT — rollback về điểm giữa:
	BEGIN;
	    INSERT INTO logs VALUES ('step1');
	    SAVEPOINT sp1;
	    INSERT INTO logs VALUES ('step2');
	    ROLLBACK TO sp1;    -- hủy step2, giữ step1
	COMMIT;

 Lưu ý: 	ACID: Atomicity(tất cả hoặc không), Consistency(dữ liệu hợp lệ),	   
			Isolation(transaction độc lập), Durability(commit rồi không mất).	   

- Ưu điểm PostgreSQL:
	+ Tuân thủ chuẩn SQL đầy đủ nhất trong các RDBMS phổ biến.
	+ Hỗ trợ kiểu dữ liệu phong phú: JSONB, UUID, Array, hstore, kiểu địa lý (PostGIS).
	+ ACID đầy đủ, transaction mạnh mẽ, Multiversion Concurrency Control (MVCC).
	+ Mã nguồn mở, miễn phí, cộng đồng lớn, tài liệu tốt.
	+ Hỗ trợ full-text search, window functions, CTE đệ quy.
	+ Index đa dạng: B-tree, Hash, GIN, GiST, BRIN.
	+ Rất phù hợp cho ứng dụng phức tạp, dữ liệu có cấu trúc.

- Nhược điểm PostgreSQL:
	+ Nặng hơn MySQL cho các use case đơn giản, tiêu thụ RAM nhiều hơn.
	+ Tốc độ đọc đơn giản đôi khi chậm hơn MySQL trong benchmark cơ bản.
	+ Replication và clustering phức tạp hơn MySQL/MariaDB.
	+ Ít hosting provider hỗ trợ mặc định hơn MySQL (dù đang tăng nhanh).

- Khi nào dùng PostgreSQL:
	+ Ứng dụng yêu cầu tính toàn vẹn dữ liệu cao (tài chính, y tế, LIMS).
	+ Cần lưu JSON bán cấu trúc kết hợp với quan hệ (dùng JSONB).
	+ Ứng dụng phân tích dữ liệu, báo cáo phức tạp (window functions, CTE).
	+ Dự án mới không bị ràng buộc stack cũ — PostgreSQL là lựa chọn mặc định tốt.

- Khi nào KHÔNG dùng SQL (chuyển sang NoSQL):
	+ Dữ liệu phi cấu trúc hoàn toàn, schema thay đổi liên tục -> MongoDB.
	+ Cần ghi với tốc độ cực cao, time-series -> InfluxDB, Cassandra.
	+ Cache, session, pub/sub -> Redis.


3. JDBC (Java Database Connectivity)
3.1 - Tổng quan

- JDBC là API chuẩn của Java để kết nối và thao tác với database.
- JDBC là tầng thấp nhất — JPA/Hibernate, Spring Data đều xây dựng trên JDBC.
- Hiểu JDBC giúp hiểu bản chất, debug được lỗi khi dùng framework cấp cao hơn.

- Luồng hoạt động:
	App Java  ->  JDBC API  ->  JDBC Driver  ->  Database
	                            (postgresql-xx.jar)

- Thêm dependency PostgreSQL JDBC driver vào pom.xml:
	<dependency>
	    <groupId>org.postgresql</groupId>
	    <artifactId>postgresql</artifactId>
	    <version>42.7.3</version>
	</dependency>


3.2 - Kết nối Database

- Connection URL format PostgreSQL:
	jdbc:postgresql://host:port/database_name
	jdbc:postgresql://localhost:5432/mydb

- Tạo kết nối:
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	String url  = "jdbc:postgresql://localhost:5432/mydb";
	String user = "postgres";
	String pass = "password";

	try (Connection conn = DriverManager.getConnection(url, user, pass)) {
	    System.out.println("Kết nối thành công!");
	    // dùng conn ở đây
	} catch (SQLException e) {
	    System.err.println("Lỗi kết nối: " + e.getMessage());
	}
	// try-with-resources tự động đóng conn khi thoát khỏi block

 Lưu ý: 	Luôn dùng try-with-resources để đảm bảo Connection được đóng.		   
			Connection không đóng -> connection leak -> database từ chối kết nối mới.   


3.3 - Statement và PreparedStatement

- Statement — dùng cho câu SQL tĩnh (không có tham số):
	try (Connection conn = DriverManager.getConnection(url, user, pass);
	     Statement stmt = conn.createStatement()) {

	    // executeQuery cho SELECT -> trả về ResultSet
	    ResultSet rs = stmt.executeQuery("SELECT * FROM users");

	    while (rs.next()) {
	        int    id       = rs.getInt("id");
	        String username = rs.getString("username");
	        int    age      = rs.getInt("age");
	        System.out.println(id + " - " + username + " - " + age);
	    }

	    // executeUpdate cho INSERT/UPDATE/DELETE -> trả về số dòng bị ảnh hưởng
	    int rows = stmt.executeUpdate("DELETE FROM users WHERE age < 18");
	    System.out.println("Đã xóa " + rows + " dòng");
	}

- PreparedStatement — dùng khi có tham số động (LUÔN ưu tiên hơn Statement):
	String sql = "SELECT * FROM users WHERE username = ? AND age > ?";

	try (Connection conn = DriverManager.getConnection(url, user, pass);
	     PreparedStatement pstmt = conn.prepareStatement(sql)) {

	    pstmt.setString(1, "lamnhhe"); // ? đầu tiên
	    pstmt.setInt(2, 18);           // ? thứ hai

	    ResultSet rs = pstmt.executeQuery();
	    while (rs.next()) {
	        System.out.println(rs.getString("username"));
	    }
	}

- PreparedStatement INSERT với RETURNING:
	String sql = "INSERT INTO users (username, email, age) VALUES (?, ?, ?) RETURNING id";

	try (Connection conn = DriverManager.getConnection(url, user, pass);
	     PreparedStatement pstmt = conn.prepareStatement(sql)) {

	    pstmt.setString(1, "newuser");
	    pstmt.setString(2, "new@example.com");
	    pstmt.setInt(3, 25);

	    ResultSet rs = pstmt.executeQuery(); // dùng executeQuery vì có RETURNING
	    if (rs.next()) {
	        long newId = rs.getLong("id");
	        System.out.println("Đã thêm user với id = " + newId);
	    }
	}

 Lưu ý: 	KHÔNG dùng Statement với input từ user -> SQL Injection.			   
			Ví dụ tấn công: username = "' OR '1'='1" -> truy vấn luôn đúng.	   
			PreparedStatement tự escape tham số -> an toàn hoàn toàn.			   
			PreparedStatement còn nhanh hơn Statement vì DB cache execution plan.   


3.4 - Transaction với JDBC

	Connection conn = null;
	try {
	    conn = DriverManager.getConnection(url, user, pass);
	    conn.setAutoCommit(false);  // tắt auto-commit để tự quản lý transaction

	    PreparedStatement ps1 = conn.prepareStatement(
	        "UPDATE accounts SET balance = balance - ? WHERE id = ?");
	    ps1.setDouble(1, 500.0);
	    ps1.setInt(2, 1);
	    ps1.executeUpdate();

	    PreparedStatement ps2 = conn.prepareStatement(
	        "UPDATE accounts SET balance = balance + ? WHERE id = ?");
	    ps2.setDouble(1, 500.0);
	    ps2.setInt(2, 2);
	    ps2.executeUpdate();

	    conn.commit();  // xác nhận transaction
	    System.out.println("Chuyển tiền thành công");

	} catch (SQLException e) {
	    if (conn != null) {
	        conn.rollback();  // rollback nếu có lỗi
	    }
	    System.err.println("Lỗi: " + e.getMessage());
	} finally {
	    if (conn != null) conn.close();
	}


3.5 - Connection Pool (khái niệm quan trọng)

- Vấn đề: Mỗi lần tạo Connection tốn 50-100ms (TCP handshake, auth...).
- Giải pháp: Connection Pool — tạo sẵn N connection, tái sử dụng, không đóng ngay.
- Thư viện phổ biến: HikariCP (nhanh nhất, Spring Boot dùng mặc định).

- Dependency HikariCP:
	<dependency>
	    <groupId>com.zaxxer</groupId>
	    <artifactId>HikariCP</artifactId>
	    <version>5.1.0</version>
	</dependency>

- Cấu hình HikariCP:
	import com.zaxxer.hikari.HikariConfig;
	import com.zaxxer.hikari.HikariDataSource;

	HikariConfig config = new HikariConfig();
	config.setJdbcUrl("jdbc:postgresql://localhost:5432/mydb");
	config.setUsername("postgres");
	config.setPassword("password");
	config.setMaximumPoolSize(10);    // tối đa 10 connection đồng thời
	config.setMinimumIdle(2);         // giữ ít nhất 2 connection sẵn sàng
	config.setConnectionTimeout(30000); // chờ tối đa 30s để lấy connection

	HikariDataSource dataSource = new HikariDataSource(config);

	// Dùng như bình thường
	try (Connection conn = dataSource.getConnection()) {
	    // ...
	}

 Lưu ý: 	Trong thực tế production, LUÔN dùng Connection Pool, không tạo Connection thẳng.   
			Spring Boot tự cấu hình HikariCP khi có spring-boot-starter-data-jpa.			   

- Ưu điểm JDBC:
	+ Kiểm soát hoàn toàn câu SQL: tối ưu query, debug dễ, không có magic ẩn.
	+ Hiệu năng cao nhất: không có overhead của ORM (mapping, reflection, cache).
	+ Nhẹ: không cần thêm thư viện nặng, chỉ cần JDBC driver.
	+ Linh hoạt: chạy được mọi câu SQL phức tạp, stored procedure, batch.
	+ Là nền tảng hiểu Spring JDBC, JPA, Hibernate hoạt động bên dưới như thế nào.

- Nhược điểm JDBC:
	+ Boilerplate nhiều: try-catch, đóng Connection/Statement/ResultSet lặp đi lặp lại.
	+ Mapping thủ công: phải tự map ResultSet sang Java object (dễ sai tên cột).
	+ Không có lazy loading, cache, relationship management như JPA/Hibernate.
	+ SQL thuần: thay đổi DB (PostgreSQL -> MySQL) phải sửa nhiều câu SQL.
	+ Khó maintain khi dự án lớn: SQL rải rác khắp codebase.

- Khi nào dùng JDBC thuần:
	+ Dự án nhỏ, đơn giản, không cần ORM.
	+ Cần tối ưu query cực kỳ, không chấp nhận overhead của ORM.
	+ Query phức tạp mà ORM không hỗ trợ tốt (stored procedure, dynamic SQL).
	+ Học để hiểu nguyên lý trước khi học Spring Data JPA.

- Khi nào KHÔNG dùng JDBC thuần (dùng thay thế):
	+ Dự án lớn, nhiều entity, quan hệ phức tạp -> Spring Data JPA / Hibernate.
	+ Cần giảm boilerplate nhưng vẫn muốn kiểm soát SQL -> MyBatis, Spring JDBC Template.
	+ Dùng Spring Boot -> Spring Data JPA là lựa chọn mặc định.

	Tóm tắt chọn lựa:
	Tình huống                                   Dùng gì
	──────────────────────────────────────────────────────────────────────────
	Học / hiểu nguyên lý                          JDBC thuần
	Dự án nhỏ, cần kiểm soát SQL                  JDBC + HikariCP
	Muốn giảm boilerplate, vẫn viết SQL            Spring JDBC Template / MyBatis
	Dự án lớn, nhiều entity, CRUD phức tạp         Spring Data JPA / Hibernate


4. GIT
4.1 - Tổng quan

- Git là hệ thống quản lý phiên bản phân tán (Distributed Version Control System).
- Mỗi developer có bản sao đầy đủ của repository trên máy (local repo).
- Remote repo: GitHub, GitLab, Bitbucket.

- 3 khu vực chính:
	Working Directory  ->  Staging Area (Index)  ->  Local Repository  ->  Remote Repository
	(file đang sửa)        (git add)                  (git commit)           (git push)


4.2 - Các lệnh cơ bản

- Khởi tạo và clone:
	git init                              // tạo repo mới tại thư mục hiện tại
	git clone <url>                       // clone repo từ remote về local
	git clone <url> my-folder            // clone vào thư mục tên tùy chỉnh

- Kiểm tra trạng thái:
	git status                            // xem file nào thay đổi, chưa staged
	git log                               // xem lịch sử commit
	git log --oneline                     // log gọn 1 dòng mỗi commit
	git log --oneline --graph --all       // log dạng đồ thị tất cả branch
	git diff                              // xem thay đổi chưa staged
	git diff --staged                     // xem thay đổi đã staged

- Staging và Commit:
	git add file.java                     // thêm 1 file vào staging
	git add .                             // thêm tất cả thay đổi vào staging
	git add src/                          // thêm cả thư mục
	git commit -m "feat: add user login"  // commit với message
	git commit -am "fix: correct typo"    // add tất cả tracked file + commit luôn

- Push và Pull:
	git push origin main                  // push branch main lên remote
	git push -u origin feature/login     // push + đặt upstream (lần sau chỉ cần git push)
	git pull                              // pull = fetch + merge
	git pull origin main                  // pull branch main từ remote
	git fetch                             // tải về nhưng chưa merge
	git fetch --all                       // tải tất cả branch từ remote


4.3 - Branch

- Tại sao dùng branch: cô lập tính năng mới, không ảnh hưởng code đang chạy trên main.

	git branch                            // xem tất cả branch local
	git branch -a                         // xem tất cả branch (local + remote)
	git branch feature/user-auth          // tạo branch mới
	git checkout feature/user-auth        // chuyển sang branch
	git checkout -b feature/user-auth     // tạo + chuyển sang branch (gọn hơn)
	git switch feature/user-auth          // Git 2.23+, thay thế checkout
	git switch -c feature/user-auth       // tạo + chuyển (Git 2.23+)
	git branch -d feature/user-auth       // xóa branch đã merge
	git branch -D feature/user-auth       // xóa branch bất kể đã merge chưa


4.4 - Merge và Rebase

- Merge — gộp branch vào branch hiện tại:
	git checkout main
	git merge feature/user-auth           // merge feature vào main

	// Kết quả: tạo 1 merge commit, giữ nguyên lịch sử của cả 2 branch
	//          main: A--B--C--M  (M là merge commit)
	//          feature:    D--E/

- Rebase — viết lại lịch sử, áp commit của branch lên đầu branch khác:
	git checkout feature/user-auth
	git rebase main                       // đặt commit của feature lên sau commit mới nhất của main

	// Kết quả: lịch sử thẳng hàng, không có merge commit
	//          main:    A--B--C
	//          feature:          D'--E'  (D, E được viết lại)

- Khi nào dùng merge vs rebase:
	Merge:   Khi merge feature vào main/develop (giữ lịch sử đầy đủ, an toàn hơn).
	Rebase:  Khi update branch local với code mới nhất của main (lịch sử gọn sạch).
	         KHÔNG rebase branch đã push lên remote (rewrite lịch sử công khai).

- Xử lý conflict:
	// Conflict xảy ra khi 2 người sửa cùng 1 dòng
	// File conflict trông như sau:
	<<<<<<< HEAD
	    int x = 10; // code của branch hiện tại
	=======
	    int x = 20; // code từ branch được merge
	>>>>>>> feature/user-auth

	// Cách xử lý: sửa file thủ công giữ lại code đúng, rồi:
	git add file-conflict.java
	git commit                            // hoàn thành merge
	// Hoặc hủy merge:
	git merge --abort


4.5 - Quy trình làm việc với branch (Git Flow)

- Quy trình chuẩn trong team:
	1. Cập nhật main mới nhất:
	   git checkout main && git pull

	2. Tạo branch mới từ main:
	   git checkout -b feature/ten-tinh-nang

	3. Code, commit thường xuyên:
	   git add . && git commit -m "feat: mô tả ngắn gọn"

	4. Push branch lên remote:
	   git push -u origin feature/ten-tinh-nang

	5. Tạo Pull Request (PR) / Merge Request (MR) trên GitHub/GitLab.

	6. Team review code, sau khi approve thì merge vào main.

	7. Xóa branch sau khi merge:
	   git branch -d feature/ten-tinh-nang

- Quy tắc đặt tên commit (Conventional Commits):
	feat:     thêm tính năng mới
	fix:      sửa bug
	docs:     cập nhật tài liệu
	style:    format code, không ảnh hưởng logic
	refactor: cấu trúc lại code, không thêm tính năng/sửa bug
	test:     thêm/sửa test
	chore:    cập nhật config, dependency, build script

- Một số lệnh hữu ích khác:
	git stash                             // lưu tạm thay đổi chưa commit
	git stash pop                         // lấy lại thay đổi đã stash
	git stash list                        // xem danh sách stash
	git reset --soft HEAD~1              // undo commit cuối, giữ lại staged changes
	git reset --hard HEAD~1              // undo commit cuối, xóa luôn thay đổi (NGUY HIỂM)
	git revert <commit-hash>             // tạo commit mới đảo ngược 1 commit cũ (an toàn hơn reset)
	git cherry-pick <commit-hash>        // lấy 1 commit cụ thể từ branch khác áp vào branch hiện tại

 Lưu ý: 	git reset --hard xóa vĩnh viễn thay đổi chưa commit -> cẩn thận.		   
			git revert an toàn hơn khi cần undo trên branch đã push lên remote.	   
			Commit thường xuyên, message rõ ràng -> dễ review, dễ rollback.		   

- Ưu điểm Git:
	+ Phân tán: mỗi người có bản sao đầy đủ, làm việc offline được.
	+ Branch nhẹ, tạo/xóa/merge nhanh -> khuyến khích feature branch workflow.
	+ Lịch sử đầy đủ: xem ai thay đổi gì, khi nào, tại sao -> dễ debug regression.
	+ Tích hợp tốt với mọi CI/CD, IDE, platform (GitHub, GitLab, Bitbucket).
	+ Là tiêu chuẩn ngành: 100% dự án thực tế đều dùng Git.

- Nhược điểm Git:
	+ Đường cong học tập: rebase, cherry-pick, reflog, stash... dễ nhầm lẫn ban đầu.
	+ Conflict khi nhiều người sửa cùng file -> phải xử lý thủ công.
	+ Lịch sử có thể bị rewrite (rebase, reset --hard) nếu dùng sai -> mất code.
	+ Binary file (ảnh, PDF, .jar) không diff/merge được, repo phình to.

- Khi nào dùng lệnh nào:
	Tình huống                                        Lệnh phù hợp
	──────────────────────────────────────────────────────────────────────────────
	Undo commit cuối chưa push, muốn giữ thay đổi    git reset --soft HEAD~1
	Undo commit cuối chưa push, bỏ hết thay đổi      git reset --hard HEAD~1
	Undo commit đã push lên remote                    git revert <hash>
	Lưu tạm thay đổi để chuyển branch                git stash
	Lấy 1 commit từ branch khác                       git cherry-pick <hash>
	Đồng bộ branch local với main mới nhất            git rebase main
	Gộp feature branch vào main                       git merge (tạo merge commit)
	Xem ai sửa dòng nào trong file                    git blame <file>
	Tìm commit gây ra bug                             git bisect


5. WEB FUNDAMENTALS (LEGACY)
5.1 - Luồng Request/Response trong Java Web

- Khi browser gửi request đến server Java:
	Browser  ->  HTTP Request  ->  Web Server (Tomcat/Jetty)
	                                    |
	                              Servlet Container
	                                    |
	                              Servlet (doGet/doPost)
	                                    |
	                              Xử lý logic / truy vấn DB
	                                    |
	                              HTTP Response (HTML/JSON)  ->  Browser

- Web Server phổ biến cho Java: Apache Tomcat, Jetty, Undertow.
- Servlet Container: quản lý lifecycle của Servlet, routing request đến đúng Servlet.


5.2 - Servlet

- Servlet là class Java xử lý HTTP request và tạo HTTP response.
- Kế thừa HttpServlet và override doGet(), doPost()...

- Dependency Servlet API (scope=provided vì Tomcat cung cấp lúc runtime):
	<dependency>
	    <groupId>jakarta.servlet</groupId>
	    <artifactId>jakarta.servlet-api</artifactId>
	    <version>6.0.0</version>
	    <scope>provided</scope>
	</dependency>

- Ví dụ Servlet đơn giản:
	import jakarta.servlet.ServletException;
	import jakarta.servlet.annotation.WebServlet;
	import jakarta.servlet.http.HttpServlet;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
	import java.io.IOException;
	import java.io.PrintWriter;

	@WebServlet("/hello")                  // mapping URL /hello -> servlet này
	public class HelloServlet extends HttpServlet {

	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {
	        String name = req.getParameter("name"); // lấy query param: /hello?name=Lam
	        resp.setContentType("text/html; charset=UTF-8");

	        PrintWriter out = resp.getWriter();
	        out.println("<h1>Xin chào, " + name + "!</h1>");
	    }

	    @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {
	        String body = req.getReader().lines()
	            .collect(java.util.stream.Collectors.joining());
	        // xử lý body JSON / form data
	        resp.setStatus(HttpServletResponse.SC_OK);
	        resp.getWriter().write("{\"status\": \"ok\"}");
	    }
	}

- Các method HTTP tương ứng:
	doGet()     -> GET request     (lấy dữ liệu)
	doPost()    -> POST request    (tạo mới)
	doPut()     -> PUT request     (cập nhật toàn bộ)
	doDelete()  -> DELETE request  (xóa)
	doPatch()   -> PATCH request   (cập nhật một phần)

- HttpServletRequest — các method thường dùng:
	req.getParameter("name")        // query param hoặc form field
	req.getParameterMap()           // tất cả params dạng Map
	req.getHeader("Authorization")  // lấy HTTP header
	req.getMethod()                 // GET / POST / PUT...
	req.getRequestURI()             // /hello
	req.getSession()                // lấy hoặc tạo HTTP session
	req.getAttribute("user")        // attribute được set bởi filter/servlet trước

- HttpServletResponse — các method thường dùng:
	resp.setContentType("application/json") // đặt Content-Type
	resp.setStatus(200)                      // đặt HTTP status code
	resp.setHeader("X-Custom", "value")     // đặt header tùy chỉnh
	resp.getWriter()                         // lấy PrintWriter để ghi response text
	resp.sendRedirect("/login")              // redirect đến URL khác

- Servlet Lifecycle (vòng đời Servlet):
	1. init()    — gọi 1 lần khi Servlet được load vào container. Dùng để khởi tạo resource.
	2. service() — gọi mỗi lần có request. Tự phân loại sang doGet/doPost/...
	3. destroy() — gọi 1 lần khi container shutdown. Dùng để giải phóng resource.


5.3 - JSP (JavaServer Pages)

- JSP là file HTML nhúng code Java, được Servlet Container biên dịch thành Servlet.
- Mục đích: tách tầng View (HTML) ra khỏi tầng Controller (Servlet).
- File có đuôi .jsp, đặt trong thư mục webapp/.

- Cú pháp JSP cơ bản:
	<%@ page contentType="text/html;charset=UTF-8" %>
	<html>
	<body>
	    <!-- Expression: in giá trị ra HTML -->
	    <p>Xin chào, <%= request.getParameter("name") %></p>

	    <!-- Scriptlet: khối code Java -->
	    <%
	        String name = request.getParameter("name");
	        if (name != null) {
	    %>
	        <p>Hello, <%= name %>!</p>
	    <%
	        }
	    %>

	    <!-- Declaration: khai báo biến/method cấp class -->
	    <%! int count = 0; %>
	</body>
	</html>

- JSP Implicit Objects (có sẵn, không cần khai báo):
	request     -> HttpServletRequest
	response    -> HttpServletResponse
	session     -> HttpSession
	application -> ServletContext
	out         -> JspWriter (PrintWriter)
	pageContext -> PageContext
	config      -> ServletConfig

- Mô hình MVC với Servlet + JSP:
	Browser
	   |
	   v
	Servlet (Controller) -- xử lý logic, lấy dữ liệu
	   |
	   | request.setAttribute("users", userList)
	   | request.getRequestDispatcher("/users.jsp").forward(req, resp)
	   v
	JSP (View) -- chỉ hiển thị dữ liệu, không chứa logic phức tạp
	   |
	   v
	Browser (HTML response)

- Ví dụ Servlet truyền data sang JSP:
	// Trong Servlet
	List<User> users = userService.findAll();
	req.setAttribute("users", users);
	req.getRequestDispatcher("/WEB-INF/views/users.jsp").forward(req, resp);

	// Trong users.jsp
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
	<c:forEach var="user" items="${users}">
	    <p>${user.username} - ${user.age}</p>
	</c:forEach>


5.4 - web.xml và cấu hình

- web.xml nằm trong WEB-INF/, cấu hình Servlet và mapping URL (cách truyền thống trước @WebServlet):
	<?xml version="1.0" encoding="UTF-8"?>
	<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee" version="6.0">

	    <servlet>
	        <servlet-name>HelloServlet</servlet-name>
	        <servlet-class>com.example.HelloServlet</servlet-class>
	    </servlet>

	    <servlet-mapping>
	        <servlet-name>HelloServlet</servlet-name>
	        <url-pattern>/hello</url-pattern>
	    </servlet-mapping>

	    <!-- Session timeout (phút) -->
	    <session-config>
	        <session-timeout>30</session-timeout>
	    </session-config>

	</web-app>

- Cấu trúc dự án web Java chuẩn:
	my-webapp/
	├── pom.xml
	└── src/
	    └── main/
	        ├── java/
	        │   └── com/example/
	        │       ├── servlet/
	        │       └── model/
	        ├── resources/
	        └── webapp/
	            ├── index.jsp
	            ├── WEB-INF/
	            │   ├── web.xml
	            │   └── views/        <- JSP không truy cập trực tiếp từ browser
	            └── static/
	                ├── css/
	                └── js/

 Lưu ý: 	JSP trong WEB-INF/ không truy cập được trực tiếp từ browser (an toàn hơn).   
			Chỉ truy cập được qua forward từ Servlet.							   
			Trong thực tế hiện đại, JSP gần như bị thay bởi REST API + Frontend	   
			(React, Vue). Học Servlet/JSP để hiểu nguyên lý, không phải để dùng thực tế.


5.5 - Filter và Listener

- Filter — chặn request/response trước và sau Servlet (middleware):
	@WebFilter("/*")                       // áp dụng cho mọi request
	public class AuthFilter implements Filter {

	    @Override
	    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
	            throws IOException, ServletException {

	        HttpServletRequest request = (HttpServletRequest) req;
	        String token = request.getHeader("Authorization");

	        if (token == null || !isValid(token)) {
	            ((HttpServletResponse) resp).setStatus(401);
	            return; // chặn, không cho đi tiếp
	        }

	        chain.doFilter(req, resp); // cho request đi tiếp đến Servlet
	    }
	}

- Listener — lắng nghe sự kiện vòng đời của ứng dụng:
	@WebListener
	public class AppListener implements ServletContextListener {
	    @Override
	    public void contextInitialized(ServletContextEvent sce) {
	        System.out.println("App khởi động - init DB connection pool...");
	    }
	    @Override
	    public void contextDestroyed(ServletContextEvent sce) {
	        System.out.println("App shutdown - đóng connection pool...");
	    }
	}

- Thứ tự xử lý request:
	Request -> Filter(s) -> Servlet -> Filter(s) -> Response


5.6 - Tại sao học Servlet/JSP nếu có Spring?

	Khía cạnh            Servlet/JSP thuần              Spring MVC / Spring Boot
	──────────────────────────────────────────────────────────────────────────────
	Cấu hình             Thủ công, nhiều boilerplate      Auto-configuration
	Routing              @WebServlet hoặc web.xml         @GetMapping, @PostMapping
	DI                   Không có                         @Autowired, @Component
	JSON                 Tự parse                         @ResponseBody, Jackson tự động
	Mục đích học         Hiểu nguyên lý HTTP Java web     Dùng thực tế production
	Khi nào dùng         Không dùng thực tế nữa           Chuẩn industry hiện nay

 Lưu ý: 	Servlet/JSP là nền tảng — Spring MVC chạy trên Servlet API.			   
			Hiểu Servlet giúp debug Spring dễ hơn vì biết những gì xảy ra bên dưới.   
			Không cần học JSP sâu — chỉ cần biết luồng request/response là đủ.	   

- Ưu điểm Servlet/JSP:
	+ Nền tảng: hiểu được bản chất HTTP request/response trong Java web.
	+ Nhẹ: không cần framework nặng, chỉ cần Servlet container (Tomcat).
	+ Kiểm soát hoàn toàn: không có magic ẩn của framework, dễ hiểu luồng chạy.
	+ Giúp hiểu sâu Spring MVC, Spring Boot vì chúng đều build trên Servlet API.

- Nhược điểm Servlet:
	+ Boilerplate nhiều: mỗi endpoint cần 1 class riêng, setup thủ công.
	+ Không có Dependency Injection: phải tự tạo và quản lý object.
	+ Xử lý JSON thủ công: không có Jackson tự động, phải parse tay.
	+ Không có routing thông minh: URL mapping cứng, khó làm RESTful.
	+ Gần như không dùng trong dự án thực tế hiện đại.

- Nhược điểm JSP:
	+ Trộn Java và HTML -> khó đọc, khó maintain, khó test.
	+ Không hỗ trợ tốt reactive/async rendering.
	+ Bị thay thế hoàn toàn bởi REST API + Frontend framework (React, Vue, Angular).
	+ Debug khó: JSP được biên dịch thành Servlet trước khi chạy.

- Khi nào dùng Servlet/JSP:
	+ Học để hiểu nền tảng Java web — KHÔNG dùng để build sản phẩm thực tế.
	+ Maintain dự án legacy cũ viết bằng Servlet/JSP.
	+ Khi muốn hiểu tại sao Spring MVC hoạt động như vậy.

- Khi nào KHÔNG dùng (dùng thay thế):
	+ Dự án mới bất kỳ -> Spring Boot + Spring MVC.
	+ Cần render HTML phía server -> Thymeleaf (trong Spring Boot).
	+ API backend -> Spring Boot + REST Controller + JSON.

	Tóm tắt lộ trình học Web Java:
	Servlet/JSP (hiểu nguyên lý)  ->  Spring MVC (framework)  ->  Spring Boot (production)

