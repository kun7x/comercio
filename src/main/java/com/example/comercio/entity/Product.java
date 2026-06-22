package com.example.comercio.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(
        name = "products",
        indexes = {
                @Index(name = "idx_product_name", columnList = "name"),
                @Index(name = "idx_product_brand", columnList = "brand"),
                @Index(name = "idx_product_price", columnList = "price")
        }
)
public class Product extends BaseEntity{

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private Integer discountPercentage= 0;

    @Column(length = 100)
    private String brand;

    @Column(nullable = false, unique = true, length = 100)
    private String sku;

    @Column(length = 1000)
    private String imageUrl;

    @Column(nullable = false)
    private Boolean active= true;

    //category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "category_id",
            nullable = false
    )
    private Category category;

    //reviews
    @OneToMany(
            mappedBy = "product",
            fetch = FetchType.LAZY
    )
    private List<Review> reviews= new ArrayList<>();

    @Column(nullable = false)
    private Double averageRating = 0.0;

    @Column(nullable = false)
    private Integer totalReviews = 0;

    //cart items
    @OneToMany(
            mappedBy = "product",
            fetch = FetchType.LAZY
    )
    private List<CartItem> cartItems= new ArrayList<>();

    //order items
    @OneToMany(
            mappedBy = "product",
            fetch = FetchType.LAZY
    )
    private List<OrderItem> orderItems= new ArrayList<>();

    // wishlists
    @ManyToMany(
            mappedBy = "products",
            fetch = FetchType.LAZY
    )
    private List<WishList> wishLists= new ArrayList<>();
}
