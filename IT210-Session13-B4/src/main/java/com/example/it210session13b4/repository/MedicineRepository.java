package com.example.it210session13b4.repository;


import com.example.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.time.LocalDate;
import java.util.List;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // ===== HQL QUERY: thuốc hết hạn =====
    public List<Medicine> findExpiredMedicines(LocalDate today) {

        Session session = sessionFactory.openSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        List<Medicine> result = session.createQuery(hql, Medicine.class)
                .setParameter("today", today)   // chống SQL Injection
                .getResultList();

        session.close();

        return result;
    }
}