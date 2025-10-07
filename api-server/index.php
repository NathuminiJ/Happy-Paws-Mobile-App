<?php
header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, POST, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type, Authorization, ngrok-skip-browser-warning, User-Agent');

// Handle preflight OPTIONS request
if ($_SERVER['REQUEST_METHOD'] == 'OPTIONS') {
    exit(0);
}

// Sample product data that matches your Android app's Product model
$products = [
    [
        'id' => 1,
        'name' => 'API: Premium Dog Food (Chicken)',
        'price' => '45.99',
        'imageUrl' => 'api_dog_food_1.jpg',
        'description' => 'High-quality premium dog food with real chicken and vegetables'
    ],
    [
        'id' => 2,
        'name' => 'API: Interactive Cat Toy Set',
        'price' => '19.99',
        'imageUrl' => 'api_cat_toy_1.jpg',
        'description' => 'Interactive toy set to keep your cat entertained for hours'
    ],
    [
        'id' => 3,
        'name' => 'API: Professional Grooming Kit',
        'price' => '79.99',
        'imageUrl' => 'api_grooming_kit_1.jpg',
        'description' => 'Complete professional grooming kit for all pet sizes'
    ],
    [
        'id' => 4,
        'name' => 'API: Orthopedic Pet Bed (Large)',
        'price' => '129.99',
        'imageUrl' => 'api_pet_bed_1.jpg',
        'description' => 'Memory foam orthopedic bed for senior pets and large dogs'
    ],
    [
        'id' => 5,
        'name' => 'API: Natural Dental Chews',
        'price' => '24.99',
        'imageUrl' => 'api_dental_chews_1.jpg',
        'description' => 'All-natural dental chews that promote healthy teeth and gums'
    ],
    [
        'id' => 6,
        'name' => 'API: Automatic Water Fountain',
        'price' => '89.99',
        'imageUrl' => 'api_water_fountain_1.jpg',
        'description' => 'Automatic pet water fountain with filtration system'
    ],
    [
        'id' => 7,
        'name' => 'API: Travel Carrier (Medium)',
        'price' => '65.99',
        'imageUrl' => 'api_carrier_1.jpg',
        'description' => 'Comfortable and secure travel carrier for medium-sized pets'
    ],
    [
        'id' => 8,
        'name' => 'API: Vitamin Supplements',
        'price' => '34.99',
        'imageUrl' => 'api_vitamins_1.jpg',
        'description' => 'Essential vitamin supplements for optimal pet health'
    ]
];

// Get the request URI
$request_uri = $_SERVER['REQUEST_URI'];

// Handle API routes
if (strpos($request_uri, '/api/v1/products') !== false) {
    // Format response to match LaravelApiResponse structure
    $response = [
        'success' => true,
        'data' => $products
    ];

    echo json_encode($response, JSON_PRETTY_PRINT);
} elseif (strpos($request_uri, '/health') !== false) {
    echo json_encode([
        'status' => 'OK',
        'message' => 'HappyPaws PHP API Server is running'
    ], JSON_PRETTY_PRINT);
} else {
    // Root endpoint
    echo json_encode([
        'message' => 'HappyPaws PHP API Server',
        'version' => '1.0.0',
        'endpoints' => [
            'products' => '/api/v1/products',
            'health' => '/health'
        ]
    ], JSON_PRETTY_PRINT);
}
?>
