 Kiểu dữ liệu(DATA TYPE)
1.1 - Primitive Data Type(kiểu dữ liệu nguyên thủy)
- Là các kiểu dữ liệu cơ bản trong Java, không phải đối tượng và được lưu trữ trực
tiếp trong bộ nhớ Stack.
- Bao gồm:
	 Số nguyên:
		+ byte(8-bit, gtri từ -128 -> 127) tiết kiệm bộ nhớ nhưng pvi lưu trữ nhỏ dễ overflow 
		+ short(16-bit, gtri từ -32.768 -> 32767) cần tiết kiệm bộ nhớ
		+ int(32-bit, gtri từ -2^31 -> 2^31 - 1) cpu tối ưu, hiệu năng tốt, dùng nhiều nhất, java mặc định
		+ long(64-bit, gtri từ -2^63 -> 2^63 - 1) giá trị cực lớn, tính toán khoa học, lượng truy cập, tài chính lớn

	 Số thực:
		+ float(32-bit, độ chính xác đơn)	
		+ double(64-bit, độ chính xác kép) mặc định số thực
			- Khi nào dùng float:
				+ tiết kiệm bộ nhớ, xử lý lượng lớn dữ liệu số thực, số lượng phép tính lớn
				+ không yêu cầu độ chính xác cao, tính toán khoa học
				+ game, đồ họa, xử lý hình ảnh
			- Khi nào dùng double:
				+ yêu cầu độ chính xác cao
				+ tính toán tài chính, khoa học
				+ hiệu năng tốt hơn float
		vd: float f = 3.14f; // chữ 'f' để chỉ định kiểu float
			double d = 3.12341;

	 Boolean:
		+ chỉ nhận 2 giá trị TRUE or FALSE dùng khi điều kiện, trạng thái, logic

	 Ký tự:
		+ char(16-bit, lưu trữ ký tự Unicode)
		Vd: char c = 'A'; // hoặc char c = 65;(mã Ascii) đều in ra A
		+ char có thể tham gia phép toán số học.
		Vd: char c = 'A';
			int n = c + 1; // n = 66

 Lưu ý: 	Nếu 1 số k có hậu tố (ví dụ: 123) thì Java sẽ mặc định coi nó là kiểu int.
			Đối với long, cần thêm hậu tố L or l vào sau. Số thực k có hậu tố đc coi  
			là double, cần thêm f or F cho float.									   

 Lưu ý: 	Không dùng float/double cho tiền tệ vì sai số nhị phân.				   
			Vd: 0.1 + 0.2 != 0.3 (chính xác). Dùng BigDecimal thay thế.			   

1.2 - Non-Primitive Data Type(Kiểu dữ liệu k nguyên thủy)
- Là các đối tượng, được lưu trữ trong Heap và tham chiếu từ Stack.
- Bao gồm:
	+ String: Chuỗi ký tự, bất biến(immutable)
	+ Array: Mảng, tập hợp các phần tử cùng kiểu dữ liệu.
	+ Class: Các lớp do người dùng định nghĩa or thư viện Java.
	+ Interface: Giao diện, định nghĩa các pthuc trừu tượng.
- Đặc điểm:
	+ Khi khai báo mà không khởi tạo, giá trị mặc định là null.
	Ví dụ:
		String str; // null
		int[] arr;  // null
		ClassName obj; // null

- Giá trị mặc định khi khai báo mảng:
	+ Nếu mảng được khai báo nhưng chưa gán giá trị, các ptu sẽ có giá trị mặc định:
		+ Số nguyên(byte, short, int, long): 0
		+ Số thực(float, double): 0.0
		+ boolean: false
		+ char: '' (ký tự rỗng)
		Ví dụ:
			int[] arr = new int[4]; // [0, 0, 0, 0]
			boolean[] booArr = new boolean[4]; // [false, false, false, false]

1.3 - Casting (Ép kiểu)
- Là quá trình chuyển đổi giữa các kiểu dữ liệu.
	+ Implicit Casting(ép kiểu ngầm):
		+ Xảy ra khi chuyển từ kiểu nhỏ hơn sang kiểu lớn hơn(không mất dữ liệu)
		+ Ví dụ: byte -> short -> int -> long -> float -> double.
				chỉ dùng đc cho ép từ kiểu dữ liệu bé -> kiểu dữ liệu lớn hơn.
		+ vd: 	int i = 5;
				long l = i; // Ép kiểu ngầm.

	+ Explicit Casting(Ép kiểu tường minh):
		+ Chuyển từ kiểu lớn hơn -> nhỏ hơn, có thể mất dữ liệu.
		+ Cú pháp: (kiểu dữ liệu) giá_trị.
		+ ví dụ:	double d = 3.14;
					int i = (int) d; // i = 3

 Lưu ý: 	Khi thực hiện phép toán giữa 'byte' và 'short', kết quả tự động chuyển  
			thành int.																  
	Ví dụ:	byte b1 = 10, b2 = 20;
			int result = b1 + b2; // phải dùng int để lưu kết quả

1.4 - Array
- Là tập hợp các phần tử có cùng kiểu dữ liệu, được truy cập qua chỉ số(bắt đầu từ 0).
	+ Khai báo và khởi tạo:
		int[] arr = new int[4]; // Mảng 4 phần tử, gtri mặc định là 0
		int[] ar2 = {1, 2, 3, 4}; // Khởi tạo trực tiếp
	+ Truy cập phần tử:
		arr[0] = 10; // Gán giá trị
		System.out.println(arr[0]); // Lấy giá trị
	+ Đặc điểm:
		+ Kích thước mảng cố định sau khi khởi tạo.
		+ Nếu nhập vào chỉ số vượt giới hạn thì sẽ có tbao ArrayIndexOutOfBoundsException.

- Mảng 2 chiều(2D Array):
	+ Khai báo:
		int[][] arr2D = new int[3][4]; // 3 hàng, 4 cột, gtri mặc định là 0
		int[][] arr2D = {{1,2},{3,4},{5,6}}; // Khởi tạo trực tiếp
	+ Truy cập:
		arr2D[0][1] = 10; // hàng 0, cột 1

1.5 - Switch Case
- Được sử dụng để thực thi các nhánh dựa trên giá trị của biến.
- Các kiểu dữ liệu hỗ trợ gồm: int, byte, short, char, String, enum.
- Cú pháp:
	switch(bien) {
		case giatri1:
			// code
			break;
		case giatri2:
			// code
			break;
		default:
			// code khi k khớp
	}

 Lưu ý: 	Cần mỗi case cần có 'break' để thoát khỏi mỗi nhánh, nếu k sẽ thực thi tiếp 
			các nhánh sau (fall-through). "default" xử lý các trường hợp k khớp.		   

- Switch từ Java 14+ hỗ trợ arrow syntax(gọn hơn, k cần break):
	switch(bien) {
		case giatri1 -> // code;
		case giatri2 -> // code;
		default      -> // code;
	}


2. Class & Constructor
2.1 Class
- Class là bản thiết kế để tạo ra các đối tượng. Một Class bao gồm các thuộc tính (biến instance)
và phương thức.
+ Khai báo:
	class MyClass{
		int x; // Biến instance
		void display(){
			System.out.println("x = " + x);
		}
	}
+ Tạo object từ class:
	MyClass obj = new MyClass(); // Gọi constructor mặc định
	MyClass obj2 = new MyClass(5); // Gọi constructor có tham số

2.2 Constructor
- Là phương thức đặc biệt dùng để khởi tạo đối tượng.
- Đặc điểm:
	+ Tên trùng với tên lớp.
	+ Không có kiểu dữ liệu trả về (kể cả hàm void)
	+ Có thể có tham số hoặc không.
	+ Constructor không tham số:
			class MyClass{
				int x;
				MyClass(){
					x = 10; // Giá trị mặc định
				}
			}

	+ Constructor có tham số:
			class MyClass{
				int x;
				MyClass(int value){
					x = value;
				}
			}

- Từ khóa this:
	+ Dùng để phân biệt biến instance và tham số cùng tên.
	+ Ví dụ:
		class MyClass{
			int x;
			MyClass(int x){
				this.x = x; // this.x là biến instance, x là tham số
			}
		}
	+ this() dùng để gọi constructor khác trong cùng class(constructor chaining).
	+ Ví dụ:
		class MyClass{
			int x, y;
			MyClass(){
				this(0, 0); // Gọi constructor có 2 tham số
			}
			MyClass(int x, int y){
				this.x = x;
				this.y = y;
			}
		}

Lưu ý:
	+ Nếu không định nghĩa Constructor, Java tự động cung cấp 1 Constructor mặc định
		không tham số.
	+ Constructor có thể bị overload(định nghĩa nhiều Constructor với danh sách tham số khác nhau).
	+ this() phải là dòng đầu tiên trong constructor(giống super()).
	+ Không thể gọi cả this() và super() trong cùng 1 constructor.

2.3 - Scope
- Các loại biến trong Java có phạm vi và giá trị mặc định khác nhau:
+ Local Variable(biến cục bộ):
	+ Được khai báo trong phương thức, constructor hoặc khối lệnh.
	+ Scope: Chỉ tồn tại trong khối mã chứa nó.
	+ Default Value: không có giá trị mặc định, phải khởi tạo trc khi sử dụng.
	Ví dụ: 	void method(){
				int x = 10; // Biến cục bộ
				System.out.println(x);
			} // x bị hủy khi thoát khỏi method

+ Parameter(tham số):
	+ Là biến cục bộ trong Method, được truyền giá trị khi gọi.
	+ Scope: Trong Method được gọi.
	+ Default Value: Không có, phải được truyền giá trị khi gọi pthuc.
	Ví dụ:
	void setValue(int param){
		System.out.println(param); // param chỉ tồn tại trong setValue
	}

+ Instance Variable(biến Instance):
	+ Được khai báo trong class, nhưng ngoài Method.
	+ Scope: Toàn bộ đối tượng của lớp.
	+ Default Value: Tùy kiểu dữ liệu(0, 0.0, false, null cho tham chiếu)
	Ví dụ:
	class MyClass{
		int x; // Biến instance, mặc định = 0
	}

+ Class/Static Variable (Biến tĩnh):
	+ Được khai báo với từ khóa static.
	+ Scope: Thuộc về lớp, chia sẻ giữa tất cả các đối tượng của lớp.
	+ Default Value: Giống biến instance.
	+ Dùng khi: đếm số object(counter), hằng số dùng chung, cache toàn cục.
	Ví dụ:
	class MyClass{
		static int count = 0; // biến tĩnh, tất cả object cùng dùng chung
	}

 Lưu ý: Biến CỤC BỘ   KHÔNG  có GIÁ TRỊ mặc định, phải khởi tạo trước khi
		  sử dụng, nếu không sẽ gây lỗi biên dịch.
 		  Static method KHÔNG dùng được this và instance variable.


3. Autoboxing và Unboxing
3.1 - Autoboxing
- Là quá trình tự động chuyển đổi từ kiểu nguyên thủy sang lớp bao bọc (wrapper class).
Ví dụ: int -> Integer
	vdu: int i = 10;
		 Integer obj = i; // Autoboxing

3.2 - Unboxing
- Là quá trình ngược lại, chuyển từ wrapper class sang kiểu nguyên thủy.
Ví dụ:
	Integer obj = 10;
	int i = obj; // Unboxing

- Bảng wrapper class tương ứng:
	+ int     -  Integer
	+ double  -  Double
	+ float   -  Float
	+ long    -  Long
	+ byte    -  Byte
	+ short   -  Short
	+ char    -  Character
	+ boolean -  Boolean

- Khi nào dùng wrapper class:
	+ Collection chỉ chấp nhận object: List<Integer>, Map<String, Double>...
	+ Khi giá trị có thể là null(DB nullable column).
	+ Dùng utility method: Integer.parseInt(), Integer.MAX_VALUE...

Lưu ý: Chỉ chuyển đổi giữa kiểu nguyên thủy và wrapper
		tương ứng (int <-> Integer, double <-> Double, ....)
		Nếu wrapper class là null, unboxing sẽ gây ra NullPointerException.
	ví dụ: Integer obj = null;
		   int i = obj; // Lỗi NullPointerException

		Integer cache: Java cache các giá trị Integer từ -128 -> 127.
		Trong range này, == trả về true. Ngoài range, == trả về false
		dù giá trị bằng nhau. Luôn dùng .equals() khi so sánh Integer.
	Ví dụ:
		Integer a = 127;
		Integer b = 127;
		System.out.println(a == b); // true (cache)

		Integer c = 128;
		Integer d = 128;
		System.out.println(c == d); // false (ngoài cache!)
		System.out.println(c.equals(d)); // true (luôn dùng cái này)


4. Heap và Stack
4.1 - Heap
	+ Độ lớn: Lớn hơn Stack, phụ thuộc vào bộ nhớ khả dụng.
	+ Tốc độ truy cập: Chậm hơn Stack do phải quản lý bộ nhớ động.
	+ Lưu trữ: Các đối tượng (instance của lớp, mảng, String, ...)
			   Trong Heap có String Pool để lưu các chuỗi bất biến.
	+ Exception: OutOfMemoryError nếu Heap đầy.
	+ Cơ chế giải phóng: Bộ thu gom rác (Garbage Collector - GC)
						tự động giải phóng bộ nhớ không còn được
						tham chiếu.

4.2. Stack
	+ Độ lớn: Nhỏ hơn Heap, giới hạn bởi kích thước stack của JVM.
	+ Tốc độ truy cập: Nhanh hơn Heap do cơ chế LIFO (Last In, First Out).
	+ Lưu trữ: Biến cục bộ, tham chiếu đến đối tượng trong Heap,
			   thông tin về luồng gọi phương thức.
	+ Exception: StackOverflowError nếu Stack đầy (thường do đệ quy sâu).
	+ Cơ chế hoạt động: LIFO, các biến được đẩy vào và lấy ra theo thứ tự ngược lại.
	+ Tăng Stack size: dùng JVM flag -Xss (vd: -Xss2m)
	Ví dụ:
		class Test{
			int x = 10; // x lưu trong Heap (instance variable)
			void method(){
				int y = 20; // y lưu trong Stack (local variable)
			}
		}

 Lưu ý:
	+ String Pool nằm trong Heap
	+ String.intern() có thể đưa String từ Heap vào String Pool để tái sử dụng.


