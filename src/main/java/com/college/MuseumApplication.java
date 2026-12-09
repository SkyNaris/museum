package com.college;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class MuseumApplication implements CommandLineRunner {

    @Autowired
    private MuseumExhibitionRepository exhibitionRepository;

    public static void main(String[] args) {
        SpringApplication.run(MuseumApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Додати виставки з CSV-файлу");
            System.out.println("2. Подивитись усі виставки");
            System.out.println("3. Видалити всі виставки");
            System.out.println("4. Вихід");
            System.out.print("Введіть номер команди (1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addExhibitionsFromCsv();
                    break;
                case 2:
                    viewAllExhibitions();
                    break;
                case 3:
                    dropAllExhibitions();
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Номер команди некоректний. Спробуй ще.");
            }
        }
    }

    private void addExhibitionsFromCsv() {
        try (CSVReader reader = new CSVReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("museum.csv"),
                StandardCharsets.UTF_8))) {
            List<String[]> records = reader.readAll();

            if (!records.isEmpty()) {
                records.remove(0); // Видалити перший рядок із заголовками
            }

            List<MuseumExhibition> exhibitions = new ArrayList<>();
            for (String[] record : records) {
                if (record.length < 10) {
                    continue;
                }
                MuseumExhibition exhibition = new MuseumExhibition(
                        record[0], // title
                        record[1], // opening_date
                        record[2], // full_name
                        record[3], // email
                        record[4], // exhibit_1_name
                        record[5], // showcase_1_number
                        record[6], // exhibit_2_name
                        record[7], // showcase_2_number
                        record[8], // exhibit_3_name
                        record[9]  // showcase_3_number
                );
                exhibitions.add(exhibition);
            }

            exhibitionRepository.saveAll(exhibitions);
            System.out.println(exhibitions.size() + " документів виставок завантажено з CSV.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Не вдалось завантажити виставки з CSV.");
        }
    }

    private void viewAllExhibitions() {
        List<MuseumExhibition> exhibitions = exhibitionRepository.findAll();
        if (exhibitions.isEmpty()) {
            System.out.println("Документи виставок не знайдено.");
        } else {
            System.out.println("Знайдено " + exhibitions.size() + " документів виставок:");
            exhibitions.forEach(System.out::println);
        }
    }

    private void dropAllExhibitions() {
        exhibitionRepository.deleteAll();
        System.out.println("Усі виставки видалено.");
    }
}