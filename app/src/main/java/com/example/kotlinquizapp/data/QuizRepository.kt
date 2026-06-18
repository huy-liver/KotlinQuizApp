package com.example.kotlinquizapp.data

class QuizRepository {
    fun getQuestionsByTopic(topic: String): List<Question> {
        return when (topic) {
            "Kotlin Basics" -> getKotlinBasicsQuestions()
            "Android UI" -> getAndroidUIQuestions()
            else -> getKotlinBasicsQuestions()
        }.shuffled().take(10) // Lấy ngẫu nhiên 10 câu
    }

    private fun getKotlinBasicsQuestions() = listOf(
        Question(1, "Từ khóa nào được sử dụng để khai báo một biến không thể thay đổi giá trị (immutable) trong Kotlin?", 
            listOf("var", "val", "const", "let"), 1, "val được dùng để khai báo biến immutable (read-only), còn var là mutable."),
        Question(2, "Hàm nào là điểm bắt đầu (entry point) của một chương trình Kotlin?", 
            listOf("start()", "init()", "main()", "run()"), 2, "Hàm main() là điểm bắt đầu của mọi chương trình Kotlin độc lập."),
        Question(3, "Làm thế nào để xử lý Null Safety trong Kotlin?", 
            listOf("Dùng Try-Catch", "Dùng toán tử ?", "Dùng if (obj == null)", "Cả B và C đều đúng"), 3, "Kotlin hỗ trợ Null Safety bằng toán tử ? (ví dụ String?) và có thể kiểm tra thủ công bằng if."),
        Question(4, "Data class trong Kotlin tự động tạo ra những hàm nào?", 
            listOf("equals(), hashCode(), toString()", "chỉ toString()", "copy(), componentN()", "Cả A và C"), 3, "Data class tự động sinh ra equals, hashCode, toString, copy và componentN."),
        Question(5, "Đâu là cú pháp đúng để kế thừa một lớp trong Kotlin?", 
            listOf("class A extends B", "class A : B()", "class A implements B", "class A inherits B"), 1, "Dùng dấu hai chấm `:` để kế thừa, và lớp cha phải có từ khóa open."),
        Question(6, "Từ khóa `open` trong Kotlin có ý nghĩa gì?", 
            listOf("Mở file", "Cho phép lớp được kế thừa", "Khai báo biến public", "Không có ý nghĩa gì"), 1, "Mặc định các lớp trong Kotlin là final, cần dùng open để cho phép kế thừa."),
        Question(7, "Companion object được dùng để làm gì?", 
            listOf("Tạo singleton", "Tạo các thành viên tĩnh (static members)", "Khởi tạo đối tượng", "Chứa các biến toàn cục"), 1, "Companion object giúp tạo các thuộc tính và hàm giống như static trong Java."),
        Question(8, "Phạm vi truy cập (visibility modifier) mặc định trong Kotlin là gì?", 
            listOf("private", "protected", "internal", "public"), 3, "Mặc định tất cả các class, function, properties trong Kotlin đều là public."),
        Question(9, "Toán tử `!!` dùng để làm gì?", 
            listOf("Kiểm tra null an toàn", "Ép kiểu an toàn", "Bỏ qua kiểm tra null và có thể gây NullPointerException", "Phủ định điều kiện"), 2, "Toán tử !! (Not-null assertion) ép buộc một biến nullable thành non-null, nếu null sẽ quăng lỗi NPE."),
        Question(10, "Extension function trong Kotlin là gì?", 
            listOf("Hàm bên trong class", "Hàm mở rộng thêm chức năng cho một class mà không cần kế thừa", "Hàm trừu tượng", "Hàm nội tuyến"), 1, "Extension function cho phép thêm method vào class có sẵn mà không cần kế thừa class đó."),
        Question(11, "Khi nào nên dùng từ khóa `lateinit`?", 
            listOf("Cho biến val", "Cho biến kiểu nguyên thủy (Int, Boolean...)", "Cho biến var không thể khởi tạo ngay lập tức", "Cho tham số của hàm"), 2, "lateinit dùng cho biến var (non-primitive) sẽ được khởi tạo sau, phổ biến trong Android (ví dụ inject View).")
    )