5. FINAL
5.1 - Final Variable
- Biến final chỉ được gán giá trị một lần, không thể thay đổi sau đó.
Ví dụ:
	final int MAX = 100;
	MAX = 200; // lỗi biên dịch

- Blank final variable: khai báo final nhưng chưa gán, phải gán trong constructor.
	Ví dụ:
		class MyClass{
			final int x; // blank final
			MyClass(int x){
				this.x = x; // phải gán ở đây
			}
		}

- Kết hợp static final để tạo hằng số dùng chung:
	static final int MAX_SIZE = 100;

5.2 - Final class
- Lớp final không thể được kế thừa.
- Vd các class final trong Java: String, Integer, Math.
Ví dụ:
	final class MyClass{
		// Không thể có lớp con
	}

5.3 - Final method
- Phương thức final không thể bị override trong lớp con.
Ví dụ:
	class Parent{
		final void show(){
			System.out.println("Phương thức final");
		}
	}

5.4 - Final parameter
- Tham số final k thể bị gán lại trong body của method.
Ví dụ:
	void method(final int x){
		x = 10; // lỗi biên dịch
	}

 Lưu ý: final KHÔNG làm object immutable!					
		  Chỉ không thể gán lại reference, nội dung object	
		  bên trong vẫn có thể thay đổi.					
	Ví dụ:
		final List<String> list = new ArrayList<>();
		list.add("item"); // hợp lệ, nội dung thay đổi được
		list = new ArrayList<>(); // lỗi biên dịch, không gán lại đc


6. STRING
6.1. Khởi tạo String
- Literal: Lưu trong String Pool, tái sử dụng nếu trùng giá trị.
	String s1 = "Hello";
	String s2 = "Hello"; // s1 và s2 trỏ cùng một đối tượng trong String Pool

- new: tạo đối tượng mới trong Heap, không thuộc String Pool.
	String s3 = new String("Hello"); // tạo đối tượng mới

- So sánh:
	+ == so sánh tham chiếu(địa chỉ bộ nhớ)
	+ equals() so sánh giá trị.
	Ví dụ:
		String s1 = "Hello";
		String s2 = new String("Hello");
		System.out.println(s1 == s2); // false
		System.out.println(s1.equals(s2)); // true

6.2. Immutable (Bất biến)
- String là bất biến, không thể thay đổi nội dung sau khi tạo.
- Mọi thao tác như concat(), replace() tạo ra String mới.
- Ưu điểm: thread-safe tự nhiên, an toàn khi dùng làm key trong HashMap.

6.3. Các method String thường dùng:
	+ length()             // độ dài chuỗi
	+ charAt(i)            // lấy ký tự tại vị trí i
	+ substring(a, b)      // cắt chuỗi từ a đến b(k bao gồm b)
	+ contains("str")      // kiểm tra có chứa chuỗi con k
	+ startsWith("str")    // kiểm tra bắt đầu bằng
	+ endsWith("str")      // kiểm tra kết thúc bằng
	+ indexOf("str")       // vị trí xuất hiện đầu tiên, -1 nếu k có
	+ replace("a", "b")    // thay thế
	+ split(",")           // tách chuỗi thành mảng
	+ trim()               // xóa khoảng trắng 2 đầu
	+ strip()              // giống trim() nhưng hỗ trợ Unicode(Java 11+)
	+ toUpperCase()        // chuyển hoa
	+ toLowerCase()        // chuyển thường
	+ toCharArray()        // chuyển sang mảng char

6.4. StringBuilder(thường được dùng hơn) và StringBuffer
- StringBuilder: Mutable, không thread-safe, hiệu suất cao hơn.
- StringBuffer: Mutable, thread-safe, chậm hơn StringBuilder.
Ví dụ:
	StringBuilder sb = new StringBuilder("Hello");
	sb.append(" World"); // Thay đổi trực tiếp
	System.out.println(sb); // Hello World

- Dùng khi:
	+ String: chuỗi không thay đổi, key trong Map, so sánh, hiển thị.
	+ StringBuilder: build chuỗi trong vòng lặp(single-thread). Ưu tiên hơn String + trong loop.
	+ StringBuffer: khi nhiều thread cùng build 1 chuỗi.

 Lưu ý: Compiler tự chuyển String + String thành StringBuilder trong 1 biểu thức đơn. 
		  Nhưng trong vòng lặp, mỗi lần lặp tạo StringBuilder mới -> tự dùng StringBuilder.

6.5. Khi nào dùng + và khi nào không dùng + với String
- Dùng + được (tối ưu bởi compiler):
	+ Nối chuỗi trong 1 biểu thức đơn (không có vòng lặp).
	+ Compiler tự chuyển thành StringBuilder.append() khi biên dịch -> không tốn thêm bộ nhớ.
	  Ví dụ:
		String s = "Hello" + " " + "World";        // compiler tối ưu thành 1 StringBuilder
		String msg = "Tên: " + name + ", tuổi: " + age; // 1 dòng, OK

- KHÔNG dùng + (tự dùng StringBuilder):
	+ Nối chuỗi trong vòng lặp (for, while, do-while).
	+ Mỗi lần lặp: Java tạo StringBuilder mới -> append -> toString() -> String mới.
	+ Với N lần lặp -> N object String trung gian bị tạo rồi bị GC -> tốn Heap, chậm.
	  Ví dụ BAD (tốn bộ nhớ):
		String result = "";
		for (int i = 0; i < 10000; i++) {
			result += i; // tương đương: result = new StringBuilder(result).append(i).toString()
		}           // -> mỗi vòng tạo 1 StringBuilder mới + 1 String mới -> N object rác

	  Ví dụ GOOD (tối ưu):
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 10000; i++) {
			sb.append(i); // 1 buffer duy nhất, thay đổi trực tiếp, không tạo object rác
		}
		String result = sb.toString(); // chỉ tạo 1 String cuối cùng

- Ưu / Nhược điểm:
	                        String +            StringBuilder
	Cú pháp                 Ngắn, tự nhiên      Verbose hơn (append, toString)
	Hiệu năng (1 dòng)      Tốt (compiler tối ưu)   Không cần thiết
	Hiệu năng (trong loop)  Tệ (tạo object rác)     Tốt (1 buffer duy nhất)
	Bộ nhớ Heap             Tốn (N String trung gian)   Tiết kiệm
	Thread-safe             Có (String immutable)    Không
	Khả năng đọc code       Cao                 Trung bình

- Dùng khi:
	Tình huống                              - Dùng
	Nối chuỗi cố định, 1 biểu thức          - String +
	Nối trong for / while / do-while        - StringBuilder
	Build chuỗi qua nhiều bước logic        - StringBuilder
	Nối từ Stream / Collection              - Collectors.joining()
	Multi-thread cùng build 1 chuỗi         - StringBuffer

 **: 	Quy tắc nhớ nhanh: thấy + bên trong {} của loop -> đổi sang StringBuilder ngay.
			StringBuilder.append() có thể chain liên tiếp vì trả về chính nó:			   
			sb.append("A").append("B").append("C"); // gọn, đúng						   
			Compiler chỉ tối ưu khi toàn bộ biểu thức thấy được tại compile time,		   
			không tối ưu được runtime loop.

7. Toán tử (Operator)
7.1. Toán tử số học
- Các toán tử cơ bản: +, -, , /, %

7.2. Toán tử so sánh
- ==, !=, <, >, <=, >=
- Trả về boolean(true/false)
- Dùng == cho primitive, dùng equals() cho object.

7.3. Toán tử logic
- && (AND): cả 2 vế đều true thì true.
- || (OR): 1 trong 2 vế true thì true.
- !  (NOT): đảo ngược.

7.4. Toán tử equals
- Dùng để so sánh giá trị của hai đối tượng.

7.5. Toán tử instanceof
- Kiểm tra một object có phải instance của class/interface nào đó k.
- Nên dùng trước khi ép kiểu để tránh ClassCastException.
	Ví dụ:
		Animal a = new Dog();
		if(a instanceof Dog) {
			Dog d = (Dog) a; // an toàn
		}

8. Access Modifier (Phạm vi truy cập)
	+ private: Chỉ truy cập trong cùng Class.
	+ default (package-private): Truy cập trong cùng package nếu không chỉ định modifier.
	+ protected: Truy cập trong cùng package và các lớp con (kể cả khác package).
	+ public: Truy cập từ mọi nơi.

- So sánh default và protected:
	+ default: Không cho phép truy cập từ package khác, kể cả lớp con.
	+ protected: Cho phép lớp con ở package khác truy cập thông qua kế thừa,
				 nhưng không cho phép truy cập trực tiếp.

	Ví dụ:
		class MyClass {
			private int privateVar = 1;
			int defaultVar = 2; // default
			protected int protectedVar = 3;
			public int publicVar = 4;
		}

- Khi nào dùng gì:
	+ private: mặc định cho tất cả field(encapsulation). Expose qua getter/setter nếu cần.
	+ default: utility class nội bộ trong package.
	+ protected: khi muốn subclass có thể access nhưng k muốn public hoàn toàn.
	+ public: API của class/method mà bên ngoài cần dùng.
	=> Nguyên tắc: càng ít public càng tốt (principle of least privilege).

 Lưu ý: Nếu không khai báo access modifier, mặc định là default.	
		  private không cho phép kế thừa từ package khác.				


9. Kế thừa (Inheritance)
9.1 - Khái niệm
- Kế thừa cho phép lớp con (subclass) thừa hưởng các thuộc tính và
  phương thức của lớp cha (superclass) thông qua từ khóa extends.

- Không kế thừa được:
	+ Thuộc tính hoặc phương thức private.
	+ Lớp hoặc phương thức final.

 Lưu ý: Java KHÔNG hỗ trợ multiple inheritance với class	
		  (1 class chỉ extends được 1 class).				
		  Muốn multiple inheritance -> dùng interface.		

9.2 - Ưu điểm
- Tái sử dụng mã.
- Dễ bảo trì và mở rộng.
- Hỗ trợ tính đa hình (polymorphism).

9.3 - Nhược điểm
- Phụ thuộc chặt chẽ giữa lớp cha và lớp con(tight coupling).
- Có thể làm phức tạp mã nguồn nếu lạm dụng.
- Khó thay đổi lớp cha sau khi nhiều lớp con đã kế thừa.

9.4. Phân loại
- Kế thừa đa cấp: A -> B -> C (C kế thừa B, B kế thừa A).
- Kế thừa nhiều lớp con từ một lớp cha: Nhiều lớp con kế thừa từ cùng một lớp cha.
- Has-a (Kế thừa gián tiếp): Một lớp chứa đối tượng của lớp khác (composition).
 Ví dụ:
		class Engine {
    		void start() {}
		}
		class Car {
			Engine engine; // Has-a
		}

- Is-a (Kế thừa trực tiếp): Lớp con là một dạng của lớp cha.
Ví dụ:
		class Animal {}
		class Dog extends Animal {} // Is-a

 Lưu ý: Ưu tiên composition(Has-a) hơn inheritance(Is-a) khi có thể.
		  Inheritance tạo tight coupling, khó thay đổi về sau.		   

9.5. Từ khóa super
- Trỏ đến lớp cha.
- Dùng để:
	+ Gọi constructor của lớp cha (super() hoặc super(tham_số)).
	+ Truy cập thuộc tính hoặc phương thức của lớp cha.
Ví dụ:
		class Parent {
			int x = 10;
		}
		class Child extends Parent {
			Child() {
				super(); // Gọi constructor của Parent
				System.out.println(super.x); // Truy cập x của Parent
			}
		}

 Lưu ý: super() phải là dòng đầu tiên trong constructor của lớp con.	

9.6. Method Overriding (@Override)
- Lớp con định nghĩa lại method đã có ở lớp cha với cùng tên, tham số, kiểu trả về.
- Dùng annotation @Override để compiler kiểm tra(nếu sai tên/tham số sẽ báo lỗi ngay).
Ví dụ:
		class Animal {
			void sound() {
				System.out.println("...");
			}
		}
		class Dog extends Animal {
			@Override
			void sound() {
				System.out.println("Woof"); // ghi đè
			}
		}

9.7. Polymorphism (Đa hình)
- Một object có thể được tham chiếu bởi kiểu cha.
- Method được gọi sẽ là method của class thực tế(runtime), không phải class khai báo.
Ví dụ:
		Animal a = new Dog(); // a kiểu Animal nhưng thực tế là Dog
		a.sound(); // in ra "Woof" (method của Dog)

- Ứng dụng: truyền object vào method nhận kiểu cha -> linh hoạt, k cần biết kiểu con cụ thể.

9.8. Object class
- Là lớp cha gốc của tất cả class trong Java(kể cả class tự định nghĩa).
- Các method kế thừa từ Object thường gặp:
	+ toString(): trả về String đại diện cho object. Nên override để in thông tin.
	+ equals(): so sánh 2 object. Nên override để so sánh theo logic của class.
	+ hashCode(): trả về hash code. Khi override equals() phải override cả hashCode().
	Ví dụ:
		class MyClass {
			int x;
			@Override
			public String toString(){
				return "MyClass{x=" + x + "}";
			}
			@Override
			public boolean equals(Object o){
				if(this == o) return true;
				if(!(o instanceof MyClass)) return false;
				MyClass m = (MyClass) o;
				return this.x == m.x;
			}
		}
Collection
10. LIST
- Định nghĩa: List là một tập hợp có thứ tự, cho phép các phần tử trùng lặp và duy trì thứ tự chèn.
- Đặc điểm chính:
	+ Các phần tử có thể được truy cập bằng chỉ số(index).
	+ Hỗ trợ phần tử trùng lặp.
	+ Duy trì thứ tự chèn.
