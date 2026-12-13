package com.example.product_service.model;

import jakarta.persistence.*;

@Entity
@Table(
    name = "product_attributes",
    indexes = @Index(name = "idx_product_attr_key_val", columnList = "attr_key, attr_value")
)
public class ProductAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "attr_key", nullable = false, length = 100)
    private String key;

    @Column(name = "attr_value", nullable = false, length = 255)
    private String value;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    protected ProductAttribute() {
    }

    public ProductAttribute(String key, String value, Product product) {
        this.key = key;
        this.value = value;
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public Product getProduct() {
        return product;
    }
}