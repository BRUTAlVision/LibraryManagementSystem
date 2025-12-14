# Library Management System

A comprehensive Java-based Library Management System that demonstrates Object-Oriented Programming principles, SOLID design principles, and design patterns.


## Class Diagram

### Main Classes

```
Book
├── title (String)
├── author (String)
├── isbn (String)
├── publicationYear (int)
├── branchId (String)
├── isAvailable (boolean)
├── dueDate (LocalDate)
└── borrowedBy (String)

Patron
├── patronId (String)
├── name (String)
├── email (String)
├── phoneNumber (String)
├── borrowingHistory (List)
├── currentBorrowedBooks (List)
└── preferences (List)

LibraryBranch
├── branchId (String)
├── name (String)
├── address (String)
└── books (Map)

BorrowingRecord
├── isbn (String)
├── patronId (String)
├── borrowDate (LocalDate)
├── dueDate (LocalDate)
├── returnDate (LocalDate)
└── branchId (String)

Reservation
├── reservationId (String)
├── isbn (String)
├── patronId (String)
├── branchId (String)
├── reservationDate (LocalDate)
├── isNotified (boolean)
└── isFulfilled (boolean)
```

### Factory Pattern Classes

```
BookFactory
└── createBook() → Book

PatronFactory
└── createPatron() → Patron
```

### Strategy Pattern Classes

```
SearchStrategy (Interface)
└── search()

TitleSearchStrategy implements SearchStrategy
└── search()

AuthorSearchStrategy implements SearchStrategy
└── search()

ISBNSearchStrategy implements SearchStrategy
└── search()
```

### Observer Pattern Classes

```
Subject (Interface)
├── registerObserver()
├── removeObserver()
└── notifyObservers()

Observer (Interface)
└── update()

ReservationNotificationService implements Subject
├── observers (List)
├── registerObserver()
├── removeObserver()
└── notifyObservers()

PatronNotificationObserver implements Observer
└── update()
```

### Service Classes

```
LibraryService
├── branches (Map)
├── patrons (Map)
├── reservations (Map)
├── searchStrategy
├── notificationService
└── recommendationService

Methods:
├── addBranch()
├── addBook()
├── removeBook()
├── updateBook()
├── searchBooks()
├── addPatron()
├── updatePatron()
├── checkoutBook()
├── returnBook()
├── getInventoryStatus()
├── transferBook()
├── reserveBook()
└── getRecommendations()

RecommendationService
└── generateRecommendations()
```

### Relationships

- LibraryService uses Book, Patron, LibraryBranch, Reservation
- LibraryService uses BookFactory and PatronFactory to create objects
- LibraryService uses SearchStrategy for searching books
- LibraryService uses ReservationNotificationService for notifications
- LibraryService uses RecommendationService for generating recommendations
- Patron has multiple BorrowingRecord objects
- LibraryBranch contains multiple Book objects
- ReservationNotificationService notifies PatronNotificationObserver