- Cách triển khai:
	ArrayList:
		+ Được xây dựng dựa trên mảng có thể thay đổi kích thước.
		+ Khi mảng đầy, một mảng mới được tạo với kích thước gấp 1.5 lần,
		và các phần tử được sao chép sang.
		+ Nhanh cho truy cập ngẫu nhiên (O(1)) nhưng chậm cho việc chèn/xóa ở giữa (O(n)).
		+ Ví dụ:
			List<String> arrayList = new ArrayList<>();
			arrayList.add("A");
			arrayList.add("B");
			System.out.println(arrayList); // [A, B]
		+ Ưu điểm: truy cập nhanh, ít tốn bộ nhớ hơn LinkedList.
		+ Nhược điểm: chèn/xóa ở giữa chậm do phải dịch phần tử.
		+ Khi nào dùng: khi cần truy cập phần tử theo index nhiều,
		  ít chèn/xóa ở giữa. Đây là lựa chọn mặc định.

	 LinkedList:
		+ Được xây dựng dựa trên danh sách liên kết đôi(doubly linked list).
		+ Triển khai các giao diện List, Queue, và Deque.
		+ Nhanh cho việc chèn/xóa ở đầu/cuối (O(1)) nhưng chậm cho truy cập ngẫu nhiên (O(n)).
		+ Tốn bộ nhớ hơn ArrayList vì mỗi node lưu thêm 2 con trỏ(prev, next).
		+ Ví dụ:
			List<String> linkedList = new LinkedList<>();
			linkedList.add("A");
			linkedList.add("B");
			System.out.println(linkedList); // [A, B]
		+ Ưu điểm: chèn/xóa đầu/cuối O(1), triển khai được Queue và Deque.
		+ Nhược điểm: truy cập theo index chậm O(n), tốn RAM hơn.
		+ Khi nào dùng: khi cần thao tác chèn/xóa nhiều ở đầu hoặc cuối,
		  hoặc cần dùng như Queue/Stack/Deque.

	 Iterator:
		+ Dùng để duyệt và xóa phần tử an toàn trong khi đang duyệt.
		+ Sử dụng vòng lặp for hoặc foreach để xóa có thể
			gây ra 'ConcurrentModificationException'.
		+ Ví dụ:
			List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
			Iterator<String> iterator = list.iterator();
			while (iterator.hasNext()) {
				if (iterator.next().equals("B")) {
					iterator.remove(); // an toàn khi xóa trong khi duyệt
				}
			}
			System.out.println(list); // [A, C]
		+ Khi nào dùng: khi cần xóa phần tử trong lúc duyệt list.
		  Không cần dùng nếu chỉ đọc -> dùng for-each cho gọn.

	 Collection vs Collections:
		+ 'Collection': Một giao diện(interface) đại diện cho một nhóm đối tượng
		(ví dụ: List, Set, Queue).
		+ 'Collections': Một lớp tiện ích(utility class) với các phương thức tĩnh để
		thao tác với tập hợp (ví dụ: Collections.sort(), Collections.shuffle()).
		+ Ví dụ:
			List<String> list = new ArrayList<>(Arrays.asList("B", "A", "C"));
			Collections.sort(list);
			System.out.println(list); // [A, B, C]

	 Các method List thường dùng:
		+ add(e)           // thêm phần tử vào cuối
		+ add(i, e)        // chèn phần tử tại vị trí i
		+ get(i)           // lấy phần tử tại vị trí i
		+ set(i, e)        // thay thế phần tử tại vị trí i
		+ remove(i)        // xóa phần tử tại vị trí i
		+ remove(obj)      // xóa phần tử đầu tiên bằng obj
		+ size()           // số phần tử
		+ contains(obj)    // kiểm tra có chứa không
		+ indexOf(obj)     // vị trí đầu tiên của obj, -1 nếu không có
		+ subList(a, b)    // trả về list con từ a đến b(k bao gồm b)
		+ Collections.sort(list)         // sắp xếp tăng dần
		+ Collections.reverse(list)      // đảo ngược
		+ Collections.shuffle(list)      // xáo trộn ngẫu nhiên

 Lưu ý: List.of() tạo list bất biến(immutable) từ Java 9+.			
		  List.of("A","B") -> không thể add/remove sau khi tạo.		
		  Dùng new ArrayList<>(List.of(...)) nếu cần list có thể sửa.	


11. SET
- Định nghĩa: Set là một tập hợp không cho phép các phần tử trùng lặp.
- Đặc điểm chính:
	+ Không có phần tử trùng lặp (dựa trên equals() và hashCode()).
	+ Không đảm bảo thứ tự (trừ một số triển khai cụ thể).
	+ Không truy cập được bằng index(khác List).
- Các triển khai:
	HashSet:
		+ Sử dụng bảng băm(HashMap bên trong) để lưu trữ.
		+ Không duy trì thứ tự chèn.
		+ Cho phép một phần tử null.
		+ Độ phức tạp thời gian trung bình O(1) cho thêm, xóa, và kiểm tra chứa.
		+ Ví dụ:
			Set<String> hashSet = new HashSet<>();
			hashSet.add("A");
			hashSet.add("A"); // Trùng lặp, bị bỏ qua
			System.out.println(hashSet); // [A]
		+ Ưu điểm: nhanh nhất trong các Set, O(1) cho add/remove/contains.
		+ Nhược điểm: không có thứ tự, không dùng index được.
		+ Khi nào dùng: khi chỉ cần kiểm tra tồn tại và loại trùng lặp,
		  không quan tâm thứ tự. Đây là lựa chọn mặc định cho Set.

	LinkedHashSet:
		+ Duy trì thứ tự chèn bằng cách dùng danh sách liên kết + bảng băm.
		+ Chậm hơn HashSet một chút do phải duy trì thứ tự.
		+ Cho phép một phần tử null.
		+ Ví dụ:
			Set<String> linkedHashSet = new LinkedHashSet<>();
			linkedHashSet.add("B");
			linkedHashSet.add("A");
			System.out.println(linkedHashSet); // [B, A]
		+ Ưu điểm: vừa không trùng lặp, vừa giữ thứ tự chèn.
		+ Nhược điểm: chậm hơn HashSet, tốn bộ nhớ hơn.
		+ Khi nào dùng: khi cần loại trùng lặp nhưng vẫn giữ thứ tự chèn
		  (vd: lịch sử truy cập, danh sách unique có thứ tự).

	TreeSet:
		+ Sắp xếp các phần tử theo thứ tự tự nhiên hoặc Comparator tùy chỉnh.
		+ Không cho phép phần tử null(sẽ ném NullPointerException).
		+ Sử dụng cây Red-Black, độ phức tạp O(log n) cho thêm, xóa, và kiểm tra chứa.
		+ Có thêm các method đặc biệt: first(), last(), headSet(), tailSet(), subSet().
		+ Ví dụ:
			Set<String> treeSet = new TreeSet<>();
			treeSet.add("B");
			treeSet.add("A");
			System.out.println(treeSet); // [A, B]
		+ Ưu điểm: tự động sắp xếp, hỗ trợ range query.
		+ Nhược điểm: chậm hơn HashSet(O(log n) vs O(1)), không cho null.
		+ Khi nào dùng: khi cần set đã được sắp xếp, hoặc cần duyệt
		  theo thứ tự, hoặc cần truy vấn phần tử nhỏ nhất/lớn nhất.

- Cơ chế băm(Hashing):
	+ Bước 1: Gọi hashCode() để xác định vị trí trong bucket.
		+ Ghi đè hashCode() để đảm bảo các đối tượng có dữ liệu giống nhau
		có cùng mã băm.
	+ Bước 2: Nếu nhiều đối tượng ánh xạ vào cùng bucket(hash collision),
			dùng equals() để kiểm tra trùng lặp.
		+ Nếu equals() trả về true -> phần tử không được thêm.
		+ Nếu equals() trả về false -> phần tử được thêm vào cùng bucket(chaining).
	+ Ví dụ:
		class Person {
			String name;
			Person(String name) {
				this.name = name;
			}
			@Override
			public int hashCode() {
				return name.hashCode();
			}
			@Override
			public boolean equals(Object obj) {
				if (obj instanceof Person) {
					return name.equals(((Person) obj).name);
				}
				return false;
			}
		}
		Set<Person> set = new HashSet<>();
		set.add(new Person("Alice"));
		set.add(new Person("Alice")); // Trùng lặp, bị bỏ qua
		System.out.println(set.size()); // 1

 Lưu ý: Khi override equals() thì BẮT BUỘC phải override hashCode().	
		  Nếu không, 2 object "bằng nhau" có thể có hashCode khác nhau	
		  -> HashSet/HashMap hoạt động sai.							


12. MAP
- Định nghĩa: Map lưu trữ các cặp key-value, trong đó các key là duy nhất.
- Đặc điểm chính:
	+ Key là duy nhất; value có thể trùng lặp.
	+ Mỗi key ánh xạ đến đúng một value.
	+ Key hoạt động như Set(dựa trên equals() và hashCode()).
- Các triển khai:
	+ HashMap:
		+ Sử dụng bảng băm.
		+ Không duy trì thứ tự chèn.
		+ Cho phép một key null và nhiều value null.
		+ Độ phức tạp trung bình O(1) cho put/get/remove.
		+ Ví dụ:
			Map<Integer, String> hashMap = new HashMap<>();
			hashMap.put(1, "A");
			hashMap.put(2, "B");
			System.out.println(hashMap); // {1=A, 2=B}
		+ Ưu điểm: nhanh nhất, O(1) cho hầu hết thao tác.
		+ Nhược điểm: không có thứ tự.
		+ Khi nào dùng: khi cần tra cứu nhanh theo key, không quan tâm thứ tự.
		  Đây là lựa chọn mặc định cho Map.

	+ LinkedHashMap:
		+ Duy trì thứ tự chèn(hoặc thứ tự truy cập nếu cấu hình accessOrder=true).
		+ Chậm hơn HashMap một chút.
		+ Ví dụ:
			Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
			linkedHashMap.put(2, "B");
			linkedHashMap.put(1, "A");
			System.out.println(linkedHashMap); // {2=B, 1=A}
		+ Ưu điểm: giữ thứ tự chèn, có thể dùng làm LRU Cache.
		+ Nhược điểm: tốn bộ nhớ hơn HashMap.
		+ Khi nào dùng: khi cần duyệt Map theo thứ tự chèn,
		  hoặc cần implement LRU cache.

	+ TreeMap:
		+ Sắp xếp các key theo thứ tự tự nhiên hoặc Comparator tùy chỉnh.
		+ Không cho phép key null.
		+ Độ phức tạp O(log n) cho put/get/remove.
		+ Có thêm các method: firstKey(), lastKey(), headMap(), tailMap(), subMap().
		+ Ví dụ:
			Map<Integer, String> treeMap = new TreeMap<>();
			treeMap.put(2, "B");
			treeMap.put(1, "A");
			System.out.println(treeMap); // {1=A, 2=B}
		+ Ưu điểm: key tự động sắp xếp, hỗ trợ range query.
		+ Nhược điểm: chậm hơn HashMap, không cho null key.
		+ Khi nào dùng: khi cần duyệt Map theo thứ tự key,
		  hoặc cần truy vấn key nhỏ nhất/lớn nhất.

