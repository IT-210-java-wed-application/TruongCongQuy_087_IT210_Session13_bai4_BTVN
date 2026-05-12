package com.re.ss13.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prescriptions")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "patient_name")
    private String patientName;

    // Quan hệ 1 đơn thuốc có nhiều chi tiết
    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<PrescriptionDetail> details = new ArrayList<>();

    // Getter, Setter và Helper Method để add detail
    public void addDetail(PrescriptionDetail detail) {
        details.add(detail);
        detail.setPrescription(this); // Thiết lập mối quan hệ 2 chiều
    }
}

 /* Phân tích:
* CascadeType.ALL là cần thiết để khi lưu Prescription thì các PrescriptionDetail
* đi kèm cũng được lưu tự động.
*
* - Prescription là entity cha, details là danh sách entity con.
* - Nếu thiếu cascade, JPA chỉ xử lý entity cha, còn entity con vẫn ở trạng thái * chưa được quản lý.
* - Khi addDetail(...) chỉ thêm vào danh sách mà không có cascade, lúc save
* có thể phát sinh lỗi như TransientPropertyValueException hoặc lỗi khóa ngoại.
* - Vì vậy, CascadeType.ALL giúp đồng bộ các thao tác như persist, merge, remove
* từ cha xuống con.
*
* FetchType.LAZY nên dùng cho danh sách details vì:
*
* - Một đơn thuốc có thể có nhiều chi tiết, không nên tải ngay từ đầu.
* - LAZY chỉ tải dữ liệu khi thực sự truy cập vào details.
* - Cách này giảm số query không cần thiết và tối ưu hiệu năng.
* - Nếu luôn dùng EAGER, dữ liệu chi tiết sẽ bị nạp sớm, dễ làm chậm truy vấn.
 */
