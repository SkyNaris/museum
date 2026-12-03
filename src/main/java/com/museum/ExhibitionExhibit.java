package com.museum;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "exhibition_exhibits")
public class ExhibitionExhibit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "relation_id")
    private Integer relationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exhibition_id", nullable = false)
    private Exhibition exhibition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exhibit_id", nullable = false)
    private Exhibit exhibit;

    @Column(name = "showcase_number", nullable = false)
    private Integer showcaseNumber;

    public ExhibitionExhibit() {
    }

    public ExhibitionExhibit(Exhibition exhibition, Exhibit exhibit, Integer showcaseNumber) {
        this.exhibition = exhibition;
        this.exhibit = exhibit;
        this.showcaseNumber = showcaseNumber;
    }

    public Integer getRelationId() {
        return relationId;
    }

    public void setRelationId(Integer relationId) {
        this.relationId = relationId;
    }

    public Exhibition getExhibition() {
        return exhibition;
    }

    public void setExhibition(Exhibition exhibition) {
        this.exhibition = exhibition;
    }

    public Exhibit getExhibit() {
        return exhibit;
    }

    public void setExhibit(Exhibit exhibit) {
        this.exhibit = exhibit;
    }

    public Integer getShowcaseNumber() {
        return showcaseNumber;
    }

    public void setShowcaseNumber(Integer showcaseNumber) {
        this.showcaseNumber = showcaseNumber;
    }

    @Override
    public String toString() {
        return "ExhibitionExhibit{" +
                "relationId=" + relationId +
                ", exhibitionId=" + (exhibition != null ? exhibition.getExhibitionId() : null) +
                ", exhibitId=" + (exhibit != null ? exhibit.getExhibitId() : null) +
                ", showcaseNumber=" + showcaseNumber +
                '}';
    }
}