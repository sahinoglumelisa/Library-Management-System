package enGuncelSistemAnalizi3;
public class Book {
	
	private int ID;
	private String title;
	private String author;
	private String category;
	private boolean available;
	
	public Book(int ID, String title, String author, String category) {
		this.ID = ID;
		this.title = title;
		this.author = author;
		this.category = category;
		this.available = true; // Yeni kitaplar varsayilan olarak mevcuttur
	}

	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}

	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}

	@Override
	public String toString() {
		return
                "ID=" + ID +
                ", Title='" + title + '\'' +
                ", Author='" + author + '\'' +
                ", Category='" + category + '\'';
	}

}