- Duyệt Map:
	+ Sử dụng entrySet()(khuyên dùng, lấy cả key lẫn value 1 lần):
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "A");
		map.put(2, "B");
		for (Map.Entry<Integer, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

	+ Sử dụng keySet() hoặc values():
		for (Integer key : map.keySet()) {
			System.out.println(key + ": " + map.get(key));
		}
		for (String value : map.values()) {
			System.out.println(value);
		}

- Các method Map thường dùng:
	+ put(k, v)              // thêm hoặc cập nhật
	+ get(k)                 // lấy value theo key, null nếu k có
	+ getOrDefault(k, def)   // lấy value, trả về def nếu k có key
	+ containsKey(k)         // kiểm tra key tồn tại
	+ containsValue(v)       // kiểm tra value tồn tại
	+ remove(k)              // xóa theo key
	+ size()                 // số cặp key-value
	+ putIfAbsent(k, v)      // chỉ put nếu key chưa tồn tại
	+ merge(k, v, fn)        // hợp nhất value, thường dùng để đếm

 Lưu ý: Map.of() tạo map bất biến từ Java 9+.						
		  Khi dùng object tự định nghĩa làm key HashMap/HashSet,		
		  phải override đúng cả equals() và hashCode().				


13. QUEUE và DEQUE
- Queue(hàng đợi):
	+ Hoạt động theo cơ chế FIFO(First In, First Out).
	+ Triển khai thường dùng: LinkedList, ArrayDeque, PriorityQueue.
	+ Các method:
		+ offer(e)   // thêm vào cuối, trả về false nếu đầy(k ném exception)
		+ poll()     // lấy và xóa đầu, trả về null nếu rỗng
		+ peek()     // xem đầu mà k xóa, null nếu rỗng
		+ add(e)     // như offer nhưng ném exception nếu đầy
		+ remove()   // như poll nhưng ném exception nếu rỗng
	+ Ví dụ:
		Queue<String> queue = new LinkedList<>();
		queue.offer("A");
		queue.offer("B");
		System.out.println(queue.poll()); // A (FIFO)

- PriorityQueue:
	+ Queue nhưng phần tử được lấy ra theo thứ tự ưu tiên(nhỏ nhất trước, mặc định).
	+ Không cho phép phần tử null.
	+ Ví dụ:
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.offer(3);
		pq.offer(1);
		pq.offer(2);
		System.out.println(pq.poll()); // 1 (nhỏ nhất trước)
	+ Dùng Comparator để đảo thứ tự(lớn nhất trước):
		PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
	+ Khi nào dùng: bài toán tìm k phần tử nhỏ nhất/lớn nhất, Dijkstra, A.

- Deque(Double-ended Queue):
	+ Cho phép thêm/xóa ở cả hai đầu.
	+ Triển khai: ArrayDeque(khuyên dùng hơn Stack/LinkedList).
	+ Dùng như Stack(LIFO): push()/pop()/peek()
	+ Dùng như Queue(FIFO): offerFirst()/offerLast()/pollFirst()/pollLast()
	+ Ví dụ:
		Deque<String> deque = new ArrayDeque<>();
		deque.push("A"); // thêm đầu
		deque.push("B");
		System.out.println(deque.pop()); // B (LIFO - Stack behavior)

 Lưu ý: Dùng ArrayDeque thay Stack class vì Stack kế thừa Vector(legacy, synchronized). 
		  ArrayDeque nhanh hơn LinkedList khi dùng như Queue/Stack vì k có pointer overhead.


14. Comparable vs Comparator
- Comparable:
	+ Giao diện với một phương thức duy nhất: compareTo(T o).
	+ Dùng cho sắp xếp tự nhiên(natural ordering) của các đối tượng.
	+ Được triển khai bởi chính lớp đó -> class và logic sort gắn chặt nhau.
	+ compareTo trả về: âm nếu this < o, 0 nếu bằng, dương nếu this > o.
	+ Ví dụ:
		class Person implements Comparable<Person> {
			String name;
			Person(String name) { this.name = name; }
			@Override
			public int compareTo(Person o) { return name.compareTo(o.name); }
		}
		TreeSet<Person> set = new TreeSet<>();
		set.add(new Person("Bob"));
		set.add(new Person("Alice"));
		System.out.println(set); // [Alice, Bob]
	+ Ưu điểm: đơn giản, dùng được với Collections.sort() và TreeSet mà k cần truyền Comparator.
	+ Nhược điểm: mỗi class chỉ có 1 cách sort tự nhiên, muốn sort khác phải dùng Comparator.
	+ Khi nào dùng: khi class có một thứ tự "hiển nhiên" duy nhất(vd: số, ngày, tên).

- Comparator:
	+ Giao diện với phương thức compare(T o1, T o2).
	+ Dùng cho sắp xếp tùy chỉnh, tách biệt khỏi lớp.
	+ Có thể tạo nhiều Comparator khác nhau cho cùng một class.
	+ Từ Java 8: hỗ trợ Comparator.comparing(), thenComparing(), reversed().
	+ Ví dụ:
		class Person {
			String name;
			int age;
			Person(String name, int age) { this.name = name; this.age = age; }
		}
		// Sort theo tên, sau đó theo tuổi
		Comparator<Person> comp = Comparator.comparing((Person p) -> p.name)
											.thenComparingInt(p -> p.age);
		List<Person> list = new ArrayList<>();
		list.add(new Person("Bob", 25));
		list.add(new Person("Alice", 30));
		list.sort(comp);
	+ Ưu điểm: linh hoạt, tạo nhiều cách sort, không cần sửa class gốc.
	+ Nhược điểm: phải truyền Comparator mỗi khi sort.
	+ Khi nào dùng: khi cần nhiều cách sort khác nhau, hoặc sort class của thư viện
	  bên ngoài(không sửa được code).

 Lưu ý: Nếu dùng TreeSet/TreeMap với class tự định nghĩa,				
		  class đó phải implements Comparable HOẶC phải truyền Comparator 
		  vào constructor, nếu không sẽ ném ClassCastException.			


15. Generics
- Định nghĩa: Generics cho phép tham số hóa kiểu dữ liệu để tái sử dụng mã an toàn.
- Đặc điểm chính:
	+ Cải thiện an toàn kiểu(type-safety) và giảm ép kiểu(casting).
	+ Lỗi type mismatch được phát hiện lúc biên dịch, không phải runtime.
	+ Các tham số kiểu phổ biến: T (Type), E (Element), K (Key), V (Value), N (Number).
	+ Nếu không dùng generics, tập hợp mặc định là Object -> phải ép kiểu thủ công.
	+ Ví dụ:
		List<String> list = new ArrayList<>();
		list.add("A");
		String s = list.get(0); // Không cần ép kiểu

	+ Lớp Generic:
		class Box<T> {
			T value;
			Box(T value) { this.value = value; }
			T getValue() { return value; }
		}
		Box<Integer> box = new Box<>(123);
		System.out.println(box.getValue()); // 123

	+ Method Generic:
		<T> void printArray(T[] arr) {
			for (T item : arr) System.out.println(item);
		}

	+ Wildcard:
		+ <?> : chấp nhận bất kỳ kiểu nào(chỉ đọc).
		+ <? extends T>: chấp nhận T và các subclass của T(upper bound, đọc được).
		+ <? super T>: chấp nhận T và các superclass của T(lower bound, ghi được).
		+ Ví dụ:
			void printList(List<?> list) {
				for (Object o : list) System.out.println(o);
			}
			double sumList(List<? extends Number> list) {
				double sum = 0;
				for (Number n : list) sum += n.doubleValue();
				return sum;
			}

 Lưu ý: Generics bị xóa tại runtime(type erasure) - List<String> và		
		  List<Integer> đều là List ở runtime. Không thể new T[] hay			
		  instanceof List<String>.												


16. Varargs
- Định nghĩa: Varargs (variable arguments) cho phép phương thức nhận số lượng
	tham số không xác định.
- Đặc điểm chính:
	+ Được biểu thị bằng ... trong danh sách tham số.
	+ Phải là tham số cuối cùng của phương thức.
	+ Được xử lý như một mảng bên trong phương thức.
	+ Có thể truyền vào 0 hoặc nhiều giá trị, hoặc truyền trực tiếp một mảng.
	+ Ví dụ:
		void printNames(String... names) {
			for (String name : names) {
				System.out.println(name);
			}
		}
		printNames("Alice", "Bob", "Charlie"); // truyền nhiều giá trị
		printNames(); // truyền 0 giá trị - hợp lệ
		printNames(new String[]{"A", "B"}); // truyền mảng trực tiếp

- Kết hợp với tham số thường:
	void log(String prefix, int... numbers) {
		System.out.print(prefix + ": ");
		for (int n : numbers) System.out.print(n + " ");
	}
	log("nums", 1, 2, 3); // nums: 1 2 3

- Ưu điểm: API linh hoạt, k cần overload nhiều method.
- Nhược điểm: không thể phân biệt lúc runtime là 0 hay nhiều tham số nếu k kiểm tra length.
- Khi nào dùng: khi số lượng tham số không cố định, vd: String.format(), Arrays.asList().

 Lưu ý: Tránh overload 2 method varargs cùng tên -> compiler k biết gọi cái nào. 


17. Interface
- Định nghĩa: Giao diện định nghĩa một hợp đồng(contract) với các phương thức trừu tượng.
- Đặc điểm chính:
	+ Tất cả field trong interface mặc định là public static final.
	+ Method mặc định là public abstract(trừ default/static/private).
	+ Một class có thể implements nhiều interface(khắc phục hạn chế của single inheritance).

- Anonymous Class:
	+ Một lớp không tên triển khai giao diện hoặc mở rộng lớp trừu tượng.
	+ Tạo và dùng ngay tại chỗ, không cần đặt tên class.
	+ Ví dụ:
		interface Greeting {
			void greet();
		}
		Greeting greeting = new Greeting() {
			@Override
			public void greet() {
				System.out.println("Xin chào!");
			}
		};
		greeting.greet(); // Xin chào!
	+ Khi nào dùng: khi cần triển khai nhanh 1 lần, không tái sử dụng.
	  Từ Java 8 thường thay bằng lambda cho gọn hơn.

- Các phương thức giao diện:
	+ abstract: phải được implement bởi class(mặc định, không cần từ khóa abstract).
	+ default: có body mặc định, lớp triển khai có thể override hoặc không.
	+ static: không thể kế thừa, truy cập qua tên giao diện.
	+ private: dùng nội bộ trong interface(Java 9+), không truy cập được từ ngoài.
	+ Ví dụ:
		interface MyInterface {
			void mustImplement(); // abstract - bắt buộc implement
			default void defaultMethod() {
				System.out.println("Mặc định");
			}
			static void staticMethod() {
				System.out.println("Tĩnh");
			}
			private void privateMethod() {
				System.out.println("Riêng tư");
			}
		}

- Interface vs Abstract class:
	+ Interface: không có state(field), không có constructor,
	  dùng khi muốn định nghĩa contract cho nhiều class không liên quan.
	+ Abstract class: có thể có field, constructor, method thường,
	  dùng khi các class có chung base implementation.
	+ Khi nào dùng interface: Flyable, Serializable, Runnable - hành vi chứ k phải loại.
	+ Khi nào dùng abstract class: Animal -> Dog, Cat - có quan hệ Is-a rõ ràng.

- Functional Interface:
	+ Giao diện với đúng một phương thức trừu tượng.
	+ Có thể được triển khai bằng biểu thức lambda.
	+ Annotation @FunctionalInterface để compiler kiểm tra(tùy chọn nhưng nên dùng).
18. Exception Handling

18.1 - Phân Loại Ngoại Lệ
- Ngoại lệ(Exception) là sự kiện bất thường xảy ra trong quá trình thực thi,
  làm gián đoạn luồng chạy bình thường của chương trình.

- Checked Exception:
	+ Kế thừa từ Exception(nhưng k phải RuntimeException).
	+ Được kiểm tra tại compile-time -> phải xử lý bằng try-catch hoặc khai báo throws,
	  nếu không trình biên dịch báo lỗi ngay.
	+ Thường liên quan đến tác nhân bên ngoài: file, mạng, database.
	+ Ví dụ thường gặp:
		+ IOException           // lỗi đọc/ghi file, stream
		+ FileNotFoundException // file không tồn tại
		+ SQLException          // lỗi thao tác database
		+ ClassNotFoundException
	+ Ưu điểm: compiler ép buộc xử lý -> ít bị quên, chương trình chắc chắn hơn.
	+ Nhược điểm: code dài hơn, đôi khi phải khai báo throws qua nhiều tầng(exception propagation).
	+ Khi nào dùng: các tình huống lỗi mà chương trình có thể phục hồi được
	  (vd: file không tìm thấy -> thông báo user, thử lại).

- Unchecked Exception(RuntimeException):
	+ Kế thừa từ RuntimeException.
	+ Không bắt buộc xử lý tại compile-time.
	+ Thường do lỗi lập trình: truy cập null, index sai, kiểu sai.
	+ Ví dụ thường gặp:
		+ NullPointerException              // truy cập object null
		+ ArrayIndexOutOfBoundsException    // index ngoài giới hạn mảng
		+ ArithmeticException               // chia cho 0
		+ ClassCastException                // ép kiểu sai
		+ NumberFormatException             // parse chuỗi không hợp lệ
		+ IllegalArgumentException          // tham số truyền vào không hợp lệ
		+ IllegalStateException             // trạng thái object không hợp lệ
		+ StackOverflowError                // đệ quy quá sâu
	+ Ưu điểm: không làm code rườm rà, thích hợp cho lỗi lập trình.
	+ Nhược điểm: dễ bị bỏ sót, lỗi chỉ phát hiện lúc runtime.
	+ Khi nào dùng: khi lỗi do dữ liệu đầu vào không hợp lệ hoặc lỗi lập trình
	  mà không thể phục hồi hợp lý được.

- Error:
	+ Kế thừa từ java.lang.Error.
	+ Lỗi nghiêm trọng của JVM, chương trình thường không thể phục hồi.
	+ Ví dụ: OutOfMemoryError, StackOverflowError, VirtualMachineError.
	+ Không nên bắt Error trong code ứng dụng.


18.2 - Các Cấu Trúc Xử Lý Ngoại Lệ

- try-catch(cơ bản):
	+ Bắt và xử lý ngoại lệ trong một khối mã.
	+ Cú pháp:
		try {
			// code có thể ném exception
		} catch (ExceptionType e) {
			// xử lý exception
		}
	+ Ví dụ:
		try {
			int result = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Lỗi chia cho 0: " + e.getMessage());
		}

- try multi-catch(Java 7+):
	+ Bắt nhiều loại exception trong cùng 1 khối catch bằng |.
	+ Các exception phải liệt kê từ cụ thể -> tổng quát để tránh lỗi biên dịch.
	+ Ví dụ:
		try {
			String str = null;
			int result = Integer.parseInt(str);
		} catch (NumberFormatException | NullPointerException e) {
			System.out.println("Lỗi: " + e.getMessage());
		}

- try-catch-finally:
	+ finally luôn được thực thi dù có exception hay không.
	+ Thường dùng để giải phóng tài nguyên(đóng file, connection).
	+ Ví dụ:
		FileReader fr = null;
		try {
			fr = new FileReader("test.txt");
		} catch (FileNotFoundException e) {
			System.out.println("Tệp không tồn tại: " + e.getMessage());
		} finally {
			if (fr != null) {
				try { fr.close(); } catch (IOException e) { e.printStackTrace(); }
			}
			System.out.println("Khối finally luôn chạy");
		}

- try-with-resources(Java 7+):
	+ Tự động đóng tài nguyên khi thoát khỏi khối try.
	+ Tài nguyên phải implements AutoCloseable(hoặc Closeable).
	+ Gọn hơn try-finally, k cần viết đóng thủ công.
	+ Ví dụ:
		try (FileReader fr = new FileReader("test.txt");
			 BufferedReader br = new BufferedReader(fr)) {
			String line = br.readLine();
			System.out.println(line);
		} catch (IOException e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
		// fr và br tự động đóng sau khi thoát try
	+ Ưu điểm: tránh resource leak, code sạch hơn try-finally.
	+ Khi nào dùng: mọi khi làm việc với file, stream, connection, socket.
	  Đây là cách được khuyến nghị thay cho try-finally từ Java 7+.

 Lưu ý: finally vẫn chạy ngay cả khi có return trong try/catch.	
		  Nếu finally cũng có return -> return của finally ghi đè return của try.


18.3 - throw và throws

- throw:
	+ Từ khóa dùng để chủ động ném 1 exception trong code.
	+ Ví dụ:
		public void checkAge(int age) {
			if (age < 18) {
				throw new IllegalArgumentException("Tuổi phải >= 18");
			}
			System.out.println("Hợp lệ");
		}

- throws:
	+ Khai báo trong chữ ký method để thông báo method có thể ném exception.
	+ Người gọi method phải xử lý hoặc tiếp tục khai báo throws.
	+ Ví dụ:
		public void readFile() throws IOException {
			throw new IOException("Lỗi đọc tệp");
		}
		public static void main(String[] args) {
			try {
				readFile();
			} catch (IOException e) {
				System.out.println(e.getMessage());
			}
		}


18.4 - Custom Exception(Ngoại Lệ Tùy Chỉnh)
- Tạo exception riêng bằng cách kế thừa Exception(checked) hoặc RuntimeException(unchecked).
- Ví dụ checked:
	class InsufficientFundsException extends Exception {
		private double amount;
		public InsufficientFundsException(double amount) {
			super("Số dư không đủ, thiếu: " + amount);
			this.amount = amount;
		}
		public double getAmount() { return amount; }
	}

- Ví dụ unchecked:
	class InvalidAgeException extends RuntimeException {
		public InvalidAgeException(String message) {
			super(message);
		}
	}

- Dùng:
	public void withdraw(double amount) throws InsufficientFundsException {
		if (amount > balance) {
			throw new InsufficientFundsException(amount - balance);
		}
		balance -= amount;
	}

- Khi nào tạo custom exception:
	+ Khi cần phân biệt lỗi nghiệp vụ cụ thể(business logic error).
	+ Khi muốn truyền thêm thông tin kèm exception(vd: mã lỗi, field bị sai).
	+ Extends Exception nếu lỗi có thể phục hồi, RuntimeException nếu không.

 Lưu ý: Không bắt Exception hoặc Throwable tổng quát trừ khi thực sự cần.	
		  Bắt exception cụ thể để xử lý đúng và không che giấu lỗi tiềm ẩn.	
		  e.printStackTrace() dùng khi debug, production nên dùng Logger.		


19. Java 8+ Features

19.1 - Lambda Expression
- Biểu thức lambda là cú pháp ngắn gọn để triển khai Functional Interface.
- Cú pháp:
	(tham_số) -> biểu_thức
	(tham_số) -> { khối_lệnh; return ...; }
- Ví dụ so sánh với anonymous class:
	// Cách cũ
	Runnable r1 = new Runnable() {
		@Override
		public void run() { System.out.println("Chạy"); }
	};
	// Lambda
	Runnable r2 = () -> System.out.println("Chạy");

	// Comparator cũ
	Collections.sort(list, new Comparator<String>() {
		@Override
		public int compare(String a, String b) { return a.compareTo(b); }
	});
	// Lambda
	Collections.sort(list, (a, b) -> a.compareTo(b));

- Method Reference(:: operator) - rút gọn lambda gọi thẳng 1 method:
	+ ClassName::staticMethod    // vd: Integer::parseInt
	+ instance::method           // vd: System.out::println
	+ ClassName::instanceMethod  // vd: String::toUpperCase
	+ ClassName::new             // vd: ArrayList::new (constructor ref)
	+ Ví dụ:
		list.forEach(System.out::println);
		list.sort(String::compareToIgnoreCase);
		List<String> names = stream.map(Person::getName).collect(Collectors.toList());

- Ưu điểm: code ngắn, dễ đọc, giảm boilerplate.
- Nhược điểm: khó debug(stack trace k rõ), không ném được checked exception trực tiếp.
- Khi nào dùng: với Functional Interface, Stream API, Comparator, event handler.

 Lưu ý: Lambda chỉ capture được biến effectively final.						
		  int x = 5; lambda dùng được. Nhưng nếu x++ sau đó -> lỗi biên dịch.	


19.2 - Functional Interface(nhắc lại + bổ sung)
- Giao diện với đúng 1 method trừu tượng, dùng được với lambda.
- Các built-in thường dùng nhất(java.util.function):
	+ Predicate<T>:     T -> boolean       kiểm tra điều kiện
	+ Consumer<T>:      T -> void          tiêu thụ, k trả về
	+ Function<T,R>:    T -> R             biến đổi kiểu
	+ Supplier<T>:      () -> T            cung cấp giá trị
	+ BiFunction<T,U,R>: (T,U) -> R       nhận 2 tham số
	+ UnaryOperator<T>: T -> T             biến đổi cùng kiểu
	+ BinaryOperator<T>: (T,T) -> T       gộp 2 giá trị cùng kiểu
- Ví dụ:
	Predicate<String> isLong = s -> s.length() > 5;
	System.out.println(isLong.test("Hello"));    // false
	System.out.println(isLong.test("Hello World")); // true

	Function<String, Integer> toLength = String::length;
	System.out.println(toLength.apply("Java")); // 4

	// Kết hợp Predicate
	Predicate<Integer> isPositive = x -> x > 0;
	Predicate<Integer> isEven = x -> x % 2 == 0;
	Predicate<Integer> isPositiveAndEven = isPositive.and(isEven);
	System.out.println(isPositiveAndEven.test(4)); // true
	System.out.println(isPositiveAndEven.test(-2)); // false
19.2.1 - Consumer, Function, BiFunction

- Mục đích:
	+ Tách logic xử lý ra khỏi logic điều phối -> clean code, dễ đọc.
	+ Truyền hành vi như tham số -> tái sử dụng method mà không cần duplicate code.
	+ Kết hợp với this:: để trỏ đến method của chính class hiện tại.

- Ưu điểm chung:
	+ Clean code: tách "làm gì" ra khỏi "làm với ai", method ngắn gọn hơn.
	+ Tái sử dụng: 1 method nhận function parameter phục vụ được nhiều use case.
	+ Dễ test: truyền mock behavior vào thay vì phụ thuộc cứng.
	+ Kết hợp tốt với Stream API, Optional, CompletableFuture.

- Nhược điểm chung:
	+ Khó đọc hơn với người mới chưa quen functional style.
	+ Stack trace khi lỗi phức tạp hơn (lambda không có tên rõ ràng).
	+ Lạm dụng -> code trở nên trừu tượng quá mức, khó trace logic.

A. Consumer<T>  —  nhận T, không trả về (void)

- Dùng khi: muốn truyền vào "hành động" cần thực hiện lên 1 object, không cần kết quả.
- Method duy nhất: accept(T t)
- Chain: consumer1.andThen(consumer2) — chạy consumer1 trước, rồi consumer2.
- Ưu điểm riêng: truyền hành vi linh hoạt, không cần tạo class/interface riêng.
- Nhược điểm riêng: không trả về -> khó chain kết quả, không dùng được trong map/transform.

Ví dụ cơ bản:
	Consumer<String> print      = s -> System.out.println(s);
	Consumer<String> printUpper = s -> System.out.println(s.toUpperCase());

	print.accept("hello");                        // hello
	printUpper.accept("hello");                   // HELLO
	print.andThen(printUpper).accept("hello");    // hello\nHELLO

Ví dụ thực tế — truyền hành vi qua tham số (tránh duplicate method):
	// BAD: 2 method gần như giống nhau, chỉ khác 1 dòng cuối
	void sendEmailToUser(Long id) { User u = findUser(id); emailService.send(u); }
	void logUser(Long id)         { User u = findUser(id); logger.info(u.getName()); }

	// GOOD: gộp logic chung vào 1 method, truyền hành vi khác nhau
	void withUser(Long id, Consumer<User> action) {
		User user = findUser(id); // logic chung
		action.accept(user);      // thực thi hành vi được truyền vào
	}
	// Gọi
	withUser(id, u -> emailService.send(u.getEmail()));
	withUser(id, u -> logger.info(u.getName()));

Dùng this:: để trỏ method của class hiện tại:
	class UserService {
		void sendEmail(User user) { ... }
		void logUser(User user)   { ... }

		void run(User user) {
			withUser(user.getId(), this::sendEmail); // gọn hơn lambda, compiler kiểm tra tên
			withUser(user.getId(), this::logUser);
		}

		void withUser(Long id, Consumer<User> action) {
			action.accept(findUser(id));
		}
	}
	// this::sendEmail tương đương u -> this.sendEmail(u)

B. Function<T, R>  —  nhận T, trả về R

- Dùng khi: muốn truyền vào "cách biến đổi" 1 giá trị thành giá trị khác.
- Method duy nhất: apply(T t)
- Chain:
	+ f1.andThen(f2): chạy f1 trước, kết quả làm đầu vào f2.
	+ f1.compose(f2): chạy f2 trước, kết quả làm đầu vào f1.
- Ưu điểm riêng: pipeline transform rõ ràng, chain được nhiều bước.
- Nhược điểm riêng: chỉ nhận 1 input -> đôi khi phải wrap 2 giá trị vào 1 object.

Ví dụ cơ bản:
	Function<String, Integer> toLength = String::length;
	Function<Integer, Boolean> isLong  = n -> n > 5;

	// Chain: lấy độ dài rồi kiểm tra có > 5 không
	Function<String, Boolean> isLongStr = toLength.andThen(isLong);
	System.out.println(isLongStr.apply("Hello World")); // true
	System.out.println(isLongStr.apply("Hi"));          // false

Ví dụ thực tế — generic mapper tái sử dụng:
	// 1 method dùng được cho mọi kiểu biến đổi
	<T, R> List<R> transform(List<T> list, Function<T, R> mapper) {
		return list.stream().map(mapper).collect(Collectors.toList());
	}

	// Gọi với nhiều cách biến đổi khác nhau, không cần viết lại method
	List<String>  names  = transform(users, u -> u.getName());
	List<Integer> ages   = transform(users, u -> u.getAge());
	List<String>  emails = transform(users, this::extractEmail); // dùng this::

C. BiFunction<T, U, R>  —  nhận T và U, trả về R

- Dùng khi: logic biến đổi cần 2 đầu vào (entity + context, 2 field cần kết hợp).
- Method duy nhất: apply(T t, U u)
- Chỉ có andThen(), không có compose().
- Ưu điểm riêng: tránh tạo class wrapper chỉ để gom 2 field.
- Nhược điểm riêng: quá 2 tham số phải tự tạo @FunctionalInterface riêng.

Ví dụ cơ bản:
	BiFunction<String, Integer, String> repeat = (s, n) -> s.repeat(n);
	System.out.println(repeat.apply("Ha", 3)); // HaHaHa

Ví dụ thực tế — tái sử dụng logic tạo message lỗi:
	BiFunction<String, String, String> buildError =
		(field, reason) -> "Lỗi field [" + field + "]: " + reason;

	String e1 = buildError.apply("email", "không hợp lệ");  // Lỗi field [email]: không hợp lệ
	String e2 = buildError.apply("phone", "bắt buộc nhập"); // Lỗi field [phone]: bắt buộc nhập

Ví dụ thực tế — validate với context:
	BiFunction<String, Integer, Boolean> isValidLength =
		(str, maxLen) -> str != null && str.length() <= maxLen;

	isValidLength.apply("hello", 10); // true
	isValidLength.apply("hello world", 5); // false

D. Kết hợp Consumer + Function + this:: trong thực tế

Ví dụ: tránh duplicate logic findById ở mỗi method

	class OrderService {

		// Method chung: tìm order rồi thực hiện hành động bất kỳ
		private <R> R withOrder(Long id, Function<Order, R> action) {
			Order order = orderRepo.findById(id)
				.orElseThrow(() -> new NotFoundException("Order not found"));
			return action.apply(order); // truyền order vào function được truyền vào
		}

		// Mỗi method chỉ định nghĩa "làm gì với order", không lặp lại findById
		String getStatus(Long id) { return withOrder(id, this::extractStatus); }
		Double getTotal(Long id)  { return withOrder(id, Order::getTotal); }
		void   cancel(Long id)    { withOrder(id, order -> { order.cancel(); return null; }); }

		private String extractStatus(Order order) { return order.getStatus().name(); }
	}

E. Dấu hiệu nhận biết đang cần dùng functional interface

	// DẤU HIỆU 1: Duplicate method chỉ khác nhau 1 đoạn logic nhỏ ở cuối
	void sendEmailToUser(Long id) { User u = findUser(id); emailService.send(u); }
	void logUser(Long id)         { User u = findUser(id); logger.info(u.getName()); }
	// -> Gộp lại: void withUser(Long id, Consumer<User> action)

	// DẤU HIỆU 2: if/switch chỉ để chọn cách xử lý
	if (type.equals("EMAIL")) send(user);
	else if (type.equals("LOG")) log(user);
	// -> Dùng Map<String, Consumer<User>> để tra cứu action

	// DẤU HIỆU 3: boolean flag điều khiển hành vi bên trong method
	void process(User user, boolean shouldLog) { ... }
	// -> Tách thành Consumer<User> action để linh hoạt hơn

F. Tổng kết

	Thực hiện hành động, không trả về      -  Consumer<T>
	Biến đổi 1 giá trị                     -  Function<T, R>
	Biến đổi với 2 đầu vào                 -  BiFunction<T, U, R>
	Kiểm tra điều kiện (true/false)        -  Predicate<T>
	Tạo ra giá trị, không nhận gì          -  Supplier<T>
	Biến đổi cùng kiểu (T -> T)            -  UnaryOperator<T>
	Gộp 2 giá trị cùng kiểu ((T,T) -> T)   -  BinaryOperator<T>
	Quá 2 tham số                          -  Tự tạo @FunctionalInterface

 Lưu ý: 	this::methodName chỉ dùng được khi signature của method khớp			   
			với functional interface (cùng số tham số, cùng kiểu trả về).			   
			ClassName::staticMethod dùng khi method là static.					   
			object::instanceMethod dùng khi có reference tới object cụ thể.		   
			Lambda và method reference không có sự khác biệt về hiệu năng đáng kể,  
			chọn cái nào dễ đọc hơn trong context đó.

19.3 - Stream API
- Cung cấp cách xử lý dữ liệu theo kiểu functional pipeline.
- Quy trình: nguồn -> intermediate operation(s) -> terminal operation.
- Lazy: intermediate chỉ chạy khi có terminal.
- Không thể dùng lại stream sau khi terminal operation đã gọi.

- Tạo Stream:
	Stream.of("A", "B", "C")
	list.stream()
	Arrays.stream(arr)
	Stream.empty()
	Stream.generate(() -> "x").limit(5)   // vô hạn + limit
	Stream.iterate(0, n -> n + 1).limit(10) // 0,1,2,...,9
	IntStream.range(0, 5)      // [0,1,2,3,4]
	IntStream.rangeClosed(1,5) // [1,2,3,4,5]

- Intermediate Operations(trả về Stream):
	+ filter(Predicate)        // lọc phần tử thỏa điều kiện
	+ map(Function)            // biến đổi từng phần tử
	+ mapToInt/Long/Double()   // map sang primitive stream(tránh autoboxing)
	+ flatMap(Function)        // map rồi làm phẳng
	+ sorted()                 // sắp xếp tự nhiên
	+ sorted(Comparator)       // sắp xếp tùy chỉnh
	+ distinct()               // loại trùng lặp
	+ limit(n)                 // lấy n phần tử đầu
	+ skip(n)                  // bỏ qua n phần tử đầu
	+ peek(Consumer)           // xem phần tử mà k thay đổi(debug)

- Terminal Operations(kích hoạt pipeline):
	+ forEach(Consumer)                      // duyệt từng phần tử
	+ collect(Collector)                     // gom kết quả
	+ count()                                // đếm
	+ reduce(identity, BinaryOperator)       // gộp thành 1 giá trị
	+ findFirst() / findAny()                // tìm phần tử, trả về Optional
	+ anyMatch / allMatch / noneMatch        // kiểm tra điều kiện
	+ min(Comparator) / max(Comparator)      // tìm min/max, trả về Optional
	+ toList()                               // Java 16+, gọn hơn collect(Collectors.toList())

- Collectors thường dùng:
	Collectors.toList()
	Collectors.toSet()
	Collectors.toMap(keyFn, valueFn)
	Collectors.joining(", ", "[", "]")  // nối String
	Collectors.groupingBy(Function)     // nhóm -> Map<K, List<V>>
	Collectors.counting()               // đếm theo nhóm
	Collectors.summingInt(fn)           // tổng theo nhóm

- Ví dụ tổng hợp:
	List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna", "David");

	// lọc tên bắt đầu bằng A, sort, in hoa
	List<String> result = names.stream()
		.filter(s -> s.startsWith("A"))
		.sorted()
		.map(String::toUpperCase)
		.collect(Collectors.toList()); // [ALICE, ANNA]

	// đếm tổng ký tự
	int total = names.stream()
		.mapToInt(String::length)
		.sum(); // 22

	// nhóm theo độ dài tên
	Map<Integer, List<String>> grouped = names.stream()
		.collect(Collectors.groupingBy(String::length));

	// reduce: nhân tất cả phần tử
	List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
	int product = nums.stream()
		.reduce(1, (a, b) -> a * b); // 120

- parallelStream():
	+ Xử lý song song trên nhiều thread(ForkJoinPool).
	+ Dùng khi tập dữ liệu lớn và thao tác độc lập nhau.
	+ Không dùng khi thứ tự quan trọng hoặc thao tác có side effect.
	+ Ví dụ:
		long count = list.parallelStream()
			.filter(s -> s.length() > 3)
			.count();

- Ưu điểm: code ngắn, dễ đọc, dễ chuyển sang parallel.
- Nhược điểm: khó debug, overhead với tập dữ liệu nhỏ, dễ viết sai khi có side effect.
- Khi nào dùng: filter/transform/aggregate collection. Với vòng lặp đơn giản
  dùng for-each vẫn tốt hơn. Dùng parallelStream() khi data lớn và CPU-intensive.

 Lưu ý: Không sửa collection nguồn bên trong Stream -> ConcurrentModificationException.
		  Sau terminal operation, stream đã đóng, không dùng lại được.


19.4 - Optional
- Wrapper tránh NullPointerException, thể hiện giá trị có thể có hoặc không.
- Tạo Optional:
	Optional<String> opt1 = Optional.of("Hello");       // có giá trị, ném NPE nếu null
	Optional<String> opt2 = Optional.ofNullable(str);   // có thể null
	Optional<String> opt3 = Optional.empty();            // rỗng

- Các method thường dùng:
	+ isPresent()              // kiểm tra có giá trị không
	+ isEmpty()                // Java 11+, ngược isPresent()
	+ get()                    // lấy giá trị, ném exception nếu rỗng -> ít dùng
	+ orElse(default)          // lấy giá trị hoặc trả về default
	+ orElseGet(Supplier)      // lấy giá trị hoặc tính default lazily
	+ orElseThrow(Supplier)    // lấy hoặc ném exception tùy chỉnh
	+ ifPresent(Consumer)      // chỉ thực thi nếu có giá trị
	+ map(Function)            // biến đổi nếu có giá trị
	+ filter(Predicate)        // lọc, trả về empty nếu k thỏa

- Ví dụ:
	Optional<String> opt = Optional.ofNullable(getName());

	// cách cũ
	if (opt != null) System.out.println(opt);

	// dùng Optional
	opt.ifPresent(System.out::println);
	String name = opt.orElse("Không có tên");
	String upper = opt.map(String::toUpperCase).orElse("N/A");

	// chain với Stream
	Optional<String> first = list.stream()
		.filter(s -> s.startsWith("A"))
		.findFirst();
	first.orElseThrow(() -> new RuntimeException("Không tìm thấy"));

- Ưu điểm: tường minh hơn null, bắt buộc người dùng xử lý trường hợp không có giá trị.
- Nhược điểm: không nên dùng như field của class hoặc tham số method, tốn overhead.
- Khi nào dùng: giá trị trả về của method có thể không tồn tại.
  Không dùng Optional cho collection(trả về list rỗng thay thế).

 Lưu ý: Không dùng opt.get() mà không kiểm tra isPresent() trước -> ném NoSuchElementException.
		  Ưu tiên orElse/orElseGet/orElseThrow/ifPresent thay vì get().


20. Concurrency Basics(Lập Trình Đa Luồng)

20.1 - Thread và Runnable
- Thread là đơn vị thực thi nhỏ nhất trong Java. Mỗi thread chạy độc lập trong cùng process.
- Cách 1: extends Thread
	class MyThread extends Thread {
		@Override
		public void run() {
			System.out.println("Thread đang chạy: " + Thread.currentThread().getName());
		}
	}
	MyThread t = new MyThread();
	t.start(); // gọi start(), KHÔNG gọi run() trực tiếp

- Cách 2: implements Runnable(khuyên dùng hơn - tách logic khỏi thread)
	class MyTask implements Runnable {
		@Override
		public void run() {
			System.out.println("Task đang chạy");
		}
	}
	Thread t = new Thread(new MyTask());
	t.start();

	// Hoặc dùng lambda(Java 8+)
	Thread t2 = new Thread(() -> System.out.println("Lambda thread"));
	t2.start();

- Cách 3: implements Callable<T>(trả về giá trị, ném được checked exception)
	Callable<Integer> task = () -> {
		return 42;
	};
	FutureTask<Integer> future = new FutureTask<>(task);
	Thread t = new Thread(future);
	t.start();
	System.out.println(future.get()); // 42 (blocking)

- Ưu điểm extends Thread: đơn giản.
- Nhược điểm: class đã extends Thread thì k extends được class khác.
- Ưu điểm Runnable: tách biệt task và thread, class vẫn extends được class khác,
  dùng được với ExecutorService.
- Khi nào dùng: Runnable cho hầu hết trường hợp. Callable khi cần kết quả trả về.


20.2 - Thread Lifecycle(Vòng đời Thread)
- Các trạng thái:
	NEW         -> Thread mới tạo, chưa start()
	RUNNABLE    -> Đang chạy hoặc sẵn sàng chạy(đợi CPU)
	BLOCKED     -> Đợi monitor lock(synchronized block)
	WAITING     -> Đợi vô thời hạn(wait(), join())
	TIMED_WAITING -> Đợi có timeout(sleep(), wait(timeout))
	TERMINATED  -> Đã kết thúc

- Các method quan trọng:
	t.start()          // bắt đầu thread
	t.join()           // thread hiện tại đợi t kết thúc
	Thread.sleep(ms)   // tạm dừng thread hiện tại(ms mili giây), ném InterruptedException
	t.interrupt()      // gửi tín hiệu ngắt đến thread
	Thread.currentThread() // lấy thread đang chạy


20.3 - Vấn Đề Đa Luồng(Concurrency Issues)
- Race Condition:
	+ Nhiều thread cùng đọc/ghi 1 biến chia sẻ -> kết quả không xác định.
	+ Ví dụ:
		int count = 0; // biến chia sẻ
		// Thread 1 và Thread 2 cùng chạy count++
		// count++ thực ra là: đọc count, cộng 1, ghi lại -> 3 bước
		// 2 thread có thể đọc cùng lúc -> ghi đè nhau -> mất update

- Deadlock:
	+ Thread A giữ lock A, đợi lock B.
	  Thread B giữ lock B, đợi lock A.
	  -> 2 thread chờ nhau mãi mãi.

- Starvation:
	+ Thread có priority thấp không bao giờ được chạy vì các thread khác
	  luôn chiếm CPU trước.


20.4 - synchronized
- Từ khóa synchronized đảm bảo chỉ 1 thread vào khối code tại 1 thời điểm(mutual exclusion).
- Synchronized method:
	public synchronized void increment() {
		count++;
	}
- Synchronized block(khuyên dùng hơn - khóa phạm vi nhỏ hơn):
	public void increment() {
		synchronized(this) {
			count++;
		}
	}
- Ưu điểm: đơn giản, tránh race condition.
- Nhược điểm: chậm(thread phải chờ), dễ gây deadlock nếu không cẩn thận.
- Khi nào dùng: khi nhiều thread truy cập cùng 1 tài nguyên có thể bị race condition.
  Khóa phạm vi nhỏ nhất có thể để tránh bottleneck.

 Lưu ý: synchronized không phải giải pháp cho deadlock,						
		  cần thiết kế thứ tự lấy lock nhất quán để tránh deadlock.


20.5 - volatile
- Từ khóa volatile đảm bảo các thread đọc giá trị mới nhất của biến từ main memory,
  không dùng cache(CPU cache).
- Dùng khi:
	+ Biến được đọc bởi nhiều thread, chỉ ghi bởi 1 thread.
	+ Flag điều khiển vòng lặp của thread.
	+ Ví dụ:
		private volatile boolean running = true;
		// Thread 1
		while (running) { /* làm việc */ }
		// Thread 2
		running = false; // Thread 1 sẽ thấy thay đổi này ngay

- Ưu điểm: nhẹ hơn synchronized, đủ dùng cho trường hợp đơn giản.
- Nhược điểm: KHÔNG đảm bảo atomicity(count++ vẫn có race condition dù volatile).
- Khi nào dùng: chỉ khi biến được ghi bởi 1 thread, đọc bởi nhiều thread.
  Không dùng thay synchronized cho compound operation(check-then-act, read-modify-write).


20.6 - ExecutorService(Thread Pool)
- Quản lý pool thread, tái sử dụng thread thay vì tạo mới mỗi lần.
- Tốt hơn tạo Thread thủ công vì tránh overhead tạo/hủy thread.
- Tạo thread pool:
	// Pool cố định n thread
	ExecutorService pool = Executors.newFixedThreadPool(4);
	// Pool 1 thread
	ExecutorService single = Executors.newSingleThreadExecutor();
	// Pool tự động co giãn
	ExecutorService cached = Executors.newCachedThreadPool();

- Submit task:
	// Runnable - k trả về
	pool.execute(() -> System.out.println("Task"));
	pool.submit(() -> System.out.println("Task"));

	// Callable - trả về Future<T>
	Future<Integer> future = pool.submit(() -> {
		Thread.sleep(1000);
		return 42;
	});
	System.out.println(future.get()); // blocking đến khi có kết quả

- Tắt pool:
	pool.shutdown();     // đợi task hiện tại xong rồi tắt
	pool.shutdownNow();  // cố tắt ngay(ngắt các task đang chạy)

- Ví dụ:
	ExecutorService pool = Executors.newFixedThreadPool(3);
	for (int i = 0; i < 10; i++) {
		int taskId = i;
		pool.submit(() -> {
			System.out.println("Task " + taskId + " - " + Thread.currentThread().getName());
		});
	}
	pool.shutdown();

- Ưu điểm: tái sử dụng thread, kiểm soát số lượng thread, quản lý lifecycle.
- Khi nào dùng: mọi khi cần đa luồng trong thực tế, không tạo Thread thủ công.


20.7 - Atomic Classes
- Các lớp trong java.util.concurrent.atomic cung cấp thao tác atomic(không bị race condition)
  mà không cần synchronized.
- Phổ biến:
	AtomicInteger, AtomicLong, AtomicBoolean, AtomicReference<T>
- Ví dụ:
	AtomicInteger count = new AtomicInteger(0);
	// Thread-safe, không cần synchronized
	count.incrementAndGet(); // ++count
	count.getAndIncrement(); // count++
	count.addAndGet(5);      // count += 5
	count.get();             // đọc giá trị

	// So sánh và cập nhật(Compare-And-Swap)
	count.compareAndSet(5, 10); // nếu count == 5 thì set thành 10

- Ưu điểm: nhanh hơn synchronized với thao tác đơn giản, k bị deadlock.
- Nhược điểm: chỉ atomic với từng thao tác đơn, k atomic với nhiều thao tác kết hợp.
- Khi nào dùng: counter, flag, single variable cần thread-safe. Thay synchronized
  cho thao tác đơn giản như count++.


20.8 - Collections Thread-Safe
- Collection thường(ArrayList, HashMap...) KHÔNG thread-safe.
- Các lựa chọn thread-safe:
	+ Collections.synchronizedList(list)    // bọc list bằng synchronized
	+ Collections.synchronizedMap(map)
	+ ConcurrentHashMap                    // tốt hơn synchronizedMap, khóa theo segment
	+ CopyOnWriteArrayList                 // copy array mỗi khi ghi, tốt cho đọc nhiều ghi ít
	+ BlockingQueue (ArrayBlockingQueue, LinkedBlockingQueue) // queue thread-safe, có blocking

- Ví dụ ConcurrentHashMap:
	Map<String, Integer> map = new ConcurrentHashMap<>();
	map.put("A", 1); // thread-safe
	map.merge("A", 1, Integer::sum); // atomic increment

- Khi nào dùng:
	+ ConcurrentHashMap: HashMap chia sẻ giữa nhiều thread.
	+ CopyOnWriteArrayList: list đọc nhiều, ghi ít.
	+ BlockingQueue: producer-consumer pattern.

 Lưu ý: synchronized block và volatile KHÔNG bảo vệ được collection thường.		
		  Luôn dùng concurrent collection hoặc synchronized block bao quanh toàn bộ thao tác.


21. Phân biệt Java theo phiên bản

21.1 - Java trước Java 8 (Java 1 -> Java 7)
- Lập trình hướng đối tượng thuần túy, chưa có functional programming.
- Xử lý collection bằng vòng lặp for/while thủ công.
- Anonymous class dài dòng thay cho lambda.
- Quản lý tài nguyên thủ công bằng try-finally.
- Các tính năng quan trọng theo từng phiên bản:
	+ Java 5: Generics, Autoboxing/Unboxing, Enum, Varargs, Enhanced for-loop, Annotations.
	+ Java 6: Cải thiện hiệu năng compiler và JVM, javax.scripting.
	+ Java 7:
		- Diamond operator <> (k cần lặp lại kiểu generic bên phải)
		  Vd: List<String> list = new ArrayList<>(); // thay vì new ArrayList<String>()
		- try-with-resources (tự đóng tài nguyên)
		- Multi-catch (bắt nhiều exception bằng |)
		- Switch với String (xem mục 22)
		- NIO.2 (Files, Paths) xử lý file mạnh hơn
		- Fork/Join framework cho xử lý song song

 Lưu ý: 	Java 5 là bước ngoặt lớn đầu tiên (Generics, Autoboxing). 		   
			Java 7 là bước ngoặt thứ hai (try-with-resources, switch String).   


21.2 - Java 8 (LTS) - Cách mạng Functional Programming
- Là phiên bản thay đổi lớn nhất lịch sử Java, bổ sung lập trình hàm vào Java.
- Các tính năng chính:
	+ Lambda Expression: cú pháp ngắn gọn thay anonymous class.
	+ Stream API: xử lý collection theo pipeline functional.
	+ Optional: tránh NullPointerException.
	+ Functional Interface: Predicate, Function, Consumer, Supplier...
	+ Default method và static method trong Interface.
	+ Method Reference (:: operator).
	+ Date/Time API mới: LocalDate, LocalDateTime, ZonedDateTime
	  (thay thế java.util.Date và Calendar lỗi thời).
	+ CompletableFuture: lập trình bất đồng bộ mạnh hơn Future.
	+ Nashorn JS Engine: chạy JavaScript trong JVM.

 Lưu ý: 	Java 8 vẫn là phiên bản được dùng nhiều nhất trong doanh nghiệp.  
			LTS = Long-Term Support (hỗ trợ dài hạn).					       


21.3 - Java 9 (2017)
- Module System (JPMS): chia JDK thành các module, khai báo qua module-info.java.
- JShell: REPL chạy Java tương tác trực tiếp trên terminal.
- Collection factory methods:
	List.of("A","B"), Set.of(1,2), Map.of("k","v") -> tạo immutable collection gọn hơn.
- Stream bổ sung: takeWhile(), dropWhile(), iterate() có Predicate.
- Optional bổ sung: ifPresentOrElse(), stream().
- Private method trong Interface (Java 9+).
- try-with-resources: cho phép dùng biến đã khai báo bên ngoài.

 Lưu ý: 	List.of() tạo list KHÔNG thể add/remove/set sau khi tạo.			   
			Dùng new ArrayList<>(List.of(...)) nếu cần list sửa được.			   


21.4 - Java 10 (2018)
- var - Local Variable Type Inference: compiler tự suy kiểu biến local.
	Vd:	var list = new ArrayList<String>(); // compiler biết đây là ArrayList<String>
		var map  = new HashMap<String, Integer>();
		var x    = 10; // suy ra int

 Lưu ý: 	var CHỈ dùng cho biến local trong method.						   
			KHÔNG dùng được cho: field của class, tham số method, kiểu trả về.	   
			var không phải từ khóa thực sự, vẫn là static typing.				   


21.5 - Java 11 (LTS) - 2018
- String methods mới:
	+ strip()        // giống trim() nhưng hỗ trợ Unicode đầy đủ
	+ stripLeading() // xóa khoảng trắng đầu chuỗi
	+ stripTrailing()// xóa khoảng trắng cuối chuỗi
	+ isBlank()      // true nếu chuỗi rỗng hoặc toàn khoảng trắng
	+ lines()        // tách chuỗi thành Stream<String> theo dòng
	+ repeat(n)      // lặp lại chuỗi n lần
	  Vd: "Ha".repeat(3) -> "HaHaHa"
- Files.readString(path) và Files.writeString(path, content): đọc/ghi file dễ hơn.
- Optional.isEmpty(): ngược lại isPresent().
- HttpClient mới (java.net.http): thay thế HttpURLConnection cũ.
- Chạy file .java trực tiếp không cần biên dịch trước: java Hello.java
- Xóa Nashorn JS Engine (deprecated từ Java 11).


21.6 - Java 14 (2020)
- Switch Expression (stable): xem chi tiết mục 22.
- instanceof Pattern Matching (preview -> stable Java 16):
	// Trước Java 14
	if (obj instanceof String) {
		String s = (String) obj;
		System.out.println(s.length());
	}
	// Java 16+ Pattern Matching
	if (obj instanceof String s) {
		System.out.println(s.length()); // s được khai báo ngay trong điều kiện
	}
- Record (preview -> stable Java 16): class bất biến khai báo ngắn gọn.
	record Point(int x, int y) {} // tự sinh constructor, getter, equals, hashCode, toString
	Point p = new Point(1, 2);
	System.out.println(p.x()); // getter tên giống field
- Text Block (preview -> stable Java 15): chuỗi nhiều dòng.
	String json = """
	              {
	                "name": "Alice",
	                "age": 30
	              }
	              """;
- NullPointerException thông báo chi tiết hơn: ghi rõ null ở đâu trong dòng lệnh.


21.7 - Java 17 (LTS) - 2021
- Sealed Class (stable): kiểm soát class nào được phép kế thừa.
	public sealed class Shape permits Circle, Rectangle, Triangle {}
	final class Circle extends Shape {}    // final = không ai kế thừa Circle nữa
	final class Rectangle extends Shape {}
- Pattern Matching for switch (preview -> stable Java 21): xem mục 22.
- Text Block, Record, instanceof Pattern Matching đều stable.
- Strong encapsulation: không truy cập được internal JDK API nếu không khai báo.
- Xóa Applet API.

 Lưu ý: 	Java 17 là LTS phổ biến nhất hiện tại trong doanh nghiệp.			   
			Nhiều framework (Spring Boot 3+) yêu cầu tối thiểu Java 17.		   


21.8 - Java 21 (LTS) - 2023
- Virtual Threads (stable): thread cực nhẹ, có thể tạo hàng triệu thread.
	Thread.ofVirtual().start(() -> System.out.println("Virtual thread!"));
	// Dùng với ExecutorService
	try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
		exec.submit(() -> { /* I/O task */ });
	}
- Sequenced Collections: thêm getFirst(), getLast() cho List, Set có thứ tự, Map.
	List<String> list = new ArrayList<>(List.of("A","B","C"));
	list.getFirst(); // "A"
	list.getLast();  // "C"
- Pattern Matching for switch (stable): xem mục 22.
- Record Patterns (stable): deconstruct record trong instanceof và switch.
	record Point(int x, int y) {}
	if (obj instanceof Point(int x, int y)) {
		System.out.println(x + ", " + y);
	}
- String Templates (preview): nội suy chuỗi (bị rút lại ở Java 23, không ra stable).

 Lưu ý: 	Virtual Thread thích hợp cho I/O-bound tasks (HTTP, database).	   
			Không nên dùng cho CPU-bound tasks (tính toán nặng).				   


21.9 - Java 25 (LTS dự kiến 2025)
- Là LTS tiếp theo sau Java 21.
- Các tính năng dự kiến stable:
	+ Primitive Types in Patterns: case int i trong switch pattern.
	+ Flexible Constructor Bodies: cho phép code trước super()/this().
	+ Scoped Values (stable): thay thế ThreadLocal trong virtual threads,
	  an toàn hơn và phù hợp với structured concurrency.
	+ Structured Concurrency (stable): quản lý nhóm task bất đồng bộ gọn hơn.
	+ Value Classes (Project Valhalla): object không có identity, tối ưu bộ nhớ.

 Lưu ý: 	Chu kỳ LTS: Java 8 -> Java 11 -> Java 17 -> Java 21 -> Java 25.	   
			Mỗi 6 tháng có 1 phiên bản mới, LTS cứ ~2-3 năm ra 1 lần.			   


22. Switch qua các phiên bản

22.1 - Switch truyền thống (trước Java 14)
- Dùng để rẽ nhánh theo giá trị của biến.
- Kiểu hỗ trợ:
	+ Java < 7:  int, byte, short, char, enum
	+ Java 7+:   thêm String
- Cú pháp:
	switch (bien) {
		case giatri1:
			// code
			break;
		case giatri2:
			// code
			break;
		default:
			// code khi không khớp
	}

- Fall-through: nếu không có break, thực thi tiếp case tiếp theo.
	switch (x) {
		case 1:
		case 2:
			System.out.println("Một hoặc Hai"); // cả 2 case cùng code -> fall-through có chủ ý
			break;
		case 3:
			System.out.println("Ba");
			break;
	}

 Lưu ý: 	Fall-through là nguồn bug phổ biến nếu quên break.				   
			Java 7+ mới switch được String, không phải từ đầu.				   


22.2 - Switch Expression với Arrow syntax (Java 14 stable)
- Không cần break, không fall-through, có thể gán giá trị trả về.
- Cú pháp arrow (->):
	String result = switch (day) {
		case 1 -> "Thứ Hai";
		case 2 -> "Thứ Ba";
		case 3 -> "Thứ Tư";
		default -> "Không xác định";
	};

- Nhiều label trong 1 case:
	String type = switch (day) {
		case 1, 7 -> "Cuối tuần";
		case 2, 3, 4, 5, 6 -> "Ngày thường";
		default -> "?";
	};

- Dùng yield khi cần block lệnh trong case:
	int result = switch (x) {
		case 1 -> 10;
		case 2 -> {
			int temp = x * 5;
			yield temp + 1; // yield thay cho return trong switch expression
		}
		default -> 0;
	};

 Lưu ý: 	yield chỉ dùng trong switch expression có block {}.				   
			Arrow syntax không có fall-through, không cần break.				   


22.3 - Switch Pattern Matching (Java 21 stable)
- Cho phép match theo kiểu dữ liệu, kèm điều kiện guard (when).
- Xử lý được cả null trong case.
- Cú pháp:
	Object obj = "Hello";
	String result = switch (obj) {
		case Integer i              -> "Số nguyên: " + i;
		case String s when s.isEmpty() -> "Chuỗi rỗng";
		case String s               -> "Chuỗi: " + s;
		case null                   -> "Giá trị null";
		default                     -> "Kiểu khác";
	};

- Kết hợp với Sealed class:
	sealed interface Shape permits Circle, Rectangle {}
	record Circle(double r) implements Shape {}
	record Rectangle(double w, double h) implements Shape {}

	double area = switch (shape) {
		case Circle c    -> Math.PI * c.r() * c.r();
		case Rectangle r -> r.w() * r.h();
		// không cần default vì Shape đã sealed, compiler biết hết các case
	};

 Lưu ý: 	Với sealed class/interface, nếu đã liệt kê hết các case		   
			thì không cần default, compiler sẽ kiểm tra exhaustiveness.		   
			when là guard condition, thay thế if lồng bên trong case.			   

Tóm tắt Switch theo phiên bản:
	+ Trước Java 7:  int, byte, short, char, enum
	+ Java 7:        + String
	+ Java 14:       + Arrow syntax (->), switch expression, yield
	+ Java 17:       + Pattern Matching (preview)
	+ Java 21:       + Pattern Matching stable, null case, when guard


23. Thứ tự ưu tiên toán tử (Operator Precedence)
- Xác định thứ tự tính toán khi biểu thức có nhiều toán tử.
- Ưu tiên từ cao -> thấp (số nhỏ = ưu tiên cao hơn):

	Mức 1  (cao nhất): () [] .                           -> trái sang phải
	Mức 2:             ++ -- (postfix, sau biến)          -> trái sang phải
	Mức 3:             ++ -- (prefix, trước biến)
	                   + - (unary, đổi dấu) ~ !           -> phải sang trái
	Mức 4:             (type) cast, new                   -> phải sang trái
	Mức 5:             * / %                              -> trái sang phải
	Mức 6:             + -                                -> trái sang phải
	Mức 7:             << >> >>> (bit shift)              -> trái sang phải
	Mức 8:             < > <= >= instanceof               -> trái sang phải
	Mức 9:             == !=                              -> trái sang phải
	Mức 10:            & (bitwise AND)                    -> trái sang phải
	Mức 11:            ^ (bitwise XOR)                    -> trái sang phải
	Mức 12:            | (bitwise OR)                     -> trái sang phải
	Mức 13:            && (logical AND)                   -> trái sang phải
	Mức 14:            || (logical OR)                    -> trái sang phải
	Mức 15:            ?: (ternary)                       -> phải sang trái
	Mức 16 (thấp nhất):= += -= *= /= %= &= |= ^= <<= >>= >>>= (gán) -> phải sang trái

- Ví dụ minh họa:
	int a = 2 + 3 * 4;         // = 2 + 12 = 14 (* trước +)
	int b = (2 + 3) * 4;       // = 5 * 4 = 20 (() ưu tiên cao nhất)

	int x = 5;
	int y = ++x * 2;           // x = 6 trước (prefix), y = 12
	int x2 = 5;
	int y2 = x2++ * 2;         // y2 = 10 (dùng x2=5), sau đó x2 = 6 (postfix)

	boolean r = true || false && false;
	// = true || (false && false)  (&& ưu tiên hơn ||)
	// = true || false = true

	System.out.println(1 + 2 + "3");  // "33" (1+2=3 trước, rồi "3"+"3")
	System.out.println("1" + 2 + 3);  // "123" (nối từ trái, "1"+2="12", "12"+3="123")

- Short-circuit evaluation (đặc biệt quan trọng):
	+ && : nếu vế trái là false -> KHÔNG tính vế phải.
	+ || : nếu vế trái là true  -> KHÔNG tính vế phải.
	+ &  : LUÔN tính cả 2 vế (bitwise AND, không short-circuit).
	+ |  : LUÔN tính cả 2 vế (bitwise OR, không short-circuit).
	Vd:
		if (str != null && str.length() > 0) {} // an toàn, nếu null thì k gọi length()
		if (list == null || list.isEmpty()) {}  // an toàn, nếu null thì k gọi isEmpty()

		int i = 0;
		if (false && ++i > 0) {} // i vẫn = 0 vì short-circuit, ++i không chạy
		if (true  || ++i > 0) {} // i vẫn = 0 vì short-circuit

 Lưu ý: 	Khi không chắc thứ tự ưu tiên, dùng () để rõ ràng hơn.			   
			&& có ưu tiên cao hơn ||, dễ nhầm trong biểu thức phức tạp.		   
			Prefix ++ tính trước khi dùng giá trị, postfix ++ dùng giá trị rồi mới tăng.


24. So sánh chuỗi - .equals() cần chú ý gì

24.1 - Tại sao không dùng == với String
- == so sánh địa chỉ bộ nhớ (reference), không so sánh nội dung.
	String s1 = "Hello";
	String s2 = "Hello";
	String s3 = new String("Hello");

	s1 == s2      // true  -> cùng object trong String Pool
	s1 == s3      // false -> s3 là object mới trên Heap
	s1.equals(s3) // true  -> cùng nội dung

- String Pool: JVM tái sử dụng object String literal cùng giá trị.
  Dùng new String() luôn tạo object mới trên Heap, không nằm trong Pool.

24.2 - Các vấn đề cần chú ý khi dùng .equals()

- Gọi .equals() trên null -> NullPointerException:
	String s = null;
	s.equals("Hello");        // NullPointerException!
	"Hello".equals(s);        // false, an toàn
	Objects.equals(s, "Hello"); // false, an toàn (Java 7+, xử lý null)

	Vd thực tế:
		// Sai
		if (userInput.equals("admin")) {}  // crash nếu userInput là null

		// Đúng
		if ("admin".equals(userInput)) {}       // đặt literal trước
		if (Objects.equals(userInput, "admin")) {} // dùng Objects.equals

- equalsIgnoreCase(): so sánh không phân biệt hoa/thường.
	"hello".equalsIgnoreCase("HELLO"); // true
	"hello".equalsIgnoreCase(null);    // false (không ném exception)

- compareTo() vs equals():
	s1.equals(s2)    // true/false, chỉ kiểm tra bằng hay không
	s1.compareTo(s2) // âm nếu s1 < s2, 0 nếu bằng, dương nếu s1 > s2 (theo từ điển)
	Vd: "abc".compareTo("abd") // trả về -1 (c < d)

- contentEquals(): so sánh với CharSequence hoặc StringBuilder.
	StringBuilder sb = new StringBuilder("Hello");
	"Hello".contentEquals(sb); // true

- String.intern(): đưa String từ Heap vào String Pool, sau đó == trả về true.
	String s = new String("Hello").intern();
	String s2 = "Hello";
	s == s2; // true sau khi intern

 Lưu ý: 	Luôn đặt literal hoặc biến chắc chắn khác null ở trước trong equals(). 
			Dùng Objects.equals(a, b) khi cả 2 đều có thể null.			   	   
			equalsIgnoreCase(null) trả về false, không crash.					   

24.3 - Hợp đồng của equals() khi override
- Khi tự override equals() trong class tự định nghĩa, phải đảm bảo:
	+ Reflexive:   x.equals(x) luôn true.
	+ Symmetric:   x.equals(y) == y.equals(x).
	+ Transitive:  x.equals(y) và y.equals(z) thì x.equals(z).
	+ Consistent:  gọi nhiều lần cùng kết quả nếu object không thay đổi.
	+ Non-null:    x.equals(null) luôn false.

 Lưu ý: 	Khi override equals() BẮT BUỘC override hashCode().				   
			Nếu a.equals(b) thì a.hashCode() == b.hashCode() phải đúng.		   
			Ngược lại không bắt buộc (2 object khác có thể có hashCode giống nhau). 


25. Thread nâng cao

25.1 - wait(), notify(), notifyAll()
- Chỉ gọi được trong synchronized block hoặc synchronized method.
- Dùng để phối hợp giữa các thread (thường là Producer-Consumer).
- Các method thuộc Object class, không phải Thread:
	+ wait()       -> thread hiện tại nhả lock và chờ vô hạn đến khi được notify.
	+ wait(ms)     -> chờ tối đa ms millisecond.
	+ notify()     -> đánh thức 1 thread đang wait trên cùng object.
	+ notifyAll()  -> đánh thức tất cả thread đang wait trên cùng object.

- Ví dụ Producer-Consumer:
	class SharedBuffer {
		private Queue<Integer> queue = new LinkedList<>();
		private final int MAX = 5;

		public synchronized void produce(int item) throws InterruptedException {
			while (queue.size() == MAX) {
				wait(); // nhả lock, chờ consumer lấy bớt
			}
			queue.offer(item);
			notifyAll(); // báo consumer có thể lấy
		}

		public synchronized int consume() throws InterruptedException {
			while (queue.isEmpty()) {
				wait(); // nhả lock, chờ producer thêm vào
			}
			int item = queue.poll();
			notifyAll(); // báo producer có thể thêm
			return item;
		}
	}

 Lưu ý: 	Dùng while (không phải if) để kiểm tra lại điều kiện sau khi wake up. 
			Spurious wakeup: thread có thể tỉnh giấc mà không có notify,	   
			nên luôn kiểm tra lại điều kiện trong vòng lặp while.			   
			notifyAll() an toàn hơn notify() khi có nhiều thread cùng wait.	   


25.2 - ReentrantLock
- Thay thế linh hoạt hơn cho synchronized.
- Ưu điểm so với synchronized:
	+ Có thể tryLock() (không block nếu lock đang bị giữ).
	+ Có thể tryLock(timeout) với thời gian chờ tối đa.
	+ Có thể kiểm tra lockCondition để wait/signal theo điều kiện riêng.
	+ Hỗ trợ fairness (thread chờ lâu hơn được ưu tiên).
- Cú pháp:
	ReentrantLock lock = new ReentrantLock();

	lock.lock();
	try {
		// critical section
	} finally {
		lock.unlock(); // PHẢI unlock trong finally để tránh deadlock
	}

	// tryLock - không block nếu lock đang bị giữ
	if (lock.tryLock()) {
		try { ... } finally { lock.unlock(); }
	} else {
		// xử lý khi không lấy được lock
	}

	// tryLock với timeout
	if (lock.tryLock(1, TimeUnit.SECONDS)) {
		try { ... } finally { lock.unlock(); }
	}

- ReadWriteLock: đọc song song, ghi độc quyền.
	ReadWriteLock rwLock = new ReentrantReadWriteLock();
	// Nhiều thread đọc cùng lúc - OK
	rwLock.readLock().lock();
	try { /* đọc dữ liệu */ } finally { rwLock.readLock().unlock(); }
	// Chỉ 1 thread ghi, block tất cả đọc và ghi khác
	rwLock.writeLock().lock();
	try { /* ghi dữ liệu */ } finally { rwLock.writeLock().unlock(); }

 Lưu ý: 	LUÔN unlock trong finally, nếu không lock sẽ không bao giờ được giải phóng. 
			Dùng ReadWriteLock khi tỉ lệ đọc >> ghi để tăng hiệu năng.		   


25.3 - CompletableFuture (Java 8+)
- Lập trình bất đồng bộ mạnh hơn Future.
- Cho phép chain các bước xử lý, xử lý lỗi, kết hợp nhiều future.
- Tạo và chain:
	CompletableFuture<String> future = CompletableFuture
		.supplyAsync(() -> "Hello")            // chạy trong ForkJoinPool
		.thenApply(s -> s + " World")          // biến đổi kết quả
		.thenApply(String::toUpperCase);       // biến đổi tiếp

	System.out.println(future.get()); // HELLO WORLD (blocking)

	// Chạy không cần kết quả
	CompletableFuture.runAsync(() -> System.out.println("Background task"));

	// Kết hợp 2 future
	CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> "Hello");
	CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> " World");
	CompletableFuture<String> combined = f1.thenCombine(f2, (a, b) -> a + b);

	// Xử lý lỗi
	CompletableFuture<String> safe = future
		.exceptionally(ex -> "Lỗi: " + ex.getMessage());

	// Chờ tất cả hoàn thành
	CompletableFuture.allOf(f1, f2).join();

 Lưu ý: 	supplyAsync() dùng ForkJoinPool.commonPool() mặc định.				   
			Có thể truyền Executor tùy chỉnh: supplyAsync(task, myExecutor).	   
			thenApply() chạy trong thread pool, thenApplyAsync() tạo thread mới.   


