package com.museum;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Curator.class)
                .addAnnotatedClass(Exhibit.class)
                .addAnnotatedClass(Exhibition.class)
                .addAnnotatedClass(ExhibitionExhibit.class)
                .buildSessionFactory();

        try (Session session = factory.openSession()) {
            session.beginTransaction();

            Curator curator1 = new Curator("Павло Кравець", "pavlo.kravets@example.org");
            Curator curator2 = new Curator("Ольга Дорошенко", "olha.doroshenko@example.org");

            session.persist(curator1);
            session.persist(curator2);

            Exhibit exhibit6101 = new Exhibit(6101, "Ткацький човник", "Деревина");
            Exhibit exhibit6102 = new Exhibit(6102, "Глечик із візерунком", "Кераміка");
            Exhibit exhibit6103 = new Exhibit(6103, "Прядка", "Деревина");
            Exhibit exhibit6104 = new Exhibit(6104, "Свічник", "Метал");

            session.persist(exhibit6101);
            session.persist(exhibit6102);
            session.persist(exhibit6103);
            session.persist(exhibit6104);

            Exhibition exhibition1 = new Exhibition(
                    "Побут минулого",
                    LocalDate.parse("2026-10-01"),
                    curator1
            );
            Exhibition exhibition2 = new Exhibition(
                    "Місто і люди",
                    LocalDate.parse("2026-11-01"),
                    curator2
            );

            session.persist(exhibition1);
            session.persist(exhibition2);

            ExhibitionExhibit link1 = new ExhibitionExhibit(exhibition1, exhibit6102, 3);
            ExhibitionExhibit link2 = new ExhibitionExhibit(exhibition1, exhibit6103, 1);
            ExhibitionExhibit link3 = new ExhibitionExhibit(exhibition2, exhibit6101, 2);
            ExhibitionExhibit link4 = new ExhibitionExhibit(exhibition2, exhibit6104, 4);

            session.persist(link1);
            session.persist(link2);
            session.persist(link3);
            session.persist(link4);

            session.getTransaction().commit();
            System.out.println("Дані успішно збережено!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Session session = factory.openSession()) {
            session.beginTransaction();

            String hql = "SELECT new com.museum.ExhibitionInfoDTO(" +
                    "exb.title, " +
                    "exb.openingDate, " +
                    "c.fullName, " +
                    "c.email, " +
                    "ext.exhibitId, " +
                    "ext.exhibitName, " +
                    "ext.material, " +
                    "ee.showcaseNumber) " +
                    "FROM ExhibitionExhibit ee " +
                    "JOIN ee.exhibition exb " +
                    "JOIN exb.curator c " +
                    "JOIN ee.exhibit ext";

            List<ExhibitionInfoDTO> results = session.createQuery(hql, ExhibitionInfoDTO.class).getResultList();

            for (ExhibitionInfoDTO info : results) {
                System.out.println(info);
                System.out.println("--------------------------------------------------");
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
        }
    }
}