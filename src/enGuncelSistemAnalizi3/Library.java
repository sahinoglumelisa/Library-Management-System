package enGuncelSistemAnalizi3;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Library {
	
	private ArrayList<User> members;
	private ArrayList<StudyRoom> studyRooms;
	private ArrayList<Book> books;
	private boolean adminLoggedIn = false; // Yonetici giris durumu
    public final String ADMIN_EMAIL = "admin"; // Yonetici e-posta
    private final String ADMIN_PASSWORD = "admin"; // Yonetici sifre
    
    public Library(ArrayList<User> members, ArrayList<StudyRoom> studyRooms, ArrayList<Book> books) {
		this.members = members;
		this.studyRooms = studyRooms;
		this.books = books;
	}
	
	public void addMember(User member) {
	    if (!isEmailRegistered(member.getEmail())) { // E-posta adresi kayitli degilse uye eklenir
	        members.add(member);
	    } else {
	        System.out.println("Bu e-posta adresi zaten kullaniliyor. Lutfen baska bir e-posta adresi girin.");
	    }
	}

	
	public void addBook(Book book) {
		books.add(book);
	}
	
	public void removeBook(Book book) {
		books.remove(book);
	}
	
	public Book findBookById(int ID) {
		for (Book book : books) {
			if(book.getID() == ID) {
				return book;
			}
		}
		System.out.println(ID + " ID'li kitap bulunmamaktadir!");
		return null; // Belirtilen id'ye sahip kitap bulunamazsa null dondurulur
	}
	
	public int searchBooksByTitle(String title, String fileName){
		int found=0;
		
		// Dosya bossa hicbir kitap kiralanmamis demektir
        File temp = new File(fileName);
        if(temp.length() == 0) {
        	for (Book book : getAvailableBooks()) {
        		if(book.getTitle().equalsIgnoreCase(title)) {
        			System.out.println(book);
        			found = 1;
        		}
        	}
        }	else { // Dosya bos degilse, kiralanan kitaplar disindaki kitaplari yazdir
            
        	for(Book book : getAvailableBooks()) {
        		// Kiralanan kitaplar dosyasini tara, herhangi bir kitap daha once kiralandiysa onu kiralanabilir olarak gosterme
        	    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
        	    	int flag = 0;
        	        String line;
        	        while ((line = reader.readLine()) != null) {
        	            String[] rentedBookInfo = line.split(",");
        	            
        	            if( Integer.parseInt(rentedBookInfo[0]) != book.getID()) {
        	            	flag = 1;
        	            }
        	            
        	        }
        	        if(flag==1  &&  book.getTitle().equalsIgnoreCase(title) ) {
        	        	System.out.println(book);
        	        	found = 1;
        	        }
        	    } catch (IOException e) {
        	        System.out.println("Dosya okuma hatasi: " + e.getMessage());
        	    }
        	}
            
        }
        if(found == 0) {
        	System.out.println("Aranan kategoride kitap bulunamadi.");
        	return 0;
        }
        return 1;
	}
	
	public int searchBooksByAuthor(String author, String fileName){
		
		int found=0;
		
		// Dosya bossa hicbir kitap kiralanmamis demektir
        File temp = new File(fileName);
        if(temp.length() == 0) {
        	for (Book book : getAvailableBooks()) {
        		if(book.getAuthor().equalsIgnoreCase(author)) {
        			System.out.println(book);
        			found = 1;
        		}
        	}
        }	else { // Dosya bos degilse, kiralanan kitaplar disindaki kitaplari yazdir
            
        	for(Book book : getAvailableBooks()) {
        		// Kiralanan kitaplar dosyasini tara, herhangi bir kitap daha once kiralandiysa onu kiralanabilir olarak gosterme
        	    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
        	    	int flag = 0;
        	        String line;
        	        while ((line = reader.readLine()) != null) {
        	            String[] rentedBookInfo = line.split(",");
        	            
        	            if( Integer.parseInt(rentedBookInfo[0]) != book.getID()) {
        	            	flag = 1;
        	            }
        	            
        	        }
        	        if(flag==1  &&  book.getAuthor().equalsIgnoreCase(author) ) {
        	        	System.out.println(book);
        	        	found = 1;
        	        }
        	    } catch (IOException e) {
        	        System.out.println("Dosya okuma hatasi: " + e.getMessage());
        	    }
        	}
            
        }
        
        if(found == 0) {
        	System.out.println("Aranan kategoride kitap bulunamadi.");
        	return 0;
        }
        return 1;
	}
	
	public int searchBooksByCategory(String category, String fileName) {
		int found=0;
		
		// Dosya bossa hicbir kitap kiralanmamis demektir
        File temp = new File(fileName);
        if(temp.length() == 0) {
        	for (Book book : getAvailableBooks()) {
        		if(book.getCategory().equalsIgnoreCase(category)) {
        			System.out.println(book);
        			found = 1;
        		}
        	}
        }	else { // Dosya bos degilse, kiralanan kitaplar disindaki kitaplari yazdir
            
        	for(Book book : getAvailableBooks()) {
        		// Kiralanan kitaplar dosyasini tara, herhangi bir kitap daha once kiralandiysa onu kiralanabilir olarak gosterme
        	    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
        	    	int flag = 0;
        	        String line;
        	        while ((line = reader.readLine()) != null) {
        	            String[] rentedBookInfo = line.split(",");
        	            
        	            if( Integer.parseInt(rentedBookInfo[0]) != book.getID()) {
        	            	flag = 1;
        	            }
        	            
        	        }
        	        if(flag==1  &&  book.getCategory().equalsIgnoreCase(category) ) {
        	        	System.out.println(book);
        	        	found = 1;
        	        }
        	    } catch (IOException e) {
        	        System.out.println("Dosya okuma hatasi: " + e.getMessage());
        	    }
        	}
            
        }
		
        if(found == 0) {
        	System.out.println("Aranan kategoride kitap bulunamadi.");
        	return 0;
        }
        return 1;
    }
	
	public int getBookCount() {
		return books.size();
	}
	
	 public int getAvailableBooksCount() {
		 int count=0;
		 for (Book book : books) {
			 if(book.isAvailable()) {
				 count++;
			 }
		 }
		 return count;
	 }
	 
	 public ArrayList<Book> getAvailableBooks(){
		 ArrayList<Book> availablebooks = new ArrayList<>();
		 for (Book book : books) {
			 if(book.isAvailable()) {
				 availablebooks.add(book);
			 }
		 }
		 return availablebooks;
	 }
	 
	 public void displayAllBooks() {
		 System.out.println("Tum Kitaplar: ");
		 for (Book book : books) {
			 System.out.println(book);
		 }
	 }
	 
	 public void displayAvailableBooks() {
		 System.out.println("Mevcut Kitaplar: ");
		 ArrayList<Book> availableBooks = this.getAvailableBooks();
		 if(availableBooks.isEmpty()) {
			 System.out.println("Su anda mevcut kitap bulunmamaktadir!");
		 }
	 }
	
	public void displayMembers() {
		System.out.println("Kutuphane Uyeleri: ");
		for (User member : members) {
			System.out.println(member);
		}
	}
	
	public void displayStudyRooms() {
		System.out.println("Calisma Odalari: ");
		for (StudyRoom room : studyRooms) {
			if(room.isAvailable()) {
				System.out.println(room + " - Musait");
			}	else {
				System.out.println(room + " - Musait degil");
			}
		}
	}
	
	public void displayAvailableStudyRooms() {
		System.out.println("\n----- MEVCUT CALISMA ODALARI -----");
		for(StudyRoom room : studyRooms) {
			if(room.isAvailable()) {
				System.out.println(room);
			}
		}
	}
	
	public void displayLibraryInfo() {
		System.out.println("\n----- KUTUPHANE BILGILERI -----");
		System.out.println(" - Toplam Kitap Sayisi: " + this.getBookCount());
		System.out.println(" - Mevcut Kitap Sayisi: " + this.getAvailableBooksCount());
		System.out.println(" - Toplam Uye Sayisi: " + members.size());
		System.out.println(" - Toplam Calisma Odasi Sayisi: " + studyRooms.size());
	}
	

	public ArrayList<Book> getBooks() {
		return books;
	}
	public void setBooks(ArrayList<Book> books) {
		this.books = books;
	}

	public ArrayList<User> getMembers() {
		return members;
	}
	public void setMembers(ArrayList<User> members) {
		this.members = members;
	}

	public ArrayList<StudyRoom> getStudyRooms() {
		return studyRooms;
	}
	public void setStudyRooms(ArrayList<StudyRoom> studyRooms) {
		this.studyRooms = studyRooms;
	}
	
	
	public boolean isAdminLoggedIn() {
        return adminLoggedIn;
    }

    public void setAdminLoggedIn(boolean adminLoggedIn) {
        this.adminLoggedIn = adminLoggedIn;
    }
    
    public boolean loginAdmin(String email, String password) {
        if (email.equalsIgnoreCase(ADMIN_EMAIL) && password.equals(ADMIN_PASSWORD)) {
            adminLoggedIn = true;
            return true;
        } else {
            return false;
        }
    }

    public void logoutAdmin() {
        adminLoggedIn = false;
    }
    
    public void deleteMember(User member) {
        if (adminLoggedIn) {
            members.remove(member);
            System.out.println(member.getName() + " adli uye basariyla silindi.");
        } else {
            System.out.println("Yonetici girisi yapmadiniz.");
        }
    }
    
    public void displayLibraryOccupancyRate() {
    	
    	int totalCapacity = 0;
        int totalOccupied = 0;
        for (StudyRoom room : getStudyRooms()) {
            totalCapacity += room.getCapacity();
            totalOccupied += room.getCurrentOccupancy();
        }
        double occupancyRate = (double) totalOccupied / totalCapacity * 100;
        System.out.printf("Kutuphane doluluk orani: %.2f%%\n", occupancyRate);
    }
    
    public boolean isEmailRegistered(String email) {
        for (User member : members) {
            if (member.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
}