    private fun getAndroidUIQuestions() = listOf(
        Question(1, "ViewGroup nào dùng để xếp các view con theo một hướng duy nhất (ngang hoặc dọc)?", 
            listOf("RelativeLayout", "ConstraintLayout", "LinearLayout", "FrameLayout"), 2, "LinearLayout sắp xếp các view con theo chiều ngang hoặc dọc."),
        Question(2, "Thành phần nào tối ưu nhất để hiển thị danh sách dữ liệu dài trong Android?", 
            listOf("ListView", "ScrollView", "RecyclerView", "GridView"), 2, "RecyclerView tái sử dụng các view (ViewHolder), giúp tối ưu hiệu năng hơn so với ListView."),
        Question(3, "Để xử lý sự kiện click trên một Button, ta thường dùng phương thức nào?", 
            listOf("setOnClickListener", "onItemClick", "onTouchEvent", "onSelectListener"), 0, "setOnClickListener là phương thức chuẩn để bắt sự kiện click trên View."),
        Question(4, "Intent được dùng để làm gì trong Android?", 
            listOf("Mở một Activity mới", "Gửi dữ liệu giữa các Activity", "Khởi chạy Service", "Tất cả các ý trên"), 3, "Intent có thể dùng để start Activity, Service, Broadcast và truyền dữ liệu."),
        Question(5, "Thuộc tính nào của View quyết định view đó có hiển thị trên màn hình hay không nhưng vẫn chiếm không gian?", 
            listOf("visibility = View.VISIBLE", "visibility = View.INVISIBLE", "visibility = View.GONE", "alpha = 0"), 1, "INVISIBLE làm View vô hình nhưng vẫn chiếm chỗ, còn GONE là biến mất hoàn toàn và không chiếm không gian."),
        Question(6, "ConstraintLayout có ưu điểm gì so với LinearLayout và RelativeLayout?", 
            listOf("Dễ dùng hơn", "Giảm lồng ghép (nesting) các view, tăng hiệu năng UI", "Chạy nhanh hơn trên mọi thiết bị", "Không cần ID cho View"), 1, "ConstraintLayout giúp tạo giao diện phức tạp bằng kiến trúc phẳng, tránh lồng ghép nhiều Layout."),
        Question(7, "Context trong Android là gì?", 
            listOf("Một file XML", "Giao diện cung cấp quyền truy cập các resource và thông tin ứng dụng", "Một loại Activity", "Một biến cục bộ"), 1, "Context cho phép truy cập tài nguyên, database, preferences và hệ thống của ứng dụng."),
        Question(8, "SharedPreferences dùng để làm gì?", 
            listOf("Lưu trữ database", "Lưu trữ file ảnh", "Lưu trữ các cặp key-value nhỏ (cài đặt, điểm số...)", "Lưu trữ object phức tạp"), 2, "SharedPreferences phù hợp lưu cấu hình, thông tin đăng nhập đơn giản dạng key-value."),
        Question(9, "Sự khác biệt giữa dp và sp là gì?", 
            listOf("Không có khác biệt", "dp dùng cho padding, sp dùng cho margin", "dp là pixel thực tế, sp là pixel ảo", "dp dùng cho kích thước view, sp dùng cho chữ và phụ thuộc vào cài đặt font của máy"), 3, "sp tự động scale theo cấu hình cỡ chữ của thiết bị, tốt cho accessibility."),
        Question(10, "Adapter trong RecyclerView đóng vai trò gì?", 
            listOf("Lưu trữ dữ liệu", "Kết nối dữ liệu với ViewHolder để hiển thị lên màn hình", "Lắng nghe sự kiện click", "Quản lý layout"), 1, "Adapter tạo ViewHolder và bind dữ liệu từ list vào các View bên trong nó."),
        Question(11, "Phương thức nào của Activity được gọi đầu tiên khi Activity được tạo?", 
            listOf("onStart()", "onResume()", "onCreate()", "onPause()"), 2, "onCreate() là hàm đầu tiên trong vòng đời Activity, thường dùng để set content view.")
    )
}
