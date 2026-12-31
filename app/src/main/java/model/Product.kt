
package com.example.medawalatraders.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,

    @SerializedName("category_id")
    val categoryId: Int,

    @SerializedName("category_name")
    val categoryName: String,

    @SerializedName("parent_id")
    val parentId: Int?,

    @SerializedName("parent_category_name")
    val parentCategoryName: String?,

    @SerializedName("product_name")
    val productName: String,

    val description: String?,
    val unit: String,

    @SerializedName("retail_price")
    val retailPrice: Double,

    @SerializedName("wholesale_price")
    val wholesalePrice: Double,

    @SerializedName("stock_quantity")
    val stockQuantity: Double,

    @SerializedName("image_url")
    val imageUrl: String?
)
