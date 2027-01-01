package hust.soict.dsai.aims.store;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println(media.getTitle() + " đã được thêm vào cửa hàng.");
        } else {
            System.out.println(media.getTitle() + " đã có sẵn trong cửa hàng.");
        }
    }

    // Tìm đúng tiêu đề, không phân biệt hoa thường; trả về null nếu không có
    public Media findByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public void print() {
        System.out.println("\n--- ITEMS IN STORE ---");
        for (Media media : itemsInStore) {
            System.out.println(media.getId() + ". " + media.toString());
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println(media.getTitle() + " đã bị xóa khỏi cửa hàng.");
        } else {
            System.out.println("Không tìm thấy " + media.getTitle() + " trong cửa hàng.");
        }
    }
}