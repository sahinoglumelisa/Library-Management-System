package enGuncelSistemAnalizi3;
import java.util.ArrayList;

public class User {
	
	private String name;
	private String email;
	private String address;
    private static int lastMembershipNumber = 1000; // Son kullanilan uye numarasi
    private int membershipNumber; // Uye numarasi
    private String password;
    private ArrayList<Book> borrowedBooks;
    private ArrayList<StudyRoom> reservedRooms; // Rezerve edilen odalar
    private int reservedRoomID = -1;
    private int penaltyCount;		// Uyenin aldigi ceza sayisi
    private double penaltyAmount;	// Uyenin toplam ceza tutari

    public User(String name, String email, String address, String password) {
    	this.name = name;
		this.email = email;
		this.address = address;
        this.password = password;
        
        this.membershipNumber = ++lastMembershipNumber; // Yeni uye numarasini ayarla
        this.penaltyCount = 0;	// Baslangicta 0 adet ceza
        this.penaltyAmount = 0; // Baslangicta 0 TL ceza
        
        this.borrowedBooks = new ArrayList<>();
        this.reservedRooms = new ArrayList<>(); // Yeni rezerve edilen odalar listesi
    }
    
    

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public int getMembershipNumber() {
		return membershipNumber;
	}
	public void setMembershipNumber(int membershipNumber) {
		this.membershipNumber = membershipNumber;
	}

	public int getPenaltyCount() {
		return penaltyCount;
	}
	public void setPenaltyCount(int penaltyCount) {
		this.penaltyCount = penaltyCount;
	}

	public double getPenaltyAmount() {
		return penaltyAmount;
	}
	public void setPenaltyAmount(double penaltyAmount) {
		this.penaltyAmount = penaltyAmount;
	}

	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
    
	public int getReservedRoomID() {
        return reservedRoomID;
    }
    public void setReservedRoomID(int reservedRoomID) {
        this.reservedRoomID = reservedRoomID;
    }


	public ArrayList<Book> getBorrowedBooks() {
		return borrowedBooks;
	}

    public boolean canReserveAnotherRoom() {
        // Bir uye maksimum iki oda rezervasyonu yapabilir
        return reservedRooms.size() < 2;
    }

    public void addReservedRoom(StudyRoom room) {
        reservedRooms.add(room);
    }

	public void borrowBook(Book book) {
		if(book.isAvailable()) {
			borrowedBooks.add(book);
			book.setAvailable(false); // Kitabi kiralama islemi, kitabin mevcut olmama durumunu gunceller
		}	else {
			System.out.println("Uzgunuz, bu kitap su anda mevcut degil: " + book.getTitle());
		}
	}
	
	public void returnBook(Book book) {
		if(borrowedBooks.contains(book)) {
			borrowedBooks.remove(book);
			book.setAvailable(true); // Kitabi iade islemi, kitabin mevcut olma durumunu gunceller
		}
	}
	
	public void displayBorrowedBooks() {
		if(borrowedBooks.isEmpty()) {
			System.out.println("Herhangi bir kitap kiralamadiniz!");
		}	else {
			System.out.println("Kiraladiginiz kitaplar: ");
			for (Book book : borrowedBooks) {
				System.out.println(book);
			}
		}
	}


	@Override
	public String toString() {
		return
                "Name='" + getName() + '\'' +
                ", Email='" + getEmail() + '\'' +
                ", Membership Number=" + membershipNumber;
	}
}