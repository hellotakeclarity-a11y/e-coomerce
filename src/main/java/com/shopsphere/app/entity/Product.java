package com.shopsphere.app.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Locale;

@Entity
@Table(name = "Product")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


   @Column(nullable = false, length = 100)
    private String name;

   @Column(nullable = false)
    private double price;

   @Column(nullable = false)
    private Integer stock;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "category_id")
  @JsonBackReference
    private Locale.Category category;
  @Column(length = 100)
    private String imageUrl;
}
