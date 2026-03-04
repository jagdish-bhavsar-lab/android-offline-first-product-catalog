Perfect. Below is a **professional, recruiter-grade README** tailored for your project and experience level.

You can copy this directly into `README.md`.

---

# 🚀 Android Offline-First Product Catalog

A production-grade **Offline-First Product Catalog App** built using modern Android architecture principles including **Clean Architecture, Paging 3, RemoteMediator, Room, Kotlin Flow, and Jetpack Compose**.

This project demonstrates scalable architecture, reactive state management, and real-world pagination with offline caching.

---

## 📱 Features

* ✅ Infinite scrolling using Paging 3
* ✅ Offline-first architecture (Room as Single Source of Truth)
* ✅ RemoteMediator integration
* ✅ Pull-to-refresh
* ✅ Reactive search with debounce (Flow + flatMapLatest)
* ✅ Image loading with Coil
* ✅ Product detail screen
* ✅ Error handling + Retry
* ✅ Multi-module clean architecture

---

## 🏗 Architecture Overview

This project follows a **multi-module clean architecture** approach:

```
app
│
├── feature-catalog (UI + ViewModel)
├── data (Room, Retrofit, RemoteMediator)
├── domain (UseCases + Repository contracts)
└── core (shared utilities)
```

### Data Flow

```
User Input
   ↓
ViewModel (Flow + debounce)
   ↓
Pager
   ↓
RemoteMediator
   ↓
Network (Retrofit)
   ↓
Room Database
   ↓
PagingSource
   ↓
UI (Compose)
```

Room acts as the **Single Source of Truth**.

---

## 🔥 Key Technical Highlights

### Offline-First Design

* UI never consumes network responses directly
* All network responses are persisted in Room
* UI observes database via PagingSource
* Works offline with cached data

---

### Paging 3 + RemoteMediator

* Supports refresh & append
* Handles pagination keys
* Automatic retry support
* LoadState-based UI feedback

---

### Reactive Search (Flow Mastery)

* `MutableStateFlow` for query
* `debounce(300ms)`
* `flatMapLatest` to cancel previous requests
* Automatic Pager recreation

---

### Structured Concurrency

* `viewModelScope`
* Cancellation-aware flows
* No GlobalScope
* Proper coroutine lifecycle usage

---

### Error Handling

* Differentiates:

  * Network errors
  * Server errors
  * Unexpected errors
* Clean UI-friendly messaging

---

## 🛠 Tech Stack

* Kotlin
* Jetpack Compose
* Paging 3
* RemoteMediator
* Room
* Retrofit
* Coil
* Kotlin Flow
* Coroutines

---

## 📸 Screenshots

| Product List                  | Detail Screen                     | Offline State                       |
| ----------------------------- | --------------------------------- | ----------------------------------- |
| ![List](screenshots/list.png) | ![Detail](screenshots/detail.png) | ![Offline](screenshots/offline.png) |

---

## 📦 Why This Project?

This project is built to demonstrate:

* Clean separation of concerns
* Scalable modular architecture
* Real-world pagination
* Offline resiliency
* Reactive UI updates
* Production-level architecture patterns

This is not a demo CRUD app — it reflects real-world Android app structure.

---

## 🚀 How to Run

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle
4. Run on emulator or device (Min SDK 26)

API used:
[https://dummyjson.com/](https://dummyjson.com/)

---

## 🧠 Future Improvements

* Unit testing for RemoteMediator
* Turbine tests for Flow
* Wishlist persistence
* Improved pagination key handling
* UI animation polish
* Dependency Injection with Hilt

---

## 👨‍💻 Author

Jagdish Bhavsar
Lead Android Engineer

---