25.4 - ThreadLocal
- Mỗi thread có instance biến riêng, không chia sẻ với thread khác.
- Dùng khi: DateFormat, SimpleDateFormat, database connection theo thread.
	ThreadLocal<SimpleDateFormat> sdf = ThreadLocal.withInitial(
		() -> new SimpleDateFormat("dd/MM/yyyy")
	);

	// Mỗi thread có SimpleDateFormat riêng, không cần synchronized
	String date = sdf.get().format(new Date());
	sdf.remove(); // PHẢI remove sau khi dùng xong trong thread pool

 Lưu ý: 	PHẢI gọi sdf.remove() khi dùng với thread pool (ExecutorService). 	   
			Thread pool tái sử dụng thread -> ThreadLocal cũ vẫn còn -> memory leak.  
			Java 21+: Scoped Values là giải pháp thay thế tốt hơn ThreadLocal.	   


25.5 - CountDownLatch và CyclicBarrier
- CountDownLatch: chờ N công việc hoàn thành rồi mới tiếp tục.
	CountDownLatch latch = new CountDownLatch(3); // chờ 3 task

	for (int i = 0; i < 3; i++) {
		new Thread(() -> {
			// làm việc...
			latch.countDown(); // báo xong 1 task
		}).start();
	}
	latch.await(); // main thread chờ đủ 3 countDown mới tiếp tục
	System.out.println("Tất cả 3 task đã xong");

	+ Dùng 1 lần, không reset được.
	+ Khi nào dùng: khởi động nhiều service song song, đợi tất cả sẵn sàng.

