public abstract class LibraryItem {
    private int id;
    private String title;
    private String typeName;
    private double dailyLateFee;
    private int borrowerId;

    public LibraryItem(int id, String title, String typeName, double dailyLateFee) {
        this.id = id;
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowerId = 0;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (isAvailable() && memberId > 0) {
            borrowerId = memberId;
            return true;
        }
        return false;
    }

    public boolean returnBy(int memberId) {
        if (!isAvailable() && borrowerId == memberId) {
            borrowerId = 0;
            return true;
        }
        return false;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * dailyLateFee;
    }

    public abstract String getExtraDetail();

    public String getSummary() {
        String status = isAvailable() ? "Available" : "Borrowed by ID " + borrowerId;
        return typeName + " - ID: " + id + " - Title: " + title + " - " + getExtraDetail() + " - " + status;
    }
}
