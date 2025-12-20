package com.camoutech.catalogservice.domain;

/**
 * Auteur : Mohamed Camara
 * Email : cmohamed992@gmail.com
 * Projet : spring-multimodule
 * Date : 20/12/2025
 */
import java.math.BigDecimal;

public record Product(String code, String name, String description, String imageUrl, BigDecimal price) {}
