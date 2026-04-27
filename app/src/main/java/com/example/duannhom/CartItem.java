package com.example.duannhom;

import com.google.gson.annotations.SerializedName;

public class CartItem {
    @SerializedName("ma_sua")
    public String productId;

    @SerializedName("hinh_anh")
    public String imageUrl;

    @SerializedName("ten_sp")
    public String name;

    @SerializedName("quy_cach")
    public String info;

    @SerializedName("gia")
    public long price;

    @SerializedName("so_luong")
    public int quantity;

    public CartItem(String productId, String imageUrl, String name, String info, long price, int quantity) {
        this.productId = productId;
        this.imageUrl = imageUrl;
        this.name = name;
        this.info = info;
        this.price = price;
        this.quantity = quantity;
    }
}
