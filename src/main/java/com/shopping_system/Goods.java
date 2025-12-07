package com.qst;


import java.math.BigDecimal;

public class Goods implements Cloneable {
    private String id; // 商品ID
    private String name; // 商品名字
    private BigDecimal price; // 商品价格
    private int stock; // 库存量

    public Goods() {
    }

    public Goods(String id, String name, BigDecimal price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void reduceStock(int quantity) {
        this.stock -= quantity;
    }

    @Override
    protected Goods clone() {
        Goods g1 = new Goods();
        try {
            g1 = (Goods) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return g1;
    }

    @Override
    public String toString() {
        return "Goods{" +
                "商品id='" + id + '\'' +
                ", 商品名称='" + name + '\'' +
                ", 商品单价=" + price +
                ", 加购数量=" + stock +
                '}';
    }
}
