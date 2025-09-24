package com.example.crud.domain.product;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Table(name="product")
@Entity(name="product")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    private Integer price;

    private Boolean active;

    private String category;

//    questão 2 adicionar o campo de centro de distribuição na entidade
    private String distribution_center;

    public Product(RequestProduct requestProduct){
        this.name = requestProduct.name();
        this.price = requestProduct.price();
        this.category = requestProduct.category();
        this.active = true;
        this.distribution_center = requestProduct.distribution_center(); // adicionado o campo distribution_center
    }

//    feito o getter e setter de distributio_center
    public String getDistributionCenter() {
        return distribution_center;
    }
    public void setDistributionCenter(String distributionCenter) {
        this.distribution_center = distributionCenter;
    }
}
