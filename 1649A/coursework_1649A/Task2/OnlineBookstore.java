import java.util.ArrayList; // Import ArrayList

/**
 * OnlineBookstore.java
 * Demo illustrating the usage of:
 *  - Queue (FIFO) to manage pending orders
 *  - Stack (LIFO) to store action history
 *  - QuickSort to sort books within an order
 *  - Binary Search to find orders by ID
 */
public class OnlineBookstore {
  // Auto-increment ID counter, starting from 1
    static int orderCounter = 1;
  // Function to generate order codes in the format O0001, O0002, ...
    public static String generateOrderId() {
        return String.format("O%04d", orderCounter++);
    }

    // ---------- Book Class ----------
    static class Book {
        String title;   // Book title
        String author;  // Author
        int quantity;   // book quantity

        // Book constructor
        public Book(String title, String author, int quantity) {
            this.title = title;
            this.author = author;
            this.quantity = quantity;
        }

        // Display book information
        public String toString() {
            return "\"" + title + "\" by " + author + " (Qty: " + quantity + ")";
        }
    }

    // ---------- Order Class ----------
    static class Order {
        String orderId;       // Order ID  
        String customerName;    // Customer name
        String shippingAddress; // Shipping address
        ArrayList<Book> books;  // List of books in the order

        // Constructor to initialize an order
        public Order(String orderId, String customerName, String shippingAddress) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.shippingAddress = shippingAddress;
            this.books = new ArrayList<>(); // Initialize an empty book list
        }

        // Add a book to the order
        public void addBook(String title, String author, int quantity) {
            books.add(new Book(title, author, quantity));
        }

        // Display order information (multi-line format)
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Order ").append(orderId).append("\n")
              .append("  Customer: ").append(customerName).append("\n")
              .append("  Address: ").append(shippingAddress).append("\n")
              .append("  Books:\n");
            for (Book b : books) {
                sb.append("    - ").append(b).append("\n");
            }
            return sb.toString();
        }
    }

    // ---------- Queue (FIFO) ----------
    static class OrderQueue {
        // Node used to implement a Linked List
        private static class Node {
            Order order;
            Node next;
            Node(Order order) { this.order = order; }
        }

        private Node front, rear; // Front and rear pointers of the queue

        public void enqueue(Order order) {
            Node node = new Node(order);
            if (rear == null) {  // If the queue is empty
                front = rear = node;
            } else { 
                rear.next = node;
                rear = node;
            }
        }
        // Dequeue the front order for processing
        public Order dequeue() {
            if (front == null) return null;  // If empty, return null
            Order result = front.order;
            front = front.next;
            if (front == null) rear = null;  // If no elements remain, reset
            return result;
        }

        public boolean isEmpty() {  // Check if the queue is empty
            return front == null;
        }
    }

    // ---------- Stack (LIFO) ----------
    static class HistoryStack {
        // Node used for stack
        private static class Node {
            String action;  // Store action string
            Node next;
            Node(String action) { this.action = action; }
        }

        private Node top;  // Top element of the stack
        // Push a new action onto the stack
        public void push(String action) {
            Node node = new Node(action);
            node.next = top;
            top = node;
        }
        // Pop the top action from the stack
        public String pop() {
            if (top == null) return null;
            String action = top.action;
            top = top.next;
            return action;
        }
        // Peek the top action without removing it
        public String peek() {
            return (top == null) ? null : top.action;
        }
    }

    // ---------- QuickSort ----------
    static class BookSorter {
        // Public method to call quickSort
        public static void quickSort(ArrayList<Book> list) {
            quickSort(list, 0, list.size() - 1);
        }
        // Recursive QuickSort
        private static void quickSort(ArrayList<Book> list, int low, int high) {
            if (low < high) {
                int p = partition(list, low, high);  // Find pivot position
                quickSort(list, low, p - 1);  // Sort left side
                quickSort(list, p + 1, high);  // Sort right side
            }
        }
        // Partition function
        private static int partition(ArrayList<Book> list, int low, int high) {
            Book pivot = list.get(high);  // Choose the last element as pivot
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (list.get(j).title.compareToIgnoreCase(pivot.title) <= 0) {
                    i++;
                    swap(list, i, j);
                }
            }
            swap(list, i + 1, high);
            return i + 1;
        }
        // Swap two elements
        private static void swap(ArrayList<Book> list, int a, int b) {
            Book tmp = list.get(a);
            list.set(a, list.get(b));
            list.set(b, tmp);
        }
    }

    // ---------- Binary Search ----------
    static class OrderSearch {
        // Search for an order by ID in the sorted list
        public static int binarySearchById(ArrayList<Order> orders, String targetId) {
            int low = 0, high = orders.size() - 1;
            while (low <= high) {
                int mid = (low + high) / 2;  // Find the middle index
                String midId = orders.get(mid).orderId;
                int cmp = midId.compareTo(targetId);
                if (cmp == 0) return mid;   // Found
                if (cmp < 0) low = mid + 1;  // Search on the right side
                else high = mid - 1;  // Search on the left side
            }
            return -1;  // Not found
        }
    }

    // ---------- Main ----------
    public static void main(String[] args) {
        OrderQueue queue = new OrderQueue();  // Create a queue to manage orders
        HistoryStack history = new HistoryStack();  // Create a stack to store history
        ArrayList<Order> orderList = new ArrayList<>();  // Order list

        // Create Order 1
        Order order1 = new Order(generateOrderId(), "John Smith", "123 Main Street, New York, NY, USA");
        order1.addBook("Effective Java", "Joshua Bloch", 2);
        order1.addBook("Clean Code", "Robert C. Martin", 1);

        // Create Order 2
        Order order2 = new Order(generateOrderId(), "Emily Johnson", "45 High Road, London, UK");
        order2.addBook("Refactoring", "Martin Fowler", 1);
        order2.addBook("Design Patterns", "Erich Gamma", 3);

        // Create Order 3
        Order order3 = new Order(generateOrderId(), "Michael Brown", "78 Orchard Lane, Sydney, Australia");
        order3.addBook("Algorithms", "Robert Sedgewick", 2);
        order3.addBook("The Pragmatic Programmer", "Andrew Hunt", 1);

        // Enqueue 3 orders into the queue
        queue.enqueue(order1);
        queue.enqueue(order2);
        queue.enqueue(order3);

        // Process orders
        while (!queue.isEmpty()) {
            Order currentOrder = queue.dequeue();  // Dequeue an order
            BookSorter.quickSort(currentOrder.books);  // Sort books in the order
            orderList.add(currentOrder);  // Save to the processed orders list
            history.push("Processed order " + currentOrder.orderId);  // Record into history
        }

        // Print all processed orders
        System.out.println("\n=== Processed Orders ===");
        for (Order ord : orderList) {
            System.out.println(ord);
        }

        // View the most recent action in the stack
        System.out.println("Last action: " + history.peek());

        // Search for an order by ID using Binary Search
        String targetId = "O0002";
        int idx = OrderSearch.binarySearchById(orderList, targetId);
        if (idx != -1) {
            System.out.println("Found: " + orderList.get(idx));
        } else {
            System.out.println("Order not found: " + targetId);
        }
    }
}
