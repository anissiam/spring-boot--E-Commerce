package org.codewithanis.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;
    private int inventory;
    private String brand;
    private String description;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "product" , cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Image> images;

    public Product(String name, String brand,BigDecimal price, int inventory, String description, Category category) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.inventory = inventory;
        this.brand = brand;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", inventory=" + inventory +
                ", brand='" + brand + '\'' +
                ", description='" + description + '\'' +
                ", category=" + category +
                ", images=" + images +
                '}';
    }
}
