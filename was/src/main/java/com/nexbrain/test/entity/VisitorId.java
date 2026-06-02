package com.nexbrain.test.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class VisitorId implements Serializable {
    private LocalDate visitDate;
    private String pagePath;

    public VisitorId() {
    }

    public VisitorId(LocalDate visitDate, String pagePath) {
        this.visitDate = visitDate;
        this.pagePath = pagePath;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        VisitorId visitorId = (VisitorId) o;
        return Objects.equals(visitDate, visitorId.visitDate) && Objects.equals(pagePath, visitorId.pagePath);
    }

    @Override
    public int hashCode() {
        return Objects.hash(visitDate, pagePath);
    }
}