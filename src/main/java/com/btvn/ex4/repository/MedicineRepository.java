package com.btvn.ex4.repository;

import com.btvn.ex4.model.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines() {
        // HQL: Truy vấn trên Class 'Medicine' (viết hoa chữ M)
        // và thuộc tính 'expiryDate' (phân biệt hoa thường)
        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(hql, Medicine.class)
                    .setParameter("currentDate", LocalDate.now()) // Truyền tham số an toàn
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
