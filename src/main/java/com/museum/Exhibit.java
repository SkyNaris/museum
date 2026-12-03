package com.museum;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "exhibits")
public class Exhibit {

    @Id
    @Column(name = "exhibit_id")
    private Integer exhibitId;

    @Column(name = "exhibit_name", nullable = false)
    private String exhibitName;

    @Column(name = "material", nullable = false)
    private String material;

    public Exhibit() {
    }

    public Exhibit(Integer exhibitId, String exhibitName, String material) {
        this.exhibitId = exhibitId;
        this.exhibitName = exhibitName;
        this.material = material;
    }

    public Integer getExhibitId() {
        return exhibitId;
    }

    public void setExhibitId(Integer exhibitId) {
        this.exhibitId = exhibitId;
    }

    public String getExhibitName() {
        return exhibitName;
    }

    public void setExhibitName(String exhibitName) {
        this.exhibitName = exhibitName;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return "Exhibit{" +
                "exhibitId=" + exhibitId +
                ", exhibitName='" + exhibitName + '\'' +
                ", material='" + material + '\'' +
                '}';
    }
}