package com.portfolio.backend.config;

import com.portfolio.backend.model.Property;
import com.portfolio.backend.model.BlogPost;
import com.portfolio.backend.repository.PropertyRepository;
import com.portfolio.backend.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private BlogPostRepository blogPostRepository;

    @Override
    public void run(String... args) throws Exception {
        try {
            if (propertyRepository.count() == 0) {
                // House 1: Luxury villa
                propertyRepository.save(new Property(
                    "Nhà biệt thự phố vườn hiện đại khu dân cư cao cấp",
                    "Biệt thự thiết kế phong cách Châu Âu hiện đại rộng rãi, bố cục 1 trệt 2 lầu có sân thượng trồng rau sạch. Đường trước nhà 12m xe hơi tránh nhau thoải mái, cách trục chính chỉ 50m. Khu dân cư trí thức cao, yên tĩnh an ninh tuyệt đối có chốt camera 24/7. Nhà bàn giao kèm toàn bộ nội thất cao cấp nhập khẩu như hình vẽ, bếp từ Tây Ban Nha, máy lọc nước trung tâm.",
                    "7.5 tỷ",
                    "Thủ Đức, TP. Hồ Chí Minh",
                    180.0,
                    "house",
                    "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=800&q=80",
                    "0901234567",
                    "Nguyễn Văn Nam",
                    "available"
                ));

                // House 2: Townhouse
                propertyRepository.save(new Property(
                    "Nhà phố hiện đại 3 tầng mặt tiền kinh doanh tốt",
                    "Nhà phố 1 trệt 2 lầu đúc BTCT kiên cố. Trục đường giao thông sầm uất thích hợp mở spa, văn phòng đại diện hoặc kinh doanh tạp hóa, ăn uống. Nhà vị trí đẹp, gần các ngân hàng lớn và trường trung học phổ thông. Pháp lý rõ ràng, hoàn công đầy đủ, hỗ trợ vay ngân hàng đến 70% giá trị định giá lãi suất ưu đãi.",
                    "4.8 tỷ",
                    "Quận 9, TP. Hồ Chí Minh",
                    95.0,
                    "house",
                    "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?auto=format&fit=crop&w=800&q=80",
                    "0977123456",
                    "Thu Phạm",
                    "available"
                ));

                // Land 1: Villa plot
                propertyRepository.save(new Property(
                    "Mảnh đất vuông vức phù hợp xây biệt thự sân vườn",
                    "Cần bán lô đất biệt thự diện tích rộng cực đẹp. Đất vuông vức, nở hậu nhẹ tài lộc. Đường trước đất rộng 12m trải nhựa thông thoáng sạch sẽ, điện nước máy âm nền đầy đủ. Phù hợp xây dựng biệt thự vườn nghỉ dưỡng cuối tuần hoặc đầu tư giữ tiền lâu dài. Khu vực nhiều cây xanh mát mẻ, không khí trong lành quanh năm.",
                    "3.2 tỷ",
                    "Củ Chi, TP. Hồ Chí Minh",
                    240.0,
                    "land",
                    "https://images.unsplash.com/photo-1500382017468-9049fed747ef?auto=format&fit=crop&w=800&q=80",
                    "0987654321",
                    "Trần Thị Mai",
                    "available"
                ));

                // Land 2: Suburb plot
                propertyRepository.save(new Property(
                    "Đất thổ cư mặt tiền đường nhựa sầm uất phù hợp xây trọ",
                    "Lô đất thổ cư 100% sổ hồng riêng xây dựng tự do. Vị trí đắc địa ngay sát cổng KCN lớn với hơn 50.000 công nhân đang làm việc. Nhu cầu thuê phòng trọ cực kỳ cao. Cơ hội đầu tư kinh doanh dòng tiền hàng tháng ổn định hoặc bán lại thanh khoản tốt. Chủ đất hỗ trợ thủ tục xin giấy phép xây dựng nhanh chóng.",
                    "1.8 tỷ",
                    "Bến Cát, Bình Dương",
                    120.0,
                    "land",
                    "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?auto=format&fit=crop&w=800&q=80",
                    "0933445566",
                    "Phạm Minh Tuấn",
                    "available"
                ));

                System.out.println(">> Database seeded with 4 default real estate listings successfully!");
            }

            if (blogPostRepository.count() == 0) {
                // Post 1
                blogPostRepository.save(new BlogPost(
                    "5 Lưu ý quan trọng khi mua đất nền Phú Mỹ năm 2026",
                    "Tìm hiểu kỹ về quy hoạch đô thị Phú Mỹ, kiểm tra kỹ pháp lý sổ hồng riêng và thẩm định giá ngân hàng trước khi đặt cọc đầu tư.",
                    "Thị trường bất động sản Phú Mỹ (Bà Rịa - Vũng Tàu) đang thu hút lượng lớn dòng tiền đầu tư nhờ vị trí chiến lược cạnh cảng biển nước sâu Cái Mép - Thị Vải và hệ thống cao tốc kết nối đồng bộ. Tuy nhiên, để đảm bảo an toàn vốn và tối ưu lợi nhuận trong năm 2026, các nhà đầu tư cần đặc biệt lưu ý 5 yếu tố cốt lõi sau:\n\n1. **Kiểm tra kỹ quy hoạch chi tiết 1/2000 và 1/500**: Tránh mua phải đất thuộc hành lang an toàn giao thông, đất công trình công cộng hoặc dính quy hoạch treo. Hãy liên hệ Phòng Tài nguyên & Môi trường Phú Mỹ để kiểm tra trước khi thực hiện giao dịch.\n2. **Ưu tiên đất đã có sổ hồng riêng**: Tuyệt đối không giao dịch đất mua chung sổ hoặc chỉ có giấy tay hẹn ngày ra sổ. Pháp lý vững vàng là tấm khiên bảo vệ tài sản tốt nhất.\n3. **Thẩm định giá thông qua ngân hàng**: Một mẹo nhỏ cho nhà đầu tư là yêu cầu ngân hàng thẩm định cho vay thử. Nếu ngân hàng phê duyệt định giá tốt và sẵn sàng giải ngân hạn mức cao, điều đó chứng tỏ tài sản có giá trị thực tế tốt và pháp lý hoàn toàn minh bạch.\n4. **Đánh giá hạ tầng giao thông kết nối thực tế**: Đừng chỉ nghe lời quảng cáo trên giấy. Hãy trực tiếp khảo sát thực địa lộ giới đường trước đất, đường có trải nhựa chưa, có cột điện nước sẵn sàng chưa.\n5. **Cân đối đòn bẩy tài chính hợp lý**: Tỷ lệ vay vốn mua đất nền lý tưởng là từ 30% - 50% giá trị tài sản. Hạn chế sử dụng đòn bẩy quá cao để giảm áp lực trả nợ lãi suất định kỳ khi thị trường dao động.",
                    "https://images.unsplash.com/photo-1500382017468-9049fed747ef?auto=format&fit=crop&w=800&q=80",
                    "24/06/2026",
                    "4 phút đọc"
                ));

                // Post 2
                blogPostRepository.save(new BlogPost(
                    "Kinh nghiệm vay ngân hàng mua nhà trả góp an toàn nhất",
                    "Làm thế nào để tính toán bài toán dòng tiền trả nợ ngân hàng hàng tháng mà không ảnh hưởng tới chất lượng cuộc sống gia đình.",
                    "Sở hữu một ngôi nhà riêng là mong ước của hầu hết mọi gia đình. Với sự hỗ trợ của các sản phẩm tín dụng vay mua nhà dài hạn từ ngân hàng, giấc mơ này ngày càng dễ dàng hiện thực hóa hơn. Dưới đây là những kinh nghiệm xương máu giúp bạn vay mua nhà trả góp an toàn:\n\n1. **Xác định tỷ lệ vay an toàn**: Dù nhiều ngân hàng hỗ trợ hạn mức lên tới 70% - 80% giá trị căn nhà, tỷ lệ vay tối ưu nhất để tránh áp lực trả nợ nặng nề là từ 40% - 50%. Bạn nên có tích lũy sẵn tối thiểu 50% giá trị nhà.\n2. **Quy tắc 30% thu nhập hàng tháng**: Số tiền trả gốc và lãi ngân hàng hàng tháng không nên vượt quá 30% - 40% tổng thu nhập khả dụng của gia đình. Khoản tiền còn lại phải đủ để trang trải các chi phí sinh hoạt thiết yếu, bảo hiểm và một phần dự phòng y tế.\n3. **Tìm hiểu kỹ cơ chế thả nổi lãi suất**: Các ngân hàng thường quảng cáo lãi suất siêu ưu đãi trong 6 - 12 tháng đầu (ví dụ 6-7%/năm). Tuy nhiên, bạn cần hỏi rõ công thức tính lãi suất sau thời gian ưu đãi (thường bằng Lãi suất cơ sở/Lãi suất tiền gửi + Biên độ 3.5% - 4.5%). Hãy chuẩn bị sẵn kịch bản lãi suất thả nổi tăng thêm 2-3% để tính toán dòng tiền.\n4. **Ưu tiên thời hạn vay dài nhất có thể**: Lựa chọn gói vay 20 - 30 năm sẽ giúp giảm số tiền gốc phải trả hàng tháng xuống mức thấp nhất, tạo sự linh hoạt trong quản lý tài chính. Khi tích lũy đủ tiền, bạn có thể tất toán trước hạn (chú ý phí phạt trước hạn thường chỉ dao động từ 1% - 3% trong 3 năm đầu và miễn phí từ năm thứ 5).",
                    "https://images.unsplash.com/photo-1560518883-ce09059eeffa?auto=format&fit=crop&w=800&q=80",
                    "18/06/2026",
                    "5 phút đọc"
                ));

                // Post 3
                blogPostRepository.save(new BlogPost(
                    "Xu hướng thị trường bất động sản Bà Rịa cuối năm 2026",
                    "Phân tích các tác động từ hạ tầng giao thông và làn sóng đầu tư dịch chuyển dịch về các đô thị vệ tinh xung quanh TP.HCM.",
                    "Thị trường bất động sản Bà Rịa - Vũng Tàu đang bước vào giai đoạn tăng trưởng bền vững nhờ sự thúc đẩy mạnh mẽ từ đầu tư công và làn sóng dịch chuyển khu công nghiệp. Dự báo xu hướng cuối năm 2026 sẽ có những chuyển biến quan trọng:\n\n1. **Sức nóng tập trung quanh trục cao tốc Biên Hòa - Vũng Tàu**: Các khu vực có đường dẫn cao tốc đi qua ghi nhận thanh khoản giao dịch đất nền thổ cư tăng trưởng rõ rệt. Quỹ đất sạch quanh các nút giao đang được săn đón ráo riết.\n2. **Bất động sản công nghiệp dẫn dắt dòng tiền**: Phú Mỹ và Châu Đức tiếp tục là điểm sáng nhờ sự mở rộng quy mô của các khu công nghiệp công nghệ cao. Kéo theo đó là nhu cầu thuê đất xây nhà trọ, căn hộ dịch vụ cho chuyên gia và lao động tay nghề cao tăng trưởng bền vững.\n3. **Pháp lý siết chặt mang lại tính ổn định**: Các chính sách mới liên quan đến siết chặt phân lô bán nền giúp thanh lọc thị trường, loại bỏ các dự án ảo kém chất lượng. Người mua chuyển sang hướng tìm kiếm các dự án có sổ sẵn đầy đủ, quy hoạch bài bản sạch sẽ.\n4. **Xu hướng sở hữu căn hộ ven biển tăng nhiệt**: Vũng Tàu và Hồ Tràm ghi nhận lượng quan tâm lớn ở phân khúc nghỉ dưỡng phục vụ nhu cầu nghỉ ngơi cuối tuần của cư dân đô thị TP.HCM khi các tuyến giao thông rút ngắn thời gian di chuyển chỉ còn hơn 1.5 giờ.",
                    "https://images.unsplash.com/photo-1582407947304-fd86f028f716?auto=format&fit=crop&w=800&q=80",
                    "12/06/2026",
                    "6 phút đọc"
                ));

                System.out.println(">> Database seeded with 3 default blog posts successfully!");
            }
        } catch (Exception e) {
            System.err.println(">> Failed to seed database (MongoDB might be offline or inaccessible): " + e.getMessage());
        }
    }
}
