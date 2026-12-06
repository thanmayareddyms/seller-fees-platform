package com.sellerfees.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity @Table(name="sellers", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class Seller {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 @Column(nullable=false, unique=true) @NotBlank private String email;
 protected Seller() {}
 public Seller(String name,String email){this.name=name;this.email=email;}
 public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
}
