package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
import java.util.Scanner;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        initSampleData();

        while (true) {
            showMenu();
            int choice = readInt();

            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    viewCart();
                    break;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng AIMS. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!");
            }
        }
    }


    private static void initSampleData() {
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f));
        store.addMedia(new Book("Java Programming", "Education", 29.99f));

        CompactDisc cd = new CompactDisc("Chopin Nocturnes", "Music", "Classical", "Rubinstein", 15.0f);
        cd.addTrack(new Track("Nocturne Op.9 No.1", 5));
        cd.addTrack(new Track("Nocturne Op.9 No.2", 4));
        store.addMedia(cd);
    }

    // ===== Đọc dữ liệu từ bàn phím =====

    // Trả về -1 nếu người dùng không nhập số nguyên, để menu báo lựa chọn không hợp lệ
    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Không được để trống!");
        }
    }

    private static int readLength(String prompt) {
        while (true) {
            System.out.print(prompt);
            int length = readInt();
            if (length > 0) {
                return length;
            }
            System.out.println("Độ dài phải là số nguyên lớn hơn 0!");
        }
    }

    private static float readCost() {
        while (true) {
            System.out.print("Nhập giá ($): ");
            try {
                float cost = Float.parseFloat(scanner.nextLine().trim().replace(',', '.'));
                if (cost >= 0 && !Float.isInfinite(cost)) {
                    return cost;
                }
            } catch (NumberFormatException e) {
                // Nhập sai thì báo lỗi bên dưới và hỏi lại
            }
            System.out.println("Giá phải là số không âm!");
        }
    }

    // ===== Menu chính =====

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3: ");
    }

    // ===== Cửa hàng =====

    private static void viewStore() {
        while (true) {
            store.print();
            storeMenu();
            int choice = readInt();

            switch (choice) {
                case 1:
                    seeMediaDetails();
                    break;
                case 2:
                    addMediaToCart();
                    break;
                case 3:
                    playMedia(findInStore("Nhập tiêu đề sản phẩm muốn phát: "));
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See media details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3: ");
    }

    // Trả về null nếu cửa hàng không có sản phẩm này
    private static Media findInStore(String prompt) {
        String title = readText(prompt);
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Không tìm thấy \"" + title + "\" trong cửa hàng.");
        }
        return media;
    }

    private static void seeMediaDetails() {
        Media media = findInStore("Nhập tiêu đề sản phẩm muốn xem: ");
        if (media == null) {
            return;
        }
        System.out.println("ID " + media.getId() + ": " + media.toString());
        if (media instanceof CompactDisc) {
            for (Track track : ((CompactDisc) media).getTracks()) {
                System.out.println("   Track: " + track.getTitle() + " - " + track.getLength() + " mins");
            }
        }
    }

    private static void addMediaToCart() {
        Media media = findInStore("Nhập tiêu đề sản phẩm muốn thêm vào giỏ: ");
        if (media != null) {
            cart.addMedia(media);
        }
    }

    // Chỉ những sản phẩm cài đặt interface Playable (CD, DVD) mới phát được
    private static void playMedia(Media media) {
        if (media == null) {
            return;
        }
        if (media instanceof Playable) {
            ((Playable) media).play();
        } else {
            System.out.println(media.getTitle() + " không phải là sản phẩm có thể phát.");
        }
    }

    private static void updateStore() {
        System.out.println("\n--- UPDATE STORE ---");
        System.out.println("1. Add a media to store");
        System.out.println("2. Remove a media from store");
        System.out.println("0. Back");
        System.out.print("Your choice: ");

        switch (readInt()) {
            case 1:
                addMediaToStore();
                break;
            case 2:
                Media media = findInStore("Nhập tiêu đề mặt hàng muốn xóa: ");
                if (media != null) {
                    store.removeMedia(media);
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    private static void addMediaToStore() {
        System.out.print("Loại sản phẩm (1. Book, 2. CD, 3. DVD): ");
        int type = readInt();
        if (type < 1 || type > 3) {
            System.out.println("Lựa chọn không hợp lệ!");
            return;
        }

        String title = readText("Nhập tiêu đề: ");
        if (store.findByTitle(title) != null) {
            System.out.println(title + " đã có sẵn trong cửa hàng.");
            return;
        }
        String category = readText("Nhập thể loại: ");

        if (type == 1) {
            String author = readText("Nhập tác giả: ");
            Book book = new Book(title, category, readCost());
            book.addAuthor(author);
            store.addMedia(book);
        } else if (type == 2) {
            String artist = readText("Nhập nghệ sĩ: ");
            CompactDisc cd = new CompactDisc(title, category, artist, readCost());
            System.out.print("Số lượng track: ");
            int trackCount = readInt();
            for (int i = 1; i <= trackCount; i++) {
                String trackTitle = readText("Tên track " + i + ": ");
                cd.addTrack(new Track(trackTitle, readLength("Độ dài track " + i + " (phút): ")));
            }
            store.addMedia(cd);
        } else {
            String director = readText("Nhập đạo diễn: ");
            int length = readLength("Nhập độ dài (phút): ");
            store.addMedia(new DigitalVideoDisc(title, category, director, length, readCost()));
        }
    }

    // ===== Giỏ hàng =====

    private static void viewCart() {
        cart.print();

        while (true) {
            cartMenu();
            int choice = readInt();

            switch (choice) {
                case 1:
                    filterCartMenu();
                    break;
                case 2:
                    sortCartMenu();
                    break;
                case 3:
                    Media removed = findInCart("Nhập tiêu đề muốn xóa khỏi giỏ: ");
                    if (removed != null) {
                        cart.removeMedia(removed);
                    }
                    break;
                case 4:
                    playMedia(findInCart("Nhập tiêu đề muốn phát: "));
                    break;
                case 5:
                    if (cart.isEmpty()) {
                        System.out.println("Giỏ hàng đang trống, không thể đặt hàng.");
                        break;
                    }
                    System.out.println("Đơn hàng đã được đặt thành công! Giỏ hàng đã được làm trống.");
                    cart = new Cart();
                    return;
                case 0:
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.print("Please choose a number: 0-1-2-3-4-5: ");
    }

    // Trả về null nếu giỏ hàng không có sản phẩm này
    private static Media findInCart(String prompt) {
        String title = readText(prompt);
        Media media = cart.findByTitle(title);
        if (media == null) {
            System.out.println("Không tìm thấy \"" + title + "\" trong giỏ hàng.");
        }
        return media;
    }

    private static void filterCartMenu() {
        System.out.println("1. Filter by ID");
        System.out.println("2. Filter by title");
        System.out.print("Chọn kiểu lọc: ");
        int type = readInt();
        if (type == 1) {
            System.out.print("Nhập ID: ");
            cart.searchById(readInt());
        } else if (type == 2) {
            cart.searchByTitle(readText("Nhập tiêu đề: "));
        } else {
            System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    private static void sortCartMenu() {
        System.out.println("1. Sort by Title - Cost");
        System.out.println("2. Sort by Cost - Title");
        System.out.print("Chọn kiểu sắp xếp: ");
        int type = readInt();
        if (type == 1) {
            cart.sortByTitle();
        } else if (type == 2) {
            cart.sortByCost();
        } else {
            System.out.println("Lựa chọn không hợp lệ!");
            return;
        }
        cart.print();
    }
}
