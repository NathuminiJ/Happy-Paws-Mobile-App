const express = require('express');
const cors = require('cors');
const app = express();
const PORT = 8000; // Changed to port 8000 to match ngrok

// Enable CORS for all routes
app.use(cors());
app.use(express.json());

// Sample product data that matches your Android app's Product model
const products = [
  {
    id: 1,
    name: "API: Premium Dog Food (Chicken)",
    price: "45.99",
    imageUrl: "api_dog_food_1.jpg",
    description: "High-quality premium dog food with real chicken and vegetables"
  },
  {
    id: 2,
    name: "API: Interactive Cat Toy Set",
    price: "19.99",
    imageUrl: "api_cat_toy_1.jpg",
    description: "Interactive toy set to keep your cat entertained for hours"
  },
  {
    id: 3,
    name: "API: Professional Grooming Kit",
    price: "79.99",
    imageUrl: "api_grooming_kit_1.jpg",
    description: "Complete professional grooming kit for all pet sizes"
  },
  {
    id: 4,
    name: "API: Orthopedic Pet Bed (Large)",
    price: "129.99",
    imageUrl: "api_pet_bed_1.jpg",
    description: "Memory foam orthopedic bed for senior pets and large dogs"
  },
  {
    id: 5,
    name: "API: Natural Dental Chews",
    price: "24.99",
    imageUrl: "api_dental_chews_1.jpg",
    description: "All-natural dental chews that promote healthy teeth and gums"
  },
  {
    id: 6,
    name: "API: Automatic Water Fountain",
    price: "89.99",
    imageUrl: "api_water_fountain_1.jpg",
    description: "Automatic pet water fountain with filtration system"
  },
  {
    id: 7,
    name: "API: Travel Carrier (Medium)",
    price: "65.99",
    imageUrl: "api_carrier_1.jpg",
    description: "Comfortable and secure travel carrier for medium-sized pets"
  },
  {
    id: 8,
    name: "API: Vitamin Supplements",
    price: "34.99",
    imageUrl: "api_vitamins_1.jpg",
    description: "Essential vitamin supplements for optimal pet health"
  }
];

// API endpoint that your Android app will call
app.get('/api/v1/products', (req, res) => {
  console.log('📱 Android app requested products');

  // Add a small delay to simulate real API behavior
  setTimeout(() => {
    // Format response to match LaravelApiResponse structure
    const response = {
      success: true,
      data: products
    };
    res.json(response);
    console.log(`✅ Sent ${products.length} products to Android app`);
  }, 500);
});

// Health check endpoint
app.get('/health', (req, res) => {
  res.json({ status: 'OK', message: 'HappyPaws API Server is running' });
});

// Root endpoint
app.get('/', (req, res) => {
  res.json({
    message: 'HappyPaws API Server',
    version: '1.0.0',
    endpoints: {
      products: '/api/v1/products',
      health: '/health'
    }
  });
});

app.listen(PORT, () => {
  console.log('🐾 HappyPaws API Server started successfully!');
  console.log(`🌐 Server running on http://localhost:${PORT}`);
  console.log(`📋 Products endpoint: http://localhost:${PORT}/api/v1/products`);
  console.log(`🔗 Use with ngrok: ngrok http ${PORT}`);
  console.log('📱 Ready to serve your Android app!');
});

// Graceful shutdown
process.on('SIGINT', () => {
  console.log('\n🛑 Shutting down HappyPaws API Server...');
  process.exit(0);
});
