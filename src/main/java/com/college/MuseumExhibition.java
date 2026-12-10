package com.college;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/*
  Колекція, в якій зберігається документ бази даних MongoDB,
  що представляє рядок з таблиці виставок музею.
*/
@Document(collection = "museum-exhibitions")
public class MuseumExhibition {
    @Id
    private String id;

    private String title;

    @Field("opening_date")
    private String openingDate;

    @Field("full_name")
    private String fullName;

    private String email;

    @Field("exhibit_1_name")
    private String exhibit1Name;

    @Field("showcase_1_number")
    private String showcase1Number;

    @Field("exhibit_2_name")
    private String exhibit2Name;

    @Field("showcase_2_number")
    private String showcase2Number;

    @Field("exhibit_3_name")
    private String exhibit3Name;

    @Field("showcase_3_number")
    private String showcase3Number;

    public MuseumExhibition(
            String title,
            String openingDate,
            String fullName,
            String email,
            String exhibit1Name,
            String showcase1Number,
            String exhibit2Name,
            String showcase2Number,
            String exhibit3Name,
            String showcase3Number
    ) {
        this.title = title;
        this.openingDate = openingDate;
        this.fullName = fullName;
        this.email = email;
        this.exhibit1Name = exhibit1Name;
        this.showcase1Number = showcase1Number;
        this.exhibit2Name = exhibit2Name;
        this.showcase2Number = showcase2Number;
        this.exhibit3Name = exhibit3Name;
        this.showcase3Number = showcase3Number;
    }

    @Override
    public String toString() {
        return "MuseumExhibition {" +
                " id=\"" + id + "\"\n" +
                " title=\"" + title + "\"\n" +
                " openingDate=\"" + openingDate + "\"\n" +
                " fullName=\"" + fullName + "\"\n" +
                " email=\"" + email + "\"\n" +
                " exhibit1Name=\"" + exhibit1Name + "\"\n" +
                " showcase1Number=\"" + showcase1Number + "\"\n" +
                " exhibit2Name=\"" + exhibit2Name + "\"\n" +
                " showcase2Number=\"" + showcase2Number + "\"\n" +
                " exhibit3Name=\"" + exhibit3Name + "\"\n" +
                " showcase3Number=\"" + showcase3Number + "\"\n" +
                "}";
    }
}