package com.dperezj.citypathfinder.model;
import jakarta.persistence.*;
import lombok.Getter;
import com.dperezj.citypathfinder.model.City;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name="roads")
public class Road {

    @Getter@Setter
    private String origin;
    @Getter@Setter@Id
    private String destination;
    @Getter@Setter
    private Double distance_miles;

    public Road() {}
    public Road(String origin, String destination, Double distance_miles) {
        this.origin = origin;

        this.destination = destination;
        this.distance_miles = distance_miles;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Road other)) return false;
        return Objects.equals(origin+destination, other.origin+other.destination);
    }

    @Override
    public int hashCode() {
        return Objects.hash(destination);
    }

}
