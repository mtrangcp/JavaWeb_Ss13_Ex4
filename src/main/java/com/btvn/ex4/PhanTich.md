1. So sánh HQL và Native Query

Đặc điểm                HQL (Hibernate Query Language)              Native Query
Đối tượng truy vấn      Truy vấn trên Class và Property (Java).     Truy vấn trên Bảng và Cột (Database).

Tính độc lập            Cao (Database Independent). Nếu đổi hệ      Thấp (Database Dependent). Phụ thuộc vào
                        quản trị CSDL, HQL giữ nguyên.              cú pháp riêng của từng DB.

Độ an toàn              Hướng đối tượng, giảm thiểu sai sót.        Rủi ro cao hơn nếu không xử lý kỹ SQL.

Ứng dụng                Dùng cho 90% logic nghiệp vụ thông thường.  Dùng khi cần các hàm đặc thù, truy vấn cực 
                                                                    phức tạp hoặc tối ưu hiệu năng đặc biệt.

2. Tại sao HQL an toàn hơn khi thay đổi cấu hình DB?
   HQL đóng vai trò như một lớp trừu tượng (abstraction layer). Khi dùng HQL,đang làm việc với các Entity class. 
Nếu sau này đổi tên cột expiry_date trong Database thành exp_d bằng các Annotation (@Column(name = "exp_d")), 
câu lệnh HQL không cần thay đổi. Hibernate (thông qua dialect) sẽ tự động biên dịch lại HQL đó thành 
câu SQL tương ứng với tên cột mới. Điều này bảo vệ code Java khỏi những thay đổi ở tầng Database.


