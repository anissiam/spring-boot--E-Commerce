package org.codewithanis.ecommerce.request;

import lombok.Data;
import org.codewithanis.ecommerce.model.Category;

import java.math.BigDecimal;

@Data
public class ProductUpdateRequest {
    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String description;
    private Category category;
}
