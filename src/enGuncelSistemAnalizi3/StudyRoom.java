package enGuncelSistemAnalizi3;
public class StudyRoom {
	
    private int roomNumber;
    private int capacity;
    private boolean available;
    private boolean reserved; // Yeni eklenen reserved degiskeni
    private int currentOccupancy; // Odada bulunan kisi sayisi
    
    public StudyRoom(int roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.available = true;
        this.reserved = false; // Yeni oda varsayilan olarak rezerve edilmemis durumda
        this.currentOccupancy = 0; // Baslangicta odada kimse yoktur
    }

	public int getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}

    public boolean isReserved() {
        return reserved;
    }
    
    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }
    
    public int getCurrentOccupancy() {
        return currentOccupancy;
    }

    public void setCurrentOccupancy(int currentOccupancy) {
        this.currentOccupancy = currentOccupancy;
    }

	@Override
	public String toString() {
		return
                "Room Number=" + roomNumber +
                ", Capacity=" + capacity +
                ", Occupancy=" + currentOccupancy;
	}
}
