package com.museum;

import java.time.LocalDate;

public class ExhibitionInfoDTO {

    private String exhibitionTitle;
    private LocalDate openingDate;
    private String curatorName;
    private String curatorEmail;
    private Integer exhibitId;
    private String exhibitName;
    private String material;
    private Integer showcaseNumber;

    public ExhibitionInfoDTO() {
    }

    public ExhibitionInfoDTO(
            String exhibitionTitle,
            LocalDate openingDate,
            String curatorName,
            String curatorEmail,
            Integer exhibitId,
            String exhibitName,
            String material,
            Integer showcaseNumber
    ) {
        this.exhibitionTitle = exhibitionTitle;
        this.openingDate = openingDate;
        this.curatorName = curatorName;
        this.curatorEmail = curatorEmail;
        this.exhibitId = exhibitId;
        this.exhibitName = exhibitName;
        this.material = material;
        this.showcaseNumber = showcaseNumber;
    }

    public String getExhibitionTitle() {
        return exhibitionTitle;
    }

    public void setExhibitionTitle(String exhibitionTitle) {
        this.exhibitionTitle = exhibitionTitle;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public String getCuratorName() {
        return curatorName;
    }

    public void setCuratorName(String curatorName) {
        this.curatorName = curatorName;
    }

    public String getCuratorEmail() {
        return curatorEmail;
    }

    public void setCuratorEmail(String curatorEmail) {
        this.curatorEmail = curatorEmail;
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

    public Integer getShowcaseNumber() {
        return showcaseNumber;
    }

    public void setShowcaseNumber(Integer showcaseNumber) {
        this.showcaseNumber = showcaseNumber;
    }

    @Override
    public String toString() {
        return "Виставка: " + exhibitionTitle +
                " | Дата: " + openingDate +
                " | Куратор: " + curatorName + " (" + curatorEmail + ")" +
                " | Експонат: [" + exhibitId + "] " + exhibitName + " (" + material + ")" +
                " | Вітрина: " + showcaseNumber;
    }
}