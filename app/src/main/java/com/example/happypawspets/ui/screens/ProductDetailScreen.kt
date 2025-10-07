package com.example.happypawspets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happypawspets.data.model.Product
import com.example.happypawspets.data.model.CartManager

@Composable
fun ProductDetailScreen(
    productId: Int,
    onBackClick: () -> Unit = {},
    onCartClick: () -> Unit = {}
) {
    // Sample product data - in real app, this would come from a repository
    val product = getProductById(productId)
    var selectedImageIndex by remember { mutableStateOf(0) }
    var quantity by remember { mutableIntStateOf(1) }

    val productImages = listOf(
        "petsupply.jpg", // Using the uploaded image
        "petsupply.jpg", // Duplicated for gallery effect
        "petsupply.jpg"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Section with Image Gallery (1/3 of screen)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
                .background(MaterialTheme.colorScheme.primary)
        ) {
            // Top Navigation Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .statusBarsPadding(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .background(
                            Color.White.copy(alpha = 0.2f),
                            CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                IconButton(
                    onClick = onCartClick,
                    modifier = Modifier
                        .background(
                            Color.White.copy(alpha = 0.2f),
                            CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Cart",
                        tint = Color.White
                    )
                }
            }

            // Product Image Gallery
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Main Product Image Placeholder (using uploaded image)
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Pets,
                        contentDescription = product.name,
                        tint = Color.White,
                        modifier = Modifier.size(80.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Image Indicators
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(productImages) { index, _ ->
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(
                                    if (index == selectedImageIndex)
                                        Color.White
                                    else
                                        Color.White.copy(alpha = 0.4f)
                                )
                                .clickable { selectedImageIndex = index }
                        )
                    }
                }
            }
        }

        // Bottom Section with Product Details (2/3 of screen)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .offset(y = (-20).dp),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Drag Handle
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f))
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Product Name
                Text(
                    text = product.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Price
                Text(
                    text = product.price,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Rating and Reviews
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(5) { index ->
                        Icon(
                            imageVector = if (index < 4) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "4.5 (128 reviews)",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Description
                Text(
                    text = "Description",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = getProductDescription(product.name),
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Quantity Selector
                Text(
                    text = "Quantity",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Decrease Button
                    IconButton(
                        onClick = { if (quantity > 1) quantity-- },
                        modifier = Modifier
                            .size(40.dp)
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary,
                                CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Remove,
                            contentDescription = "Decrease quantity",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Quantity Display
                    Text(
                        text = quantity.toString(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .width(60.dp)
                            .padding(horizontal = 16.dp)
                    )

                    // Increase Button
                    IconButton(
                        onClick = { quantity++ },
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                MaterialTheme.colorScheme.primary,
                                CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Increase quantity",
                            tint = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Add to Cart Button
                Button(
                    onClick = {
                        // TODO: Add to cart logic
                        CartManager.addToCart(product, quantity)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Add to Cart",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

// Helper function to get product by ID
private fun getProductById(productId: Int): Product {
    val products = listOf(
        Product(1, "Premium Joint Support Chews", "$39.99", "product_image_1.jpg"),
        Product(2, "Durable Squeaky Hedgehog Toy", "$12.99", "product_image_2.jpg"),
        Product(3, "Grain-Free Indoor Cat Kibble", "$28.50", "product_image_3.jpg"),
        Product(4, "Adjustable Comfort Harness (Red)", "$24.99", "product_image_4.jpg"),
        Product(5, "Odor Control Cat Litter (15lb)", "$18.75", "product_image_5.jpg"),
        Product(6, "Natural Oatmeal Shampoo", "$15.99", "product_image_6.jpg"),
        Product(7, "Slow Feeder Anti-Gulping Bowl", "$22.50", "product_image_7.jpg"),
        Product(8, "Dental Health Water Additive", "$19.99", "product_image_8.jpg")
    )
    return products.find { it.id == productId } ?: products.first()
}

// Helper function to get product description
private fun getProductDescription(productName: String): String {
    return when {
        productName.contains("Joint Support") -> "Premium joint support chews made with natural ingredients including glucosamine and chondroitin. Perfect for active dogs of all ages. These delicious chews help maintain healthy joints and mobility."
        productName.contains("Squeaky") -> "Durable squeaky toy designed to withstand hours of play. Made from non-toxic materials and perfect for interactive play sessions. Helps keep your pet entertained and mentally stimulated."
        productName.contains("Cat Kibble") -> "A premium blend of grain-free nutrition specially formulated for indoor cats. Rich in protein and essential nutrients to support healthy digestion and maintain ideal weight."
        productName.contains("Harness") -> "Comfortable and adjustable harness designed for daily walks and outdoor adventures. Features padded chest plate and secure buckles for maximum comfort and safety."
        productName.contains("Cat Litter") -> "Advanced odor control cat litter that clumps quickly and controls odors for up to 7 days. Made from natural clay with powerful odor-fighting ingredients."
        productName.contains("Shampoo") -> "Gentle oatmeal shampoo perfect for pets with sensitive skin. Natural ingredients soothe and moisturize while leaving your pet's coat soft and shiny."
        productName.contains("Feeder Bowl") -> "Innovative slow feeder design helps prevent gulping and promotes healthy digestion. Non-slip base and dishwasher safe for easy cleaning."
        productName.contains("Water Additive") -> "Easy-to-use dental health water additive that helps reduce tartar buildup and freshens breath. Simply add to your pet's water bowl daily."
        else -> "High-quality pet product designed with your furry friend's health and happiness in mind. Made from premium materials and rigorously tested for safety and durability."
    }
}

@Preview(showBackground = true)
@Composable
fun ProductDetailScreenPreview() {
    MaterialTheme {
        ProductDetailScreen(productId = 1)
    }
}
