package com.midterms.exam;

public class ProductDTO {
    private Integer id;
    private String name;
    private String description;
    private int stock;
    private String unit;
    private double price;

    public ProductDTO() {}

    public ProductDTO(Integer id, String name, String description, int stock, String unit, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.unit = unit;
        this.price = price;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
