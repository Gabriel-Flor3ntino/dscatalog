package com.odevjava.dscatalog.entities;

import java.io.Serializable;
import java.util.Objects;

public class Categoty implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;


    public Categoty() {}

    public Categoty(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Categoty categoty = (Categoty) o;
        return Objects.equals(id, categoty.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
