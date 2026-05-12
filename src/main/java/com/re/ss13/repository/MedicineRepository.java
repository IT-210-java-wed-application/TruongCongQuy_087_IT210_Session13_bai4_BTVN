package com.re.ss13.repository;

import com.re.ss13.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines() {

        Session session = sessionFactory.openSession();

        String hql = """
                FROM Medicine m
                WHERE m.expiryDate < :currentDate
                """;

        Query<Medicine> query =
                session.createQuery(hql, Medicine.class);

        query.setParameter(
                "currentDate",
                LocalDate.now()
        );

        List<Medicine> medicines = query.getResultList();

        session.close();

        return medicines;
    }
}
/*
* Phân tích:
* HQL được dùng để tìm các thuốc đã hết hạn thông qua entity Medicine
*
* - Câu truy vấn lọc các bản ghi có `expiryDate` nhỏ hơn ngày hiện tại
* - LocalDate.now() được truyền vào dưới dạng tham số :currentDate
* - Cách viết này giúp tránh ghép chuỗi trực tiếp, an toàn và dễ bảo trì hơn
 *
* Ưu điểm của HQL:
*
* - Làm việc với entity và thuộc tính Java thay vì tên bảng/cột SQL
* - Hibernate tự chuyển HQL sang SQL phù hợp với Database đang dùng
* - Mã nguồn linh hoạt hơn khi thay đổi cấu hình Database.
*
* Lưu ý:
*
* - Cần đóng Session sau khi truy vấn để tránh rò rỉ tài nguyên
* - Nếu dự án dùng Spring, nên ưu tiên quản lý session/transaction
*/