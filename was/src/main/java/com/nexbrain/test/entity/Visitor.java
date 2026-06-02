package com.nexbrain.test.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "visitor_count")
@IdClass(VisitorId.class) // 복합키 지정
public class Visitor {

    @Id
    private LocalDate visitDate;

    @Id
    private String pagePath;

    @Column(nullable = false)
    private int count;

    public Visitor() {
    }

    public Visitor(LocalDate visitDate, String pagePath, int count) {
        this.visitDate = visitDate;
        this.pagePath = pagePath;
        this.count = count;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public String getPagePath() {
        return pagePath;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}