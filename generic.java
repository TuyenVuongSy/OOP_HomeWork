import java.util.Optional;

class Block<T> {
    private T item;

    public void addItem(T item) {
        if (this.item == null) {
            this.item = item;
            System.out.println("-> Đã thêm 1 '" + item.getClass().getSimpleName() + "' vào khối.");
        } else {
            System.out.println("-> LỖI: Khối đã đầy, không thể thêm!");
        }
    }

    public T takeItem() {
        if (this.item != null) {
            T tempItem = this.item;
            this.item = null;
            System.out.println("-> Đã lấy 1 '" + tempItem.getClass().getSimpleName() + "' ra khỏi khối.");
            return tempItem;
        } else {
            System.out.println("-> LỖI: Khối đang rỗng!");
            return null;
        }
    }

    public void showItemInfo() {
        if (this.item != null) {
            System.out.println("Thông tin hàng trong khối: " + item.toString());
        } else {
            System.out.println("Thông tin: Khối đang rỗng.");
        }
    }
}

class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Sách [Tựa đề: " + title + ", Tác giả: " + author + "]";
    }
}

class Phone {
    private String model;
    private int storageGB;

    public Phone(String model, int storageGB) {
        this.model = model;
        this.storageGB = storageGB;
    }

    @Override
    public String toString() {
        return "Điện thoại [Model: " + model + ", Dung lượng: " + storageGB + "GB]";
    }
}

class Food {
    private String name;
    private String expiryDate;

    public Food(String name, String expiryDate) {
        this.name = name;
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "Thực phẩm [Tên: " + name + ", HSD: " + expiryDate + "]";
    }
}

public class generic {
    public static void main(String[] args) {
        System.out.println("--- Quản lý Khối Sách ---");
        Block<Book> bookBlock = new Block<>();

        Book harryPotter = new Book("Harry Potter và Hòn đá Phù thủy", "J.K. Rowling");
        bookBlock.addItem(harryPotter);
        bookBlock.showItemInfo();

        System.out.println("\n--- Quản lý Khối Điện thoại ---");
        Block<Phone> phoneBlock = new Block<>();
        Phone iPhone = new Phone("iPhone 15 Pro", 256);
        phoneBlock.addItem(iPhone);
        phoneBlock.showItemInfo();

        System.out.println("\n--- Quản lý Khối Thực phẩm ---");
        Block<Food> foodBlock = new Block<>();
        Food banhMi = new Food("Bánh mì", "25/12/2025");
        foodBlock.addItem(banhMi);
        foodBlock.showItemInfo();

        System.out.println("\n--- Thử nghiệm tính an toàn kiểu (Type Safety) ---");

        System.out.println("Đã thử thêm iPhone vào khối Sách. Trình biên dịch sẽ báo lỗi!");

        System.out.println("\n--- Thử lấy hàng ra ---");
        // 5. Lấy hàng ra
        Book retrievedBook = bookBlock.takeItem();
        System.out.println("Hàng vừa lấy ra là: " + retrievedBook);
        bookBlock.showItemInfo();
    }
}