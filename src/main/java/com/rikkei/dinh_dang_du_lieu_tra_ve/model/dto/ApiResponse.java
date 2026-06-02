package model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import model.entity.Meta;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private String status;
    private int code;
    private T data;
    private Meta meta;


//    Lý do dùng <T> (Generic): Giúp Class ApiResponse tái sử dụng được
//    cho mọi loại tài nguyên trong hệ thống y tế (Lúc thì bọc danh sách
//            Bác sĩ List<Doctor>, lúc thì bọc thông tin Bệnh nhân Patient hoặc Đơn thuốc Prescription)
//    mà không cần viết lại code.
//
//    Lý do tách trường meta: Giúp dữ liệu trong trường data luôn sạch sẽ
//            (chỉ chứa thông tin nghiệp vụ),
//    còn các thông tin bổ trợ cấu trúc như phân trang được tách riêng ra
//    ngoài để Frontend dễ bóc tách và hiển thị lên giao diện UI.
}
