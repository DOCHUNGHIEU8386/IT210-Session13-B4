package com.example.it210session13b4;


import com.example.config.HibernateConfig;
import com.example.repository.MedicineRepository;
import com.example.service.MedicineService;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(HibernateConfig.class);

        SessionFactory sf = ctx.getBean(SessionFactory.class);

        MedicineRepository repo = new MedicineRepository(sf);
        MedicineService service = new MedicineService(repo);

        service.getExpiredMedicines().forEach(m ->
                System.out.println(m.getName() + " - " + m.getExpiryDate())
        );

        ctx.close();
    }
}