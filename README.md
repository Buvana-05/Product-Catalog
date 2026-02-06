# Product Catalog

A full-stack Spring Boot application for managing products, with a clean frontend for adding and viewing products.

## Features
- **Add Products**: Input product details including name, description, price, category, brand, stock quantity, and active status.
- **View Products**: Retrieve product details by ID.
- **Validation**: Product name cannot contain numbers, price must be greater than 0, and required fields are enforced.
- **Category-Based ID Generation**: Automatic product ID generation based on category.
- **Frontend Feedback**: Success and error messages displayed dynamically in the UI.

## Product Categories & ID Format

Each product ID is generated automatically based on its category:

 Category | Prefix | Example ID | 
|----------|-------------|-----------------|
| `DRESSES` | DRS | `DRS1` | 
| `ELECTRONICS` | ELC | `ELC1` | 
| `HOME_APPLIANCES` | HAP | `HAP1` | 

IDs are sequential per category.

---

## Validation Rules

### 1. Backend Validation
- Product name is required 
- Product name must not contain numbers
- Price is required
- Price must be greater than 0

### 2. Frontend Validation
- All fields are mandatory
- Price must be positive
- Stock quantity must be non-negative

---

## Getting Started (Local Development)

### 1. Run the Application
From the project root::
```bash
./mvnw spring-boot:run
```
The API will start at `http://localhost:8080`

### 2. Open the Frontend
Open your browser and visit:
```bash
http://localhost:8080/index.html
```
You will see:
- Add Product form
- Get Product by ID section
---

## Deployment Guide(Koyeb)

- Deployed the Docker image on Koyeb.
- Set the service port to 8080.
- No additional environment variables are required.
- Access your app via the Koyeb-generated URL.

---

## API Reference

### `POST /products/add`
Creates a new product.
```json
{
  "name": "Samsung TV",
  "description": "50 inch Smart TV",
  "price": 49999,
  "category": "ELECTRONICS",
  "brand": "Samsung",
  "stockQuantity": 10,
  "active": true
}
```

### `GET /products/{id}`
Fetch a product by ID.

### `Response`
```json
{
  "id": "ELC1",
  "name": "Samsung TV",
  "description": "50 inch Smart TV",
  "price": 49999,
  "category": "ELECTRONICS",
  "brand": "Samsung",
  "stockQuantity": 10,
  "active": true
}
```