- CyclicBarrier: các thread cùng chờ nhau tại 1 điểm rồi mới tiếp tục.
	CyclicBarrier barrier = new CyclicBarrier(3,
		() -> System.out.println("Cả 3 thread đến rồi, tiếp tục!")
	);
	// Mỗi thread gọi barrier.await() để chờ 2 thread còn lại
	// Khi đủ 3 thread await -> action chạy -> tất cả tiếp tục

	+ Có thể reset và dùng lại (cyclic).
	+ Khi nào dùng: các bước tính toán song song phải đồng bộ tại checkpoint.


25.6 - Semaphore
- Kiểm soát số lượng thread được truy cập tài nguyên cùng lúc.
	Semaphore semaphore = new Semaphore(3); // tối đa 3 thread cùng vào

	semaphore.acquire(); // giảm permit, block nếu hết permit
	try {
		// truy cập tài nguyên giới hạn (vd: connection pool, rate limiting)
	} finally {
		semaphore.release(); // trả lại permit
	}

	// Semaphore(1) hoạt động như mutex (tương tự synchronized)
	Semaphore mutex = new Semaphore(1);

- Khi nào dùng: giới hạn số kết nối database, rate limiting API, connection pool.


25.7 - Virtual Threads (Java 21+)
- Thread cực nhẹ, quản lý bởi JVM thay vì OS.
- Có thể tạo hàng triệu virtual thread mà không tốn nhiều tài nguyên.
- Phù hợp với I/O-bound tasks (HTTP call, database query, file đọc/ghi).
	// Tạo virtual thread đơn lẻ
	Thread vt = Thread.ofVirtual().start(() -> System.out.println("Virtual!"));

	// Dùng với ExecutorService (cách khuyên dùng)
	try (ExecutorService exec = Executors.newVirtualThreadPerTaskExecutor()) {
		for (int i = 0; i < 1_000_000; i++) {
			exec.submit(() -> {
				// I/O task - virtual thread tự nhường CPU khi block I/O
				Thread.sleep(Duration.ofMillis(100));
				return "done";
			});
		}
	}

