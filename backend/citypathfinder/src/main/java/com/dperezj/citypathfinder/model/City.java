package com.dperezj.citypathfinder.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name="cities")
public class City {
    @Getter @Setter
    @Id
    private String city;

    @Getter@Setter
    private Integer id;
    @Getter@Setter
    private String state;
    @Getter@Setter
    private Double latitude;
    @Getter@Setter
    private Double longitude;

    public City(){}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City x)) return false;
        return Objects.equals(city, x.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city);
    }
}
