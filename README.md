# SmartAgri

Java-17 Spring Boot app using a local Ollama AI model to analyze soil & crop data and recommend irrigation and fertilizer.

## Features
- Put in soil parameters (moisture, temperature, pH, sunlight, crop)
- Optional field image for context
- In‑memory history of analyses

## Prerequisites
- Java 17+
- Maven 3.6
- Ollama (default endpoint at: http://localhost:11434)
- Gemma 3 12B downloaded on Ollama

## Config
- Edit src/main/resources/application.properties for your Ollama settings if it differs

## API
### `POST /analyze`

Analyze soil and crop data (with optional image) and get a growing recommendation.

- **Content-Type:** `multipart/form-data`
- **Fields:**
  | Name        | Type     | Description                                   |
  | ----------- | -------- | --------------------------------------------- |
  | `moisture`  | number   | Soil moisture level (%)                       |
  | `temperature` | number | Soil temperature (°C)                         |
  | `ph`        | number   | Soil pH                                       |
  | `sunlight`  | number   | Sunlight hours per day                        |
  | `crop`      | string   | Crop type (e.g. `"corn"`, `"wheat"`, etc.)    |
  | `image`     | file     | *Optional* photo of the soil/crop              |

- **Response:** `application/json`

  ```json
  {
    "recommendation": "..."
  }

### `GET /history`

Retrieve a list of past analyses with their input data and recommendations.

- **Response:** `application/json`

  ```json
  [
    {
      "timestamp": 1690886100000,
      "moisture": 30,
      "temperature": 25,
      "ph": 6.5,
      "sunlight": 8,
      "crop": "corn",
      "recommendation": "..."
    },
    {
      "timestamp": 1690962500000,
      "moisture": 45,
      "temperature": 22,
      "ph": 6.8,
      "sunlight": 6,
      "crop": "wheat",
      "recommendation": "..."
    }
    // ...
  ]
