package org.example;

import org.example.model.LibraryBranch;
import org.example.model.Patron;
import org.example.observer.PatronNotificationObserver;
import org.example.service.LibraryService;
import org.example.strategy.AuthorSearchStrategy;
import org.example.strategy.ISBNSearchStrategy;
import org.example.strategy.TitleSearchStrategy;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        LibraryService libraryService = new LibraryService();
        libraryService.getNotificationService().registerObserver(new PatronNotificationObserver());
        seedData(libraryService);
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1":
                        addBranch(libraryService);
                        break;
                    case "2":
                        addBook(libraryService);
                        break;
                    case "3":
                        removeBook(libraryService);
                        break;
                    case "4":
                        updateBook(libraryService);
                        break;
                    case "5":
                        searchBooks(libraryService);
                        break;
                    case "6":
                        addPatron(libraryService);
                        break;
                    case "7":
                        updatePatron(libraryService);
                        break;
                    case "8":
                        checkoutBook(libraryService);
                        break;
                    case "9":
                        returnBook(libraryService);
                        break;
                    case "10":
                        inventoryStatus(libraryService);
                        break;
                    case "11":
                        transferBook(libraryService);
                        break;
                    case "12":
                        reserveBook(libraryService);
                        break;
                    case "13":
                        fulfillReservation(libraryService);
                        break;
                    case "14":
                        recommendations(libraryService);
                        break;
                    case "15":
                        borrowingHistory(libraryService);
                        break;
                    case "16":
                        addPreference(libraryService);
                        break;
                    case "17":
                        listBranches(libraryService);
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("1. Add Branch");
        System.out.println("2. Add Book");
        System.out.println("3. Remove Book");
        System.out.println("4. Update Book");
        System.out.println("5. Search Books");
        System.out.println("6. Add Patron");
        System.out.println("7. Update Patron");
        System.out.println("8. Checkout Book");
        System.out.println("9. Return Book");
        System.out.println("10. Inventory Status");
        System.out.println("11. Transfer Book");
        System.out.println("12. Reserve Book");
        System.out.println("13. Fulfill Reservation");
        System.out.println("14. Recommendations");
        System.out.println("15. Borrowing History");
        System.out.println("16. Add Patron Preference");
        System.out.println("17. List Branches");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void seedData(LibraryService libraryService) {
        LibraryBranch branch1 = new LibraryBranch("BR001", "Central Library", "123 Main St");
        LibraryBranch branch2 = new LibraryBranch("BR002", "North Branch", "456 North Ave");
        libraryService.addBranch(branch1);
        libraryService.addBranch(branch2);
        libraryService.addBook("The Great Gatsby", "F. Scott Fitzgerald", "ISBN001", 1925, "BR001");
        libraryService.addBook("To Kill a Mockingbird", "Harper Lee", "ISBN002", 1960, "BR001");
        libraryService.addBook("1984", "George Orwell", "ISBN003", 1949, "BR001");
        libraryService.addBook("Pride and Prejudice", "Jane Austen", "ISBN004", 1813, "BR002");
        libraryService.addBook("The Catcher in the Rye", "J.D. Salinger", "ISBN005", 1951, "BR002");
        libraryService.addPatron("P001", "John Doe", "john@example.com", "123-456-7890");
        libraryService.addPatron("P002", "Jane Smith", "jane@example.com", "987-654-3210");
        Patron patron1 = libraryService.getPatron("P001");
        patron1.addPreference("Fiction");
        patron1.addPreference("Classic");
    }

    private static void addBranch(LibraryService libraryService) {
        System.out.print("Branch ID: ");
        String id = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        libraryService.addBranch(new LibraryBranch(id, name, address));
        System.out.println("Branch added");
    }

    private static void addBook(LibraryService libraryService) {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Publication Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        libraryService.addBook(title, author, isbn, year, branchId);
        System.out.println("Book added");
    }

    private static void removeBook(LibraryService libraryService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        libraryService.removeBook(isbn, branchId);
        System.out.println("Book removed");
    }

    private static void updateBook(LibraryService libraryService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        System.out.print("New Title (leave blank to skip): ");
        String title = scanner.nextLine();
        System.out.print("New Author (leave blank to skip): ");
        String author = scanner.nextLine();
        System.out.print("New Publication Year (leave blank to skip): ");
        String yearInput = scanner.nextLine();
        Integer year = yearInput.isEmpty() ? null : Integer.parseInt(yearInput);
        libraryService.updateBook(isbn, branchId, title.isEmpty() ? null : title, author.isEmpty() ? null : author, year);
        System.out.println("Book updated");
    }

    private static void searchBooks(LibraryService libraryService) {
        System.out.println("Search by: 1) Title 2) Author 3) ISBN");
        String option = scanner.nextLine();
        switch (option) {
            case "1":
                libraryService.setSearchStrategy(new TitleSearchStrategy());
                break;
            case "2":
                libraryService.setSearchStrategy(new AuthorSearchStrategy());
                break;
            case "3":
                libraryService.setSearchStrategy(new ISBNSearchStrategy());
                break;
            default:
                System.out.println("Invalid option");
                return;
        }
        System.out.print("Query: ");
        String query = scanner.nextLine();
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        List<?> results = libraryService.searchBooks(query, branchId);
        System.out.println("Results: " + results);
    }

    private static void addPatron(LibraryService libraryService) {
        System.out.print("Patron ID: ");
        String id = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        libraryService.addPatron(id, name, email, phone);
        System.out.println("Patron added");
    }

    private static void updatePatron(LibraryService libraryService) {
        System.out.print("Patron ID: ");
        String id = scanner.nextLine();
        System.out.print("New Name (leave blank to skip): ");
        String name = scanner.nextLine();
        System.out.print("New Email (leave blank to skip): ");
        String email = scanner.nextLine();
        System.out.print("New Phone (leave blank to skip): ");
        String phone = scanner.nextLine();
        libraryService.updatePatron(id, name.isEmpty() ? null : name, email.isEmpty() ? null : email, phone.isEmpty() ? null : phone);
        System.out.println("Patron updated");
    }

    private static void checkoutBook(LibraryService libraryService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        System.out.print("Days to return: ");
        int days = Integer.parseInt(scanner.nextLine());
        libraryService.checkoutBook(isbn, patronId, branchId, days);
        System.out.println("Book checked out");
    }

    private static void returnBook(LibraryService libraryService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        libraryService.returnBook(isbn, patronId, branchId);
        System.out.println("Book returned");
    }

    private static void inventoryStatus(LibraryService libraryService) {
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        Map<String, Integer> status = libraryService.getInventoryStatus(branchId);
        System.out.println("Inventory: " + status);
    }

    private static void transferBook(LibraryService libraryService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("From Branch ID: ");
        String from = scanner.nextLine();
        System.out.print("To Branch ID: ");
        String to = scanner.nextLine();
        libraryService.transferBook(isbn, from, to);
        System.out.println("Book transferred");
    }

    private static void reserveBook(LibraryService libraryService) {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        System.out.print("Branch ID: ");
        String branchId = scanner.nextLine();
        String reservationId = libraryService.reserveBook(isbn, patronId, branchId);
        System.out.println("Reservation created: " + reservationId);
    }

    private static void fulfillReservation(LibraryService libraryService) {
        System.out.print("Reservation ID: ");
        String reservationId = scanner.nextLine();
        libraryService.fulfillReservation(reservationId);
        System.out.println("Reservation fulfilled");
    }

    private static void recommendations(LibraryService libraryService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        List<?> recs = libraryService.getRecommendations(patronId);
        System.out.println("Recommendations: " + recs);
    }

    private static void borrowingHistory(LibraryService libraryService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        List<?> history = libraryService.getPatronBorrowingHistory(patronId);
        System.out.println("Borrowing History: " + history);
    }

    private static void addPreference(LibraryService libraryService) {
        System.out.print("Patron ID: ");
        String patronId = scanner.nextLine();
        Patron patron = libraryService.getPatron(patronId);
        if (patron == null) {
            System.out.println("Patron not found");
            return;
        }
        System.out.print("Preference: ");
        String preference = scanner.nextLine();
        patron.addPreference(preference);
        System.out.println("Preference added");
    }

    private static void listBranches(LibraryService libraryService) {
        System.out.println("Branches:");
        for (LibraryBranch branch : libraryService.getBranches().values()) {
            System.out.println(branch.getBranchId() + " - " + branch.getName() + " (" + branch.getAddress() + ")");
        }
        System.out.println("Existing branches are referenced by ID during operations");
    }
}