- So sánh với platform thread (thread OS thông thường):
	+ Platform thread: mỗi thread ~1MB stack, tối đa vài nghìn thread thực tế.
	+ Virtual thread:  stack nhỏ, grow on demand, hàng triệu thread dễ dàng.

 Lưu ý: 	Không dùng synchronized với virtual thread nếu block I/O bên trong, 	   
			dùng ReentrantLock thay thế để tránh pinning (ghim vào carrier thread). 
			Không nên dùng cho CPU-bound tasks vì không giúp tăng hiệu năng.	   


25.8 - Tổng kết chọn công cụ đồng bộ

- Counter đơn giản cần thread-safe:       AtomicInteger, AtomicLong
- Bảo vệ 1 block code đơn giản:           synchronized
- Cần tryLock, timeout, fairness:          ReentrantLock
- Đọc nhiều ghi ít:                        ReadWriteLock
- Producer-Consumer:                       BlockingQueue (ArrayBlockingQueue, LinkedBlockingQueue)
- Phối hợp wait/notify:                    synchronized + wait() + notifyAll()
- Chờ N task hoàn thành (1 lần):          CountDownLatch
- Đồng bộ tại checkpoint (tái sử dụng):   CyclicBarrier
- Giới hạn số truy cập đồng thời:         Semaphore
- Bất đồng bộ có kết quả, chain:          CompletableFuture
- Biến riêng theo thread:                  ThreadLocal (cẩn thận memory leak)
- I/O-bound tasks, scale lớn:              Virtual Threads (Java 21+)

