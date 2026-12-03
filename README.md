Результати виконання:
E:\Коледж\Бакалавр 2 Курс\Дата бази\Project\museum>chcp 65001 && mvn clean compile exec:java
Active code page: 65001
[INFO] Scanning for projects...
[INFO]
[INFO] -----------------------< com.museum:museum-app >------------------------
[INFO] Building museum 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] --- clean:3.2.0:clean (default-clean) @ museum-app ---
[INFO] Deleting E:\Коледж\Бакалавр 2 Курс\Дата бази\Project\museum\target
[INFO]
[INFO] --- resources:3.3.1:resources (default-resources) @ museum-app ---
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO]
[INFO] --- compiler:3.13.0:compile (default-compile) @ museum-app ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 6 source files with javac [debug target 1.8] to target\classes
[WARNING] bootstrap class path not set in conjunction with -source 8
[INFO]
[INFO] --- exec:3.8.0:java (default-cli) @ museum-app ---
����. 04, 2026 12:42:18 �� org.hibernate.Version logVersion
INFO: HHH000412: Hibernate ORM core version 5.6.14.Final
����. 04, 2026 12:42:18 �� org.hibernate.boot.jaxb.internal.stax.LocalXmlResourceResolver resolveEntity
WARN: HHH90000012: Recognized obsolete hibernate namespace http://hibernate.sourceforge.net/hibernate-configuration. Use namespace http://www.hibernate.org/dtd/hibernate-configuration instead.  Support for obsolete DTD/XSD namespaces may be removed at any time.
����. 04, 2026 12:42:19 �� org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
����. 04, 2026 12:42:19 �� org.hibernate.engine.jdbc.connections.internal.ConnectionProviderInitiator instantiateC3p0Provider
WARN: HHH000022: c3p0 properties were encountered, but the c3p0 provider class was not found on the classpath; these properties are going to be ignored.
����. 04, 2026 12:42:19 �� org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
����. 04, 2026 12:42:19 �� org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001005: using driver [org.postgresql.Driver] at URL [jdbc:postgresql://localhost:5432/bd]
����. 04, 2026 12:42:19 �� org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001001: Connection properties: {password=****, user=postgres}
����. 04, 2026 12:42:19 �� org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001003: Autocommit mode: false
����. 04, 2026 12:42:19 �� org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledConnections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
����. 04, 2026 12:42:19 �� org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.PostgreSQLDialect
Hibernate:

    alter table exhibition_exhibits
       drop constraint FKb697smkggni5tu4dod8v20iwv
����. 04, 2026 12:42:19 �� org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl getIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator$ConnectionProviderJdbcConnectionAccess@53fb4f09] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate:

    alter table exhibition_exhibits
       drop constraint FK3p1ikcvk7fqv2nxmcwdfvwsie
Hibernate:

    alter table exhibitions
       drop constraint FKgo7as7yqmw1myrkbxocv8049l
Hibernate:

    drop table if exists curators cascade
Hibernate:

    drop table if exists exhibition_exhibits cascade
Hibernate:

    drop table if exists exhibitions cascade
Hibernate:

    drop table if exists exhibits cascade
Hibernate:

    create table curators (
       curator_id  serial not null,
        email varchar(255) not null,
        full_name varchar(255) not null,
        primary key (curator_id)
    )
����. 04, 2026 12:42:19 �� org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl getIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator$ConnectionProviderJdbcConnectionAccess@49cade5b] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate:

    create table exhibition_exhibits (
       relation_id  serial not null,
        showcase_number int4 not null,
        exhibit_id int4 not null,
        exhibition_id int4 not null,
        primary key (relation_id)
    )
Hibernate:

    create table exhibitions (
       exhibition_id  serial not null,
        opening_date date not null,
        title varchar(255) not null,
        curator_id int4 not null,
        primary key (exhibition_id)
    )
Hibernate:

    create table exhibits (
       exhibit_id int4 not null,
        exhibit_name varchar(255) not null,
        material varchar(255) not null,
        primary key (exhibit_id)
    )
Hibernate:

    alter table exhibition_exhibits
       add constraint FKb697smkggni5tu4dod8v20iwv
       foreign key (exhibit_id)
       references exhibits
Hibernate:

    alter table exhibition_exhibits
       add constraint FK3p1ikcvk7fqv2nxmcwdfvwsie
       foreign key (exhibition_id)
       references exhibitions
Hibernate:

    alter table exhibitions
       add constraint FKgo7as7yqmw1myrkbxocv8049l
       foreign key (curator_id)
       references curators
Hibernate:
    insert
    into
        curators
        (email, full_name)
    values
        (?, ?)
Hibernate:
    insert
    into
        curators
        (email, full_name)
    values
        (?, ?)
Hibernate:
    insert
    into
        exhibits
        (exhibit_name, material, exhibit_id)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibits
        (exhibit_name, material, exhibit_id)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibits
        (exhibit_name, material, exhibit_id)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibits
        (exhibit_name, material, exhibit_id)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibitions
        (curator_id, opening_date, title)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibitions
        (curator_id, opening_date, title)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibition_exhibits
        (exhibit_id, exhibition_id, showcase_number)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibition_exhibits
        (exhibit_id, exhibition_id, showcase_number)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibition_exhibits
        (exhibit_id, exhibition_id, showcase_number)
    values
        (?, ?, ?)
Hibernate:
    insert
    into
        exhibition_exhibits
        (exhibit_id, exhibition_id, showcase_number)
    values
        (?, ?, ?)
Дані успішно збережено!
Hibernate:
    select
        exhibition1_.title as col_0_0_,
        exhibition1_.opening_date as col_1_0_,
        curator2_.full_name as col_2_0_,
        curator2_.email as col_3_0_,
        exhibit3_.exhibit_id as col_4_0_,
        exhibit3_.exhibit_name as col_5_0_,
        exhibit3_.material as col_6_0_,
        exhibition0_.showcase_number as col_7_0_
    from
        exhibition_exhibits exhibition0_
    inner join
        exhibitions exhibition1_
            on exhibition0_.exhibition_id=exhibition1_.exhibition_id
    inner join
        curators curator2_
            on exhibition1_.curator_id=curator2_.curator_id
    inner join
        exhibits exhibit3_
            on exhibition0_.exhibit_id=exhibit3_.exhibit_id
Виставка: Побут минулого | Дата: 2026-10-01 | Куратор: Павло Кравець (pavlo.kravets@example.org) | Експонат: [6102] Глечик із візерунком (Кераміка) | Вітрина: 3
--------------------------------------------------
Виставка: Побут минулого | Дата: 2026-10-01 | Куратор: Павло Кравець (pavlo.kravets@example.org) | Експонат: [6103] Прядка (Деревина) | Вітрина: 1
--------------------------------------------------
Виставка: Місто і люди | Дата: 2026-11-01 | Куратор: Ольга Дорошенко (olha.doroshenko@example.org) | Експонат: [6101] Ткацький човник (Деревина) | Вітрина: 2
--------------------------------------------------
Виставка: Місто і люди | Дата: 2026-11-01 | Куратор: Ольга Дорошенко (olha.doroshenko@example.org) | Експонат: [6104] Свічник (Метал) | Вітрина: 4
--------------------------------------------------
04, 2026 12:42:19  org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:postgresql://localhost:5432/bd]
