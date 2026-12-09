## Запуск та перевірка роботи

```text
java -Dfile.encoding=UTF-8 -jar target\museum-exhibitions-1.0-SNAPSHOT.jar

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v2.5.4)

2026-12-09 22:29:50.037  INFO 26488 --- [           main] com.college.MuseumApplication            : Starting MuseumApplication using Java 17.0.12 on SkyNaris with PID 26488
...
2026-12-09 22:29:51.000  INFO 26488 --- [           main] com.college.MuseumApplication            : Started MuseumApplication in 1.315 seconds (JVM running for 1.664)
1. Додати виставки з CSV-файлу
2. Подивитись усі виставки
3. Видалити всі виставки
4. Вихід
Введіть номер команди (1-4): 1
12 документів виставок завантажено з CSV.
...
Введіть номер команди (1-4): 2
Знайдено 48 документів виставок:
MuseumExhibition { id="6b19b85ea74339405505ecd6"
 title="Ремесла Черкащини"
 openingDate="2026-09-01"
 fullName="Ольга Дорошенко"
 email="olha.doroshenko@example.org"
 exhibit1Name="6101 / Ткацький човник / Деревина"
 showcase1Number="1"
 exhibit2Name="6102 / Глечик із візерунком / Кераміка"
 showcase2Number="2"
 exhibit3Name="6104 / Свічник / Метал"
 showcase3Number="3"
}
...
Введіть номер команди (1-4): 3
Усі виставки видалено.
...
Введіть номер команди (1-4): 4
