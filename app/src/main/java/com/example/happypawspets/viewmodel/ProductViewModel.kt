package com.example.happypawspets.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.happypawspets.data.model.Product
import com.example.happypawspets.network.ApiClient
import com.example.happypawspets.util.NetworkUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    companion object {
        private const val TAG = "ProductViewModel"
    }

    // Hardcoded fallback products
    private val hardcodedProducts = listOf(
        Product(1, "Premium Joint Support Chews", "$39.99", "product_image_1.jpg", "High-quality joint support chews for dogs"),
        Product(2, "Durable Squeaky Hedgehog Toy", "$12.99", "product_image_2.jpg", "Fun and durable toy for pets"),
        Product(3, "Grain-Free Indoor Cat Kibble", "$28.50", "product_image_3.jpg", "Nutritious grain-free food for indoor cats"),
        Product(4, "Adjustable Comfort Harness (Red)", "$24.99", "product_image_4.jpg", "Comfortable and adjustable harness"),
        Product(5, "Odor Control Cat Litter (15lb)", "$18.75", "product_image_5.jpg", "Effective odor control litter"),
        Product(6, "Natural Oatmeal Shampoo", "$15.99", "product_image_6.jpg", "Gentle natural shampoo for pets"),
        Product(7, "Slow Feeder Anti-Gulping Bowl", "$22.50", "product_image_7.jpg", "Helps prevent gulping and improve digestion"),
        Product(8, "Dental Health Water Additive", "$19.99", "product_image_8.jpg", "Promotes dental health")
    )

    private val _products = MutableLiveData<List<Product>>(hardcodedProducts)
    val products: LiveData<List<Product>> = _products

    private val _loading = MutableLiveData<Boolean>(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun fetchProducts() {
        val context = getApplication<Application>().applicationContext

        Log.d(TAG, "Starting product fetch...")

        // Check network connectivity
        val isNetworkAvailable = NetworkUtils.isNetworkAvailable(context)
        Log.d(TAG, "Network available: $isNetworkAvailable")

        if (!isNetworkAvailable) {
            Log.d(TAG, "No network connection, using hardcoded products")
            _products.value = hardcodedProducts
            _error.value = "No internet connection. Showing offline data."
            _loading.value = false
            return
        }

        _loading.value = true
        _error.value = null

        viewModelScope.launch(Dispatchers.IO) {
            try {
                Log.d(TAG, "Making API call...")
                val response = ApiClient.apiService.getProducts()
                Log.d(TAG, "API response received. Success: ${response.isSuccessful}, Code: ${response.code()}")

                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body() != null) {
                        val laravelResponse = response.body()!!
                        Log.d(TAG, "Laravel API response - Success: ${laravelResponse.success}")

                        if (laravelResponse.success && laravelResponse.data.isNotEmpty()) {
                            Log.d(TAG, "Successfully fetched ${laravelResponse.data.size} products from Laravel API")

                            // Convert Laravel API response to match our price format if needed
                            val convertedProducts = laravelResponse.data.map { product ->
                                product.copy(
                                    price = if (product.price.startsWith("$")) product.price else "$${product.price}"
                                )
                            }

                            _products.value = convertedProducts
                            _error.value = null
                        } else {
                            Log.w(TAG, "Laravel API returned empty data or unsuccessful response")
                            _products.value = hardcodedProducts
                            _error.value = "No products available from server. Showing offline data."
                        }
                    } else {
                        Log.w(TAG, "API call failed with code: ${response.code()}, message: ${response.message()}")
                        // API call failed, use hardcoded products
                        _products.value = hardcodedProducts
                        when (response.code()) {
                            403 -> _error.value = "API access blocked by network security. Showing offline data."
                            404 -> _error.value = "API endpoint not found. Showing offline data."
                            500 -> _error.value = "Server error. Showing offline data."
                            503 -> _error.value = "API server unavailable (tunnel may be down). Showing offline data."
                            504 -> _error.value = "API server timeout. Showing offline data."
                            else -> _error.value = "Unable to fetch latest products (Error ${response.code()}). Showing offline data."
                        }
                    }
                }
            } catch (e: java.net.UnknownHostException) {
                Log.e(TAG, "Unknown host exception: ${e.message}", e)
                withContext(Dispatchers.Main) {
                    _products.value = hardcodedProducts
                    _error.value = "API server not reachable. Showing offline data."
                }
            } catch (e: java.net.ConnectException) {
                Log.e(TAG, "Connection exception: ${e.message}", e)
                withContext(Dispatchers.Main) {
                    _products.value = hardcodedProducts
                    _error.value = "Connection refused by server. Showing offline data."
                }
            } catch (e: javax.net.ssl.SSLException) {
                Log.e(TAG, "SSL exception: ${e.message}", e)
                withContext(Dispatchers.Main) {
                    _products.value = hardcodedProducts
                    _error.value = "SSL/Certificate error. Showing offline data."
                }
            } catch (e: java.net.SocketTimeoutException) {
                Log.e(TAG, "Timeout exception: ${e.message}", e)
                withContext(Dispatchers.Main) {
                    _products.value = hardcodedProducts
                    _error.value = "Request timed out. Showing offline data."
                }
            } catch (e: Exception) {
                Log.e(TAG, "Exception during API call: ${e.message}", e)
                withContext(Dispatchers.Main) {
                    // Network error, use hardcoded products
                    _products.value = hardcodedProducts
                    _error.value = "Network error occurred. Showing offline data."
                }
            } finally {
                withContext(Dispatchers.Main) {
                    _loading.value = false
                    Log.d(TAG, "Product fetch completed")
                }
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
