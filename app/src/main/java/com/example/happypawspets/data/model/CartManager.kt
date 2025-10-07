package com.example.happypawspets.data.model

data class CartItem(
    val product: Product,
    val quantity: Int = 1
)

object CartManager {
    private val _cartItems = mutableListOf<CartItem>()
    val cartItems: List<CartItem> get() = _cartItems.toList()

    fun addToCart(product: Product, quantity: Int = 1) {
        val existingItemIndex = _cartItems.indexOfFirst { it.product.id == product.id }
        if (existingItemIndex >= 0) {
            _cartItems[existingItemIndex] = _cartItems[existingItemIndex].copy(
                quantity = _cartItems[existingItemIndex].quantity + quantity
            )
        } else {
            _cartItems.add(CartItem(product, quantity))
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.removeAll { it.product.id == productId }
    }

    fun updateQuantity(productId: Int, newQuantity: Int) {
        if (newQuantity <= 0) {
            removeFromCart(productId)
            return
        }

        val existingItemIndex = _cartItems.indexOfFirst { it.product.id == productId }
        if (existingItemIndex >= 0) {
            _cartItems[existingItemIndex] = _cartItems[existingItemIndex].copy(quantity = newQuantity)
        }
    }

    fun clearCart() {
        _cartItems.clear()
    }

    fun getCartItemCount(): Int {
        return _cartItems.sumOf { it.quantity }
    }

    fun getCartTotal(): Double {
        return _cartItems.sumOf { cartItem ->
            val price = cartItem.product.price.removePrefix("$").toDoubleOrNull() ?: 0.0
            price * cartItem.quantity
        }
    }
}
