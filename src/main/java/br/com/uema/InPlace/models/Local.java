package br.com.uema.InPlace.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "locals")
public class Local {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Local parent;

    private String name;

    @OneToMany(mappedBy = "parent")
    private List<Local> locals = new ArrayList<>();

    @OneToMany(mappedBy = "local")
    private List<Item> items = new ArrayList<>();

    public Local() {
    }

    public Local(Local parent, String name) {
        this.parent = parent;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public List<Local> getLocals() {
        return locals;
    }

    public List<Item> getItems() {
        return items;
    }

    public Local getParent() {
        return parent;
    }

    public void setParent(Local parent) {
        this.parent = parent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Local location = (Local) o;
        return Objects.equals(id, location.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
