# Coil Image Loading – Jetpack Compose

A practical Android example demonstrating how to load and display remote images using **Coil 3** with Jetpack Compose.

The project explores image loading, visual transformations, loading indicators, and error handling using Coil's Compose integration.

## ✨ Features

- **Remote Image Loading:** Load images from URLs using Coil 3.
- **Crossfade Animation:** Apply smooth crossfade transitions when images are loaded.
- **Loading State:** Display a circular progress indicator while an image is loading.
- **Error Handling:** Show a fallback image when image loading fails.
- **Image Transformations:**
  - Grayscale effect.
  - Rounded corners.
  - Circular cropping.
  - Blur effect.
- **Jetpack Compose:** Build the UI using modern declarative Android UI components.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Jetpack Compose | Declarative UI development |
| Material 3 | UI components |
| Coil 3 | Asynchronous image loading |
| Kotlin Coroutines | Asynchronous operations |
| Gradle Kotlin DSL | Build configuration |

## 📦 Dependencies

The project uses the following main libraries:

```kotlin
// Coil Compose integration
implementation(libs.coil.compose)

// Network image loading with OkHttp
implementation(libs.coil.kt.coil.network.okhttp)

// Image transformations
implementation(libs.transformations)
```

## 🖼️ Implementation

The example uses `rememberAsyncImagePainter` to load remote images and monitor their loading states.

### Image Request

```kotlin
val painter = rememberAsyncImagePainter(
    model = ImageRequest.Builder(context)
        .data(imageUrl)
        .crossfade(1000)
        .transformations(
            GrayscaleTransformation(),
            RoundedCornersTransformation(radius = 50f),
            BlurTransformation(context)
        )
        .build(),
    placeholder = painterResource(R.drawable.ic_launcher_foreground),
    error = painterResource(R.drawable.ic_error),
    contentScale = ContentScale.FillWidth
)
```

### Loading State Handling

The image painter exposes different states
