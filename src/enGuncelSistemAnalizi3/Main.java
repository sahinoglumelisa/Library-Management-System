package enGuncelSistemAnalizi3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library;
    private static boolean exit = false;
    private static ArrayList<User> members = new ArrayList<>();
    private static ArrayList<Book> collection = new ArrayList<>();
    private static ArrayList<Book> rentedBooks = new ArrayList<>();
    private static final String KAYITLI_KULLANICILAR_DOSYASI = "kayitlikullanicilar.txt";
    private static final String KUTUPHANEDEKI_KITAPLAR_DOSYASI = "kutuphanedekikitaplar.txt";
    private static final String KIRALANAN_KITAPLAR_DOSYASI = "kiralanankitaplar.txt";
    private static final String KULLANIM_RAPORU_DOSYASI = "kullanimraporu.txt";

    public static void main(String[] args) throws IOException {
        initializeLibrary();

        while (!exit) {
            displayMainMenu();
            int choice = getChoice(1, 4);
            switch (choice) {
                case 1:
                    registerMember();
                    break;
                case 2:
                    loginMember();
                    break;
                case 3:
                    donateBook();
                    break;
                case 4:
                    if (library.isAdminLoggedIn()) {
                        library.logoutAdmin(); // Yonetici cikis yap
                    }
                    exit = true;
                    System.out.println("Programdan cikiliyor...");
                    break;
            }
        }
    }
    
    private static void loadRegisteredUsers() {
    	
        try (BufferedReader reader = new BufferedReader(new FileReader(KAYITLI_KULLANICILAR_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split(",");
                members.add(new User(userInfo[0], userInfo[1], userInfo[2], userInfo[3]));
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }
    }
    
    private static void loadAddedBooks() {
        
        try (BufferedReader reader = new BufferedReader(new FileReader(KUTUPHANEDEKI_KITAPLAR_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] bookInfo = line.split(",");
                
                int ID = Integer.parseInt(bookInfo[0]);
                String title = bookInfo[1];
                String author = bookInfo[2];
                String category = bookInfo[3];
                Book newBook = new Book(ID, title, author, category);
                
                collection.add(newBook);
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }
    }
    
    private static void loadRentedBooks() {
    	
    	try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] bookInfo = line.split(",");
                
                int ID = Integer.parseInt(bookInfo[0]);
                String title = bookInfo[1];
                String author = bookInfo[2];
                String category = bookInfo[3];
                Book newBook = new Book(ID, title, author, category);
                
                rentedBooks.add(newBook);
                newBook.setAvailable(false);
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }
    }
    
    private static void initializeLibrary() {
        // Ornek kitaplar ekleyelim
        collection.add(new Book(1, "Java Programming", "John Doe", "Programming"));
        collection.add(new Book(2, "Python Programming", "Jane Smith", "Programming"));
        collection.add(new Book(3, "The Lord of the Rings: The Fellowship of the Ring", "J.R.R Tolkien", "Fantasy"));
        // Eklenmis kitaplari txt dosyasindan yukle
        loadAddedBooks();
        
        // Onceden kiralanan kitaplari txt dosyasindan yukle
        loadRentedBooks();

        // Baslangictaki uyeleri ekleyelim
        members.add(new User("Islam Giray Turan", "girayturan@gmail.com", "Kadikoy", "1234"));
        members.add(new User("Melisa Sahinoglu", "melisasahinoglu@gmail.com", "Kadikoy", "1234"));
        members.add(new User("Mehmet Akpinar", "mehmetakpinar@gmail.com", "Kadikoy", "1234"));
        // Kayitli kullanicilari txt dosyasindan yukle
        loadRegisteredUsers();
        
        // Onceden kiralanan kitaplari, hangi kullanici kiraladiysa ona ekle
        addRentedBooksToUser();
        
        // Onceden kiralanan kitaplarin musaitlik durumlarini guncelle
        updateUnavailableBooks();

        // Bos calisma odalari listesi olusturalim
        ArrayList<StudyRoom> studyRooms = new ArrayList<>();
        studyRooms.add(new StudyRoom(1, 4));
        studyRooms.add(new StudyRoom(2, 6));
        studyRooms.add(new StudyRoom(3, 8));

        // Kutuphane nesnesini olusturalim
        library = new Library(members, studyRooms, collection);
    }
    
    private static void updateUnavailableBooks() {
    	try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] bookInfo = line.split(",");
                
                for(Book book : collection) {
                	if(book.getID() == Integer.parseInt(bookInfo[0])) {
                		book.setAvailable(false);
                	}
                }
                
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }
    }
    
    private static void addRentedBooksToUser() {
    	for(User user : members) {
    		
    		try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] bookInfo = line.split(",");
                    
                    if( bookInfo[4].equalsIgnoreCase(user.getName()) ) {
                    	Book rented = new Book(Integer.parseInt(bookInfo[0]), bookInfo[1], bookInfo[2], bookInfo[3]);
                    	user.borrowBook(rented);
                    }
                    
                }
            } catch (IOException e) {
                System.out.println("Dosya okuma hatasi: " + e.getMessage());
            }
    	}
    }


    private static void displayMainMenu() {
        System.out.println("\n----- KUTUPHANE SISTEMI -----");
        System.out.println("1) Uye Kaydi");
        System.out.println("2) Uye Girisi");
        System.out.println("3) Kitap Bagisi");
        System.out.println("4) Cikis");
        System.out.print("Seciminizi yapin (1-4): ");
    }

    private static int getChoice(int min, int max) {
        int choice;
        while (true) {
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < min || choice > max) {
                    throw new NumberFormatException();
                }
                break;
            } catch (NumberFormatException e) {
                System.out.print("Gecersiz giris, tekrar deneyin: ");
            }
        }
        return choice;
    }

    private static void registerMember() {
        System.out.println("\n----- UYE KAYDI -----");
        String name;
        while (true) {
            System.out.print("Isim: ");
            name = scanner.nextLine().trim(); // Girisiin basindaki ve sonundaki bosluklari kaldir
            if (!name.isEmpty()) {
                break; // Isim bos degilse donguden cik
            }
            System.out.println("Isim bos olamaz. Lutfen tekrar girin.");
        }

        String email;
        while (true) {
            System.out.print("E-posta: ");
            email = scanner.nextLine().trim();
            if (email.matches("^[A-Za-z0-9+_.-]+@(gmail|hotmail|outlook)\\.com$")) {
                if (!library.isEmailRegistered(email)) {
                    break; // E-posta adresi belirtilen formatta ve daha once kaydedilmemisse donguden cik
                } else {
                    System.out.println("Bu e-posta adresi zaten kayitli. Lutfen baska bir e-posta adresi girin.");
                }
            } else {
                System.out.println("Gecersiz e-posta adresi. Lutfen @gmail.com, @hotmail.com veya @outlook.com uzantili bir adres girin.");
            }
        }

        String address;
        while (true) {
            System.out.print("Adres: ");
            address = scanner.nextLine().trim();
            if (!address.isEmpty()) {
                break; // Adres bos degilse donguden cik
            }
            System.out.println("Adres bos olamaz. Lutfen tekrar girin.");
        }

        String password;
        while (true) {
            System.out.print("Parola: ");
            password = scanner.nextLine().trim();
            if (!password.isEmpty()) {
                break; // Parola bos degilse donguden cik
            }
            System.out.println("Parola bos olamaz. Lutfen tekrar girin.");
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KAYITLI_KULLANICILAR_DOSYASI, true))) {
            writer.write(name + "," + email + "," + address + "," + password);
            writer.newLine();
            System.out.println("Uye basariyla kaydedildi ve dosyaya yazildi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }
        
        User member = new User(name, email, address, password);
        library.addMember(member);
    }


    private static void loginMember() throws IOException {
        System.out.println("\n----- UYE GIRISI -----");
        System.out.print("E-posta: ");
        String email = scanner.nextLine();
        // Yonetici girisi kontrolu
        if (email.equalsIgnoreCase(library.ADMIN_EMAIL)) {
            System.out.print("Parola: ");
            String password = scanner.nextLine();
            if (library.loginAdmin(email, password)) {
                System.out.println("Yonetici olarak giris yapildi.");
                displayAdminMenu();
                return;
            } else {
                System.out.println("Yonetici girisi basarisiz. Lutfen tekrar deneyin.");
                return;
            }
        }
        // Kutuphane uyelerini kontrol et
        boolean memberExists = false;
        
        System.out.println("Parola: ");
        String passwordUser = scanner.nextLine();
        for (User member : library.getMembers()) {
            if (member.getEmail().equalsIgnoreCase(email)  && member.getPassword().equalsIgnoreCase(passwordUser)) {
                memberExists = true;
                displayMemberMenu(member);
                break;
            }
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(KAYITLI_KULLANICILAR_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split(",");
                if (userInfo[1].equalsIgnoreCase(email) && userInfo[3].equalsIgnoreCase(passwordUser)) {
                    memberExists = true;
                    displayMemberMenu(new User(userInfo[0], userInfo[1], userInfo[2], userInfo[3]));
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }

        if (!memberExists) {
            System.out.println("Hatali e-posta ya da parola girisi.");
        }
    }

    private static void displayMemberMenu(User member) throws IOException {
        System.out.println("\n----- " + member.getName().toUpperCase() + " HOSGELDINIZ -----");
        while (true) {
            System.out.println("\n1) Kitap Ara / Kitap Kirala");
            System.out.println("2) Kitabi Iade Et");
            System.out.println("3) Calisma Odasi Rezerve Et");
            System.out.println("4) Calisma Odasi Rezervasyonunu Iptal Et");
            System.out.println("5) Kutuphane Doluluk Oranini Goruntule");
            System.out.println("6) Ana Menuye Don");
            System.out.print("Seciminizi yapin (1-6): ");
            int choice = getChoice(1, 6);
            switch (choice) {
                case 1:
                	// Kitap kirala islemi
                	System.out.println("\n----- KITAP KIRALA -----");
                	
                	System.out.println("\n1) Tum Kitaplari Goster");
                	System.out.println("2) Kitap Ara");
                	System.out.println("Seciminizi yapin (1-2):" );
                	int choice2 = getChoice(1,2);
                	int found=0;
                	if(choice2 == 1) {
                		displayLibraryBooks();
                		found=1;
                	}	else {
                		// Kitap ara islemi
                    	found = searchBook();
                	}
                	
                	if(found == 1) {
                		System.out.println("Buldugunuz kitabi kiralamak istiyor musunuz (E-H): ");
                    	String choice3 = scanner.nextLine().trim().toUpperCase(); // Trim ve buyuk harfe donusturme

                    	// Eger kullanici 'E' veya 'H' disinda bir sey girdiyse, tekrar girmesini ister
                    	while (!choice3.equals("E") && !choice3.equals("H")) {
                    	    System.out.println("Gecersiz secim. Lutfen 'E' veya 'H' girin: ");
                    	    choice3 = scanner.nextLine().trim().toUpperCase(); // Trim ve buyuk harfe donusturme
                    	}
                    	
                    	if(choice3.equals("E")) { // Kullanici buldugu kitabi kiralamak istiyor
                    		rentBook(member);
                    	}
                	}	
                	break;

                case 2:
                    // Kitabi iade et islemi
                	returnBook(member);
                    break;
                case 3:
                    // Calisma odasi rezerve et islemi
                	reserveStudyRoom(member);
                    break;
                case 4:
                    // Calisma odasi rezervasyonunu iptal et islemi
                	cancelStudyRoomReservation(member);
                    break;
                case 5:
                    // Kutuphanede doluluk oranini goruntule islemi
                	library.displayLibraryOccupancyRate();
                    break;
                case 6:
                    return; // Ana menuye don

            }
        }
    }

    private static void rentBook(User member) throws IOException {

        int bookId;
        int flag;
        
        // Kullanicinin girdigi ID'ye sahip kitap daha once kiralanmissa yeniden ID al.
        do {
        	flag = 1;
        	try {
        		System.out.print("Kiralamak istediginiz kitabin ID'sini girin: ");
                bookId = Integer.parseInt(scanner.nextLine()); 
                
                // Dosya bos degilse, kullanicinin daha once kiralanan kitaplardan birinin ID'sini girmesine izin verme
                File temp = new File(KIRALANAN_KITAPLAR_DOSYASI);
                if(temp.length() != 0) {
                	
                	try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))) {
        	            String line;
        	            while ((line = reader.readLine()) != null) {
        	                String[] rentedBookInfo = line.split(",");
        	                
        	                if( Integer.parseInt(rentedBookInfo[0]) ==  bookId) {
        	                	flag = 0;
        	                }
        	                
        	            }
        	        } catch (IOException e) {
        	            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        	        }
                }
            } catch (NumberFormatException e) {
                System.out.println("ID'yi bir sayi olarak girmelisiniz. Ana Menuye donduruluyorsunuz.");
                return;
            }
        	if(flag == 0) {
        		System.out.println("Bu ID'ye sahip kitap mevcut degildir!");
        	}
        }	while (flag == 0);
        
        
        // Kitabi bul
        Book bookToRent = null;
        for (Book book : library.getAvailableBooks()) {
            if (book.getID() == bookId) {
                bookToRent = book;
                //book.setAvailable(false);
                break;
            }
        }
        // Kitap daha onceden kiralananlar arasinda degilse kirala
        if (bookToRent != null) {
        	System.out.println("Kitap kiralama islemi basariyla gerceklestirildi: " + bookToRent.getTitle());
        	member.borrowBook(bookToRent);
        	rentedBooks.add(bookToRent);
        	bookToRent.setAvailable(false);
        } else {
            System.out.println("Girilen ID ile bir kitap bulunamadi.");
        }
        
        
        LocalDate rentalDate = LocalDate.now();
        // Kullanici tarafindan kiralanan kitap "kiralanankitaplar.txt" dosyasina da ekleniyor
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KIRALANAN_KITAPLAR_DOSYASI, true))) {
            writer.write(bookToRent.getID() + "," + bookToRent.getTitle() + "," + bookToRent.getAuthor() + "," + bookToRent.getCategory() + "," + member.getName() + "," + rentalDate);
            writer.newLine();
            System.out.println("Kiralanan kitap basariyla kaydedildi ve dosyaya yazildi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }       
        
        // Kullanici tarafindan kiralanan kitap "rapor.txt" dosyasina isleniyor
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KULLANIM_RAPORU_DOSYASI, true))) {
            writer.write(member.getName() + "," + bookToRent.getTitle() + "," + rentalDate + "," + "rented" + "," + "0");
            writer.newLine();
            System.out.println("Kiralanan kitap rapora islendi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }
    }
    
    private static void displayLibraryBooks() {
        System.out.println("\n----- KUTUPHANEDEKI KITAPLAR -----");
        
        // Dosya bossa hicbir kitap kiralanmamis demektir
        File temp = new File(KIRALANAN_KITAPLAR_DOSYASI);
        if(temp.length() == 0) {
        	for (Book book : collection) {
        		System.out.println(book);
        	}
        }	else { // Dosya bos degilse, kiralanan kitaplar disindaki kitaplari yazdir
            
        	for(Book book : collection) {
        		// Kiralanan kitaplar dosyasini tara, herhangi bir kitap daha once kiralandiysa onu kiralanabilir olarak gosterme
        	    try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))) {
        	    	int flag = 0;
        	        String line;
        	        while ((line = reader.readLine()) != null) {
        	            String[] rentedBookInfo = line.split(",");
        	            
        	            if( Integer.parseInt(rentedBookInfo[0]) != book.getID() && book.isAvailable() ) {
        	            	flag = 1;
        	            }
        	            
        	        }
        	        if(flag==1) {
        	        	System.out.println(book);
        	        }
        	    } catch (IOException e) {
        	        System.out.println("Dosya okuma hatasi: " + e.getMessage());
        	    }
        	}
        }
    }

    private static void returnBook(User member) {
        System.out.println("\n----- KITAP IADE ET -----");
        
        if (member.getBorrowedBooks().isEmpty()) {
            System.out.println("Henuz bir kitap kiralamadiniz.");
            return; // Metoddan cik
        }
        
        member.displayBorrowedBooks();
        int bookId;
        while (true) {
            System.out.print("Iade etmek istediginiz kitabin ID'sini girin: ");
            String input = scanner.nextLine();
            try {
                bookId = Integer.parseInt(input);
                break; // Eger donusum basariliysa donguden cikk
            } catch (NumberFormatException e) {
                System.out.println("Lutfen bir sayi giriniz.");
            }
        }
        
        // Iade edilecek kitabi bulma
        Book bookToReturn = null;
        for (Book book : member.getBorrowedBooks()) {
            if (book.getID() == bookId) {
                bookToReturn = book;
                //book.setAvailable(true);
                break;
            }
        }
        
        // Kitabi iade et
        if (bookToReturn != null) {
        	System.out.println("Kitap basariyla iade edildi: " + bookToReturn.getTitle());
            member.returnBook(bookToReturn);
            rentedBooks.remove(bookToReturn);
            bookToReturn.setAvailable(true);
            
        } else {
            System.out.println("Girilen ID ile bir kitap bulunamadi.");
        }
        
        
        LocalDate rentalDate = null;			// Kiralama tarihi
        LocalDate returnDate = LocalDate.now(); // Iade tarihi
        // Kiralanan kitaplar dosyasini dolas
        try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] bookInfo = line.split(",");
                
                String userName = bookInfo[4];
                
                if(member.getName().equalsIgnoreCase(userName)) {
                	rentalDate = LocalDate.parse(bookInfo[5]);	// String olan date'i LocalDate cinsine cevir ve rentalDate'e kaydet
                }
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }
        
        
        int fark = (int) ChronoUnit.DAYS.between(rentalDate, returnDate);	// Tarihler arasindaki farki bul
        double penalty = calculatePenalty(fark); // Cezayi hesapla
        displayPenalty(penalty); // Cezayi yazdir
        
        // Iade edilen kitabi kiralanankitaplar.txt dosyasindan sil
        try {
        	// Gecici bir dosya olustur
        	File tempFile = new File("tempKiralanan.txt");
        	BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
        	
        	// Dosyadan kiralanan kitaplari oku ve iade edilen kitabi atla
        	try (BufferedReader reader = new BufferedReader(new FileReader(KIRALANAN_KITAPLAR_DOSYASI))){
        		String line;
        		while ((line = reader.readLine()) != null) {
        			String[] rentedBookInfo = line.split(",");
        			if( Integer.parseInt(rentedBookInfo[0]) != bookToReturn.getID() ) {
        				writer.write(line + System.getProperty("line.separator"));
        			}
        		}
        	}
        	
        	// Dosyalari kapat
        	writer.close();
        	// Eski dosyayi sil
        	File oldFile = new File(KIRALANAN_KITAPLAR_DOSYASI);
        	if(!oldFile.delete()) {
        		System.out.println("Eski dosya silinemedi.");
        	}
        	// Gecici dosyanin adini degistir
        	if(!tempFile.renameTo(new File(KIRALANAN_KITAPLAR_DOSYASI))) {
        		System.out.println("Dosya adi degistirilemedi.");
        	}
        } catch (IOException e) {
        	System.out.println("Dosya islemleri sirasinda bir hata olustu: " + e.getMessage());
        }
        
        
        // Kullanici tarafindan iade edlien kitap "rapor.txt" dosyasina isleniyor
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KULLANIM_RAPORU_DOSYASI, true))) {
            writer.write(member.getName() + "," + bookToReturn.getTitle() + "," + returnDate + "," + "returned" + "," + penalty);
            writer.newLine();
            System.out.println("Kiralanan kitap rapora islendi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }
    }
    
    public static double calculatePenalty(int fark) {       
        // Ceza miktarini hesapla
        double penalty = 0;
        if (fark > 14) {
            penalty = (fark-14) * 5;
        }
        return penalty;
    }
        
    
    private static void displayPenalty(double penalty) {
        if (penalty == 0) {
            System.out.println("Ceza yok.");
        } else {
            System.out.printf("Toplam ceza miktari: %.2f TL\n", penalty);
        }
    }
    
    private static void reserveStudyRoom(User member) {
        System.out.println("\n----- CALISMA ODASI REZERVASYONU -----");
        library.displayAvailableStudyRooms();
        int roomId;
        while (true) {
            System.out.print("Rezerve etmek istediginiz calisma odasinin Room Number'ini girin: ");
            String input = scanner.nextLine();
            try {
                roomId = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Lutfen bir sayi giriniz.");
            }
        }

        // Kullanicinin zaten rezerve ettigi odanin kontrolu
        if (member.getReservedRoomID() != -1) {
            System.out.println("Zaten bir calisma odasi rezervasyonunuz bulunuyor.");
            return;
        }

        // Calisma odasini bulma ve rezerve etme
        StudyRoom roomToReserve = null;
        for (StudyRoom room : library.getStudyRooms()) {
            if (room.getRoomNumber() == roomId && room.isAvailable() && room.getCapacity() > 0) {
                roomToReserve = room;
                break;
            }
        }

        // Calisma odasini rezerve etme      
        if (roomToReserve != null) {
            if (roomToReserve.getCurrentOccupancy() < roomToReserve.getCapacity()) {
                roomToReserve.setReserved(true);
                roomToReserve.setCurrentOccupancy(roomToReserve.getCurrentOccupancy() + 1); // Oda doluluk sayÄ±sÄ±nÄ± artÄ±r
                member.setReservedRoomID(roomId);
                System.out.println("Calisma odasi basariyla rezerve edildi.");
            } else {
                roomToReserve.setAvailable(false);
                System.out.println("Secilen oda dolu. Baska bir oda secin.");
            }
        } else {
            System.out.println("Girilen Room Number ile mevcut bir calisma odasi bulunamadi veya zaten rezerve edilmis.");
        }
        
        
        LocalDate reservationDate = LocalDate.now(); // Gercek zamanli rezervasyon tarihi
        // Kullanici tarafindan rezerve edilen calisma odasi "rapor.txt" dosyasina isleniyor
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KULLANIM_RAPORU_DOSYASI, true))) {
            writer.write(member.getName() + "," + roomToReserve.getRoomNumber() + "," + reservationDate + "," + "reserved" + "," + "-");
            writer.newLine();
            System.out.println("Rezerve edilen oda rapora islendi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }
        
    }

    
    private static void cancelStudyRoomReservation(User member) {
        System.out.println("\n----- CALISMA ODASI REZERVASYONU IPTALI -----");
        
        // Kullanicinin rezerve ettigi calisma odalarini listeleme
        System.out.println("Rezerve ettiginiz calisma odalari:");
        boolean hasReservedRooms = false;
        for (StudyRoom room : library.getStudyRooms()) {
            if (member.getReservedRoomID() == room.getRoomNumber()) {
                System.out.println(room);
                hasReservedRooms = true;
            }
        }
        if (!hasReservedRooms) {
            System.out.println("Henuz bir calisma odasi rezervasyonunuz bulunmuyor.");
            return;
        }
        
        int roomId;
        while (true) {
            System.out.print("Iptal etmek istediginiz calisma odasinin Room Number'ini girin: ");
            String input = scanner.nextLine();
            try {
                roomId = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Lutfen bir sayi giriniz.");
            }
        }
        
        LocalDate cancelDate = LocalDate.now(); // Gercek zamanli rezervasyon iptal tarihi
        
        // Calisma odasini iptal etme
        for (StudyRoom room : library.getStudyRooms()) {
            if (room.getRoomNumber() == roomId) {
                room.setAvailable(true);
                room.setCurrentOccupancy(room.getCurrentOccupancy() - 1); // Oda doluluk sayisini azalt
                System.out.println("Calisma odasi rezervasyonu basariyla iptal edildi.");
                member.setReservedRoomID(-1);
                
                // Kullanici tarafindan rezervasyonu iptal edilen calisma odasi "rapor.txt" dosyasina isleniyor
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(KULLANIM_RAPORU_DOSYASI, true))) {
                    writer.write(member.getName() + "," + room.getRoomNumber() + "," + cancelDate + "," + "canceled" + "," + "-");
                    writer.newLine();
                    System.out.println("Rezervasyonu iptal edilen oda rapora islendi!");
                } catch (IOException e) {
                    System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
                }
                
                return;
            }
        }
        
        System.out.println("Girilen Room Number ile mevcut bir calisma odasi rezervasyonu bulunamadi.");
    }

    private static void displayRegisteredMembers() {
        System.out.println("\n----- KAYITLI UYELER -----");
        for (User member : library.getMembers()) {
            System.out.println(member);
        }
    }

    private static void donateBook() {
        System.out.println("\n----- KITAP BAGISI -----");
        System.out.print("Kitap Adi: ");
        String title = scanner.nextLine();
        System.out.print("Yazar: ");
        String author = scanner.nextLine();
        System.out.print("Kategori: ");
        String category = scanner.nextLine();
        Book book = new Book(library.getBookCount() + 1, title, author, category);
        library.addBook(book);
        
        // Bagislanan kitap txt dosyasina da ekleniyor
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KUTUPHANEDEKI_KITAPLAR_DOSYASI, true))) {
            writer.write(book.getID() + "," + title + "," + author + "," + category);
            writer.newLine();
            System.out.println("Kitap basariyla kaydedildi ve dosyaya yazildi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }
        
        
        System.out.println("Kitap basariyla kutuphaneye bagislandi!");
    }
    
    
    
    private static void displayAdminMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n----- YONETICI MENUSU -----");
            System.out.println("1) Uye Silme");
            System.out.println("2) Kullanim Raporlarini Goruntule");
            System.out.println("3) Kayitli Uyeleri Goster");
            System.out.println("4) Kitap Ekle");
            System.out.println("5) Ana Menuye Don");
            System.out.print("Seciminizi yapin (1-5): ");
            int choice = getChoice(1, 5);
            switch (choice) {
                case 1:
                    deleteMember();
                    break;
                case 2:
                	displayUserActivities();
                    break;
                case 3:
                	displayRegisteredMembers();
                	break;
                case 4:
                    addBook();
                    break;
                case 5:
                    exit = true;
                    break;
            }
        }
    }

    
    private static void displayUserActivities() {
        System.out.println("\n----- KULLANICI AKTIVITELERI -----");
        
        int type;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(KULLANIM_RAPORU_DOSYASI))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] reportInfo = line.split(",");
                String userName = reportInfo[0];
                String date = reportInfo[2];
                String process = reportInfo[3];
                String bookTitle="";
                String roomNumber="";
                String penalty="";
                
                if(!reportInfo[4].equalsIgnoreCase("-")) {
                	type = 1; // Kitap kirala/iade et tipindeki rapor
                	penalty = reportInfo[4];
                	bookTitle = reportInfo[1];
                	
                }	else {
                	type = 2; // Calisma odasi rezervasyonu/iptali tipindeki rapor
                	roomNumber = reportInfo[1];
                }
                
                if(type == 1) {
                	System.out.println(" -" + userName + ", " + bookTitle + ", " + date + ", " + process + ", " + penalty + "TL");
                }	else {
                	System.out.println(" -" + userName + ", " + Integer.parseInt(roomNumber) + ", " + date + " ," + process);
                }
                
            }
        } catch (IOException e) {
            System.out.println("Dosya okuma hatasi: " + e.getMessage());
        }
    }
    
    private static void addBook() { // Yoneticinin kitap eklemesini saglar.
        System.out.println("\n----- KITAP EKLEME -----");
        System.out.print("Kitap Adi: ");
        String title = scanner.nextLine();
        System.out.print("Yazar: ");
        String author = scanner.nextLine();
        System.out.print("Kategori: ");
        String category = scanner.nextLine();
        Book newBook = new Book(library.getBookCount() + 1, title, author, category);
        library.addBook(newBook);
        
        // Yonetici tarafindan eklenen kitap txt dosyasina da ekleniyor
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(KUTUPHANEDEKI_KITAPLAR_DOSYASI, true))) {
            writer.write(newBook.getID() + "," + title + "," + author + "," + category);
            writer.newLine();
            System.out.println("Kitap basariyla kaydedildi ve dosyaya yazildi!");
        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatasi: " + e.getMessage());
        }
        
        
        System.out.println("Yeni kitap basariyla eklendi.");
    }
    
    
    private static void deleteMember() {
        displayRegisteredMembers();
        System.out.println("\n\n----- UYE SILME -----");
        System.out.print("Silmek istediginiz uyenin e-postasini girin: ");
        String email = scanner.nextLine();

        boolean memberFound = false;
        for (User member : library.getMembers()) {
            if (member.getEmail().equalsIgnoreCase(email)) {
                library.deleteMember(member);
                memberFound = true;

                // Dosyadan silme iþlemi
                try {
                    // Geçici bir dosya oluþtur
                    File tempFile = new File("temp.txt");
                    BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

                    // Dosyadan kullanýcýlarý oku ve silinecek kullanýcýyý atla
                    try (BufferedReader reader = new BufferedReader(new FileReader(KAYITLI_KULLANICILAR_DOSYASI))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            String[] userInfo = line.split(",");
                            if (!userInfo[1].equalsIgnoreCase(email)) {
                                writer.write(line + System.getProperty("line.separator"));
                            }
                        }
                    }
                    
                    // Dosyalari kapat
                    writer.close();
                    // Eski dosyayi sil
                    File oldFile = new File(KAYITLI_KULLANICILAR_DOSYASI);
                    if (!oldFile.delete()) {
                        System.out.println("Eski dosya silinemedi.");
                    }
                    // Gecici dosyanin adini degistir
                    if (!tempFile.renameTo(new File(KAYITLI_KULLANICILAR_DOSYASI))) {
                        System.out.println("Dosya adi degistirilemedi.");
                    }

                    System.out.println("Uye basariyla silindi.");
                    
                } catch (IOException e) {
                    System.out.println("Dosya islemleri sirasinda bir hata olustu: " + e.getMessage());
                }

                break;          
            }
        }
        if (!memberFound) {
            System.out.println("Belirtilen e-postaya sahip bir uye bulunamadi.");
        }
    }
    
    private static int searchBook() {
        System.out.println("\n----- KITAP ARA -----");
        System.out.println("1) Kitap Adina Gore Ara");
        System.out.println("2) Yazar Ismine Gore Ara");
        System.out.println("3) Kitap Turune Gore Ara");
        System.out.print("Arama turunu secin (1-3): ");
        int searchChoice = getChoice(1, 3);
        int found=0;
        switch (searchChoice) {
            case 1:
                found = searchBookByTitle();
                break;
            case 2:
                found = searchBookByAuthor();
                break;
            case 3:
                found = searchBookByCategory();
                break;
        }
        return found;
    }
    
    private static int searchBookByTitle() {
        System.out.print("Aranacak kitabin adini girin: ");
        String title = scanner.nextLine();
        
        System.out.println("\n----- SONUCLAR -----");
        return library.searchBooksByTitle(title, KIRALANAN_KITAPLAR_DOSYASI);
    }

    private static int searchBookByAuthor() {
        System.out.print("Aranacak yazarin adini girin: ");
        String author = scanner.nextLine();
        
        System.out.println("\n----- SONUCLAR -----");
        return library.searchBooksByAuthor(author, KIRALANAN_KITAPLAR_DOSYASI);
    }

    private static int searchBookByCategory() {
        System.out.print("Aranacak kategoriyi girin: ");
        String category = scanner.nextLine();
        
        System.out.println("\n----- SONUCLAR -----");
        return library.searchBooksByCategory(category, KIRALANAN_KITAPLAR_DOSYASI);
    }
}
