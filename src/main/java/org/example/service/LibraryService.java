package org.example.service;

import org.example.factory.BookFactory;
import org.example.factory.PatronFactory;
import org.example.model.*;
import org.example.observer.ReservationNotificationService;
import org.example.observer.Subject;
import org.example.strategy.SearchStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class LibraryService {
    private static final Logger logger = LoggerFactory.getLogger(LibraryService.class);
    
    private Map<String, LibraryBranch> branches;
    private Map<String, Patron> patrons;
    private Map<String, Reservation> reservations;
    private SearchStrategy searchStrategy;
    private Subject notificationService;
    private RecommendationService recommendationService;
    private int reservationCounter;

    public LibraryService() {
        this.branches = new HashMap<>();
        this.patrons = new HashMap<>();
        this.reservations = new HashMap<>();
        this.notificationService = new ReservationNotificationService();
        this.recommendationService = new RecommendationService();
        this.reservationCounter = 1;
        logger.info("LibraryService initialized");
    }

    public void addBranch(LibraryBranch branch) {
        branches.put(branch.getBranchId(), branch);
        logger.info("Branch added: {} - {}", branch.getBranchId(), branch.getName());
    }

    public LibraryBranch getBranch(String branchId) {
        return branches.get(branchId);
    }

    public void addBook(String title, String author, String isbn, int publicationYear, String branchId) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            throw new IllegalArgumentException("Branch not found: " + branchId);
        }
        
        Book book = BookFactory.createBook(title, author, isbn, publicationYear, branchId);
        branches.get(branchId).addBook(book);
        logger.info("Book added: {} at branch {}", isbn, branchId);
    }

    public void removeBook(String isbn, String branchId) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            throw new IllegalArgumentException("Branch not found: " + branchId);
        }
        
        LibraryBranch branch = branches.get(branchId);
        Book book = branch.getBook(isbn);
        
        if (book != null && !book.isAvailable()) {
            logger.warn("Cannot remove book {} - it is currently borrowed", isbn);
            throw new IllegalStateException("Cannot remove book that is currently borrowed");
        }
        
        branch.removeBook(isbn);
        logger.info("Book removed: {} from branch {}", isbn, branchId);
    }

    public void updateBook(String isbn, String branchId, String title, String author, Integer publicationYear) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            throw new IllegalArgumentException("Branch not found: " + branchId);
        }
        
        Book book = branches.get(branchId).getBook(isbn);
        if (book == null) {
            logger.error("Book not found: {} at branch {}", isbn, branchId);
            throw new IllegalArgumentException("Book not found");
        }
        
        if (title != null) book.setTitle(title);
        if (author != null) book.setAuthor(author);
        if (publicationYear != null) book.setPublicationYear(publicationYear);
        
        logger.info("Book updated: {} at branch {}", isbn, branchId);
    }

    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
        logger.info("Search strategy set to: {}", strategy.getClass().getSimpleName());
    }

    public List<Book> searchBooks(String query, String branchId) {
        if (searchStrategy == null) {
            logger.warn("No search strategy set, using default title search");
            searchStrategy = new org.example.strategy.TitleSearchStrategy();
        }
        
        LibraryBranch branch = branches.get(branchId);
        if (branch == null) {
            logger.error("Branch not found: {}", branchId);
            return new ArrayList<>();
        }
        
        List<Book> allBooks = new ArrayList<>(branch.getBooks().values());
        List<Book> results = searchStrategy.search(allBooks, query);
        logger.info("Search for '{}' at branch {} returned {} results", query, branchId, results.size());
        return results;
    }

    public void addPatron(String patronId, String name, String email, String phoneNumber) {
        Patron patron = PatronFactory.createPatron(patronId, name, email, phoneNumber);
        patrons.put(patronId, patron);
        logger.info("Patron added: {}", patronId);
    }

    public Patron getPatron(String patronId) {
        return patrons.get(patronId);
    }

    public void updatePatron(String patronId, String name, String email, String phoneNumber) {
        Patron patron = patrons.get(patronId);
        if (patron == null) {
            logger.error("Patron not found: {}", patronId);
            throw new IllegalArgumentException("Patron not found");
        }
        
        if (name != null) patron.setName(name);
        if (email != null) patron.setEmail(email);
        if (phoneNumber != null) patron.setPhoneNumber(phoneNumber);
        
        logger.info("Patron updated: {}", patronId);
    }

    public List<BorrowingRecord> getPatronBorrowingHistory(String patronId) {
        Patron patron = patrons.get(patronId);
        if (patron == null) {
            logger.error("Patron not found: {}", patronId);
            return new ArrayList<>();
        }
        
        return patron.getBorrowingHistory();
    }

    public void checkoutBook(String isbn, String patronId, String branchId, int daysToReturn) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            throw new IllegalArgumentException("Branch not found");
        }
        
        if (!patrons.containsKey(patronId)) {
            logger.error("Patron not found: {}", patronId);
            throw new IllegalArgumentException("Patron not found");
        }
        
        LibraryBranch branch = branches.get(branchId);
        Book book = branch.getBook(isbn);
        
        if (book == null) {
            logger.error("Book not found: {} at branch {}", isbn, branchId);
            throw new IllegalArgumentException("Book not found");
        }
        
        if (!book.isAvailable()) {
            logger.warn("Book {} is not available for checkout", isbn);
            throw new IllegalStateException("Book is not available");
        }
        
        Patron patron = patrons.get(patronId);
        if (patron.getCurrentBorrowedBooks().size() >= 5) {
            logger.warn("Patron {} has reached maximum borrowing limit", patronId);
            throw new IllegalStateException("Maximum borrowing limit reached");
        }
        
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(daysToReturn);
        
        book.setAvailable(false);
        book.setBorrowedBy(patronId);
        book.setDueDate(dueDate);
        
        BorrowingRecord record = new BorrowingRecord(isbn, patronId, borrowDate, dueDate, branchId);
        patron.addBorrowingRecord(record);
        patron.addBorrowedBook(isbn);
        
        logger.info("Book {} checked out to patron {} at branch {}", isbn, patronId, branchId);
    }

    public void returnBook(String isbn, String patronId, String branchId) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            throw new IllegalArgumentException("Branch not found");
        }
        
        if (!patrons.containsKey(patronId)) {
            logger.error("Patron not found: {}", patronId);
            throw new IllegalArgumentException("Patron not found");
        }
        
        LibraryBranch branch = branches.get(branchId);
        Book book = branch.getBook(isbn);
        
        if (book == null) {
            logger.error("Book not found: {} at branch {}", isbn, branchId);
            throw new IllegalArgumentException("Book not found");
        }
        
        if (book.isAvailable()) {
            logger.warn("Book {} is already available", isbn);
            throw new IllegalStateException("Book is already available");
        }
        
        if (!patronId.equals(book.getBorrowedBy())) {
            logger.warn("Book {} is not borrowed by patron {}", isbn, patronId);
            throw new IllegalStateException("Book is not borrowed by this patron");
        }
        
        Patron patron = patrons.get(patronId);
        BorrowingRecord record = patron.getBorrowingHistory().stream()
            .filter(r -> r.getIsbn().equals(isbn) && r.getReturnDate() == null)
            .findFirst()
            .orElse(null);
        
        if (record != null) {
            record.setReturnDate(LocalDate.now());
        }
        
        book.setAvailable(true);
        book.setBorrowedBy(null);
        book.setDueDate(null);
        patron.removeBorrowedBook(isbn);
        
        checkReservations(isbn, branchId);
        
        logger.info("Book {} returned by patron {} at branch {}", isbn, patronId, branchId);
    }

    public Map<String, Integer> getInventoryStatus(String branchId) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            return new HashMap<>();
        }
        
        LibraryBranch branch = branches.get(branchId);
        Map<String, Book> books = branch.getBooks();
        
        int available = 0;
        int borrowed = 0;
        
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                available++;
            } else {
                borrowed++;
            }
        }
        
        Map<String, Integer> status = new HashMap<>();
        status.put("total", books.size());
        status.put("available", available);
        status.put("borrowed", borrowed);
        
        logger.info("Inventory status for branch {}: Total={}, Available={}, Borrowed={}", 
            branchId, books.size(), available, borrowed);
        
        return status;
    }

    public void transferBook(String isbn, String fromBranchId, String toBranchId) {
        if (!branches.containsKey(fromBranchId) || !branches.containsKey(toBranchId)) {
            logger.error("One or both branches not found: {} -> {}", fromBranchId, toBranchId);
            throw new IllegalArgumentException("Branch not found");
        }
        
        LibraryBranch fromBranch = branches.get(fromBranchId);
        LibraryBranch toBranch = branches.get(toBranchId);
        
        Book book = fromBranch.getBook(isbn);
        if (book == null) {
            logger.error("Book not found: {} at branch {}", isbn, fromBranchId);
            throw new IllegalArgumentException("Book not found");
        }
        
        if (!book.isAvailable()) {
            logger.warn("Cannot transfer book {} - it is currently borrowed", isbn);
            throw new IllegalStateException("Cannot transfer book that is currently borrowed");
        }
        
        fromBranch.removeBook(isbn);
        book.setBranchId(toBranchId);
        toBranch.addBook(book);
        
        logger.info("Book {} transferred from branch {} to branch {}", isbn, fromBranchId, toBranchId);
    }

    public String reserveBook(String isbn, String patronId, String branchId) {
        if (!branches.containsKey(branchId)) {
            logger.error("Branch not found: {}", branchId);
            throw new IllegalArgumentException("Branch not found");
        }
        
        if (!patrons.containsKey(patronId)) {
            logger.error("Patron not found: {}", patronId);
            throw new IllegalArgumentException("Patron not found");
        }
        
        LibraryBranch branch = branches.get(branchId);
        Book book = branch.getBook(isbn);
        
        if (book == null) {
            logger.error("Book not found: {} at branch {}", isbn, branchId);
            throw new IllegalArgumentException("Book not found");
        }
        
        if (book.isAvailable()) {
            logger.warn("Book {} is available, no reservation needed", isbn);
            throw new IllegalStateException("Book is available, no reservation needed");
        }
        
        String reservationId = "RES-" + reservationCounter++;
        Reservation reservation = new Reservation(reservationId, isbn, patronId, branchId, LocalDate.now());
        reservations.put(reservationId, reservation);
        
        logger.info("Reservation created: {} for book {} by patron {}", reservationId, isbn, patronId);
        return reservationId;
    }

    private void checkReservations(String isbn, String branchId) {
        List<Reservation> pendingReservations = reservations.values().stream()
            .filter(r -> r.getIsbn().equals(isbn) && 
                        r.getBranchId().equals(branchId) && 
                        !r.isFulfilled())
            .sorted(Comparator.comparing(Reservation::getReservationDate))
            .collect(Collectors.toList());
        
        if (!pendingReservations.isEmpty()) {
            Reservation firstReservation = pendingReservations.get(0);
            notificationService.notifyObservers(firstReservation);
        }
    }

    public void fulfillReservation(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation == null) {
            logger.error("Reservation not found: {}", reservationId);
            throw new IllegalArgumentException("Reservation not found");
        }
        
        if (reservation.isFulfilled()) {
            logger.warn("Reservation {} is already fulfilled", reservationId);
            throw new IllegalStateException("Reservation is already fulfilled");
        }
        
        LibraryBranch branch = branches.get(reservation.getBranchId());
        Book book = branch.getBook(reservation.getIsbn());
        
        if (book == null || !book.isAvailable()) {
            logger.warn("Book {} is not available for reservation {}", reservation.getIsbn(), reservationId);
            throw new IllegalStateException("Book is not available");
        }
        
        reservation.setFulfilled(true);
        logger.info("Reservation {} fulfilled", reservationId);
    }

    public List<Book> getRecommendations(String patronId) {
        if (!patrons.containsKey(patronId)) {
            logger.error("Patron not found: {}", patronId);
            throw new IllegalArgumentException("Patron not found");
        }
        
        Patron patron = patrons.get(patronId);
        List<Book> allBooks = new ArrayList<>();
        
        for (LibraryBranch branch : branches.values()) {
            allBooks.addAll(branch.getBooks().values());
        }
        
        return recommendationService.generateRecommendations(patron, allBooks, patrons);
    }

    public Subject getNotificationService() {
        return notificationService;
    }

    public Map<String, LibraryBranch> getBranches() {
        return new HashMap<>(branches);
    }

    public List<Reservation> getReservations(String patronId) {
        return reservations.values().stream()
            .filter(r -> r.getPatronId().equals(patronId))
            .collect(Collectors.toList());
    }
}

