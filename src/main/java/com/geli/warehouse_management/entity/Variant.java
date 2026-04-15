package com.geli.warehouse_management.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Variant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private BigDecimal price;

    private Integer stock;

    @Version
    private Long version;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public Variant() {}

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
}
