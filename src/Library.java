public class Library {
    private LibraryItem[] items = new LibraryItem[10];
    private int itemCount = 0;
    private Member[] members = new Member[10];
    private int memberCount = 0;

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Invalid item.");
            return false;
        }
        if (itemCount >= items.length) {
            System.out.println("Library is full.");
            return false;
        }
        if (item.getId() <= 0 || item.getTitle() == null || item.getTitle().trim().isEmpty()) {
            System.out.println("Invalid item details.");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Item ID already exists.");
            return false;
        }
        items[itemCount] = item;
        itemCount++;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Invalid member.");
            return false;
        }
        if (memberCount >= members.length) {
            System.out.println("Members list is full.");
            return false;
        }
        if (member.getId() <= 0 || member.getName() == null || member.getName().trim().isEmpty()) {
            System.out.println("Invalid member details.");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Member ID already exists.");
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member m = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (m == null) {
            System.out.println("Member not found.");
            return false;
        }
        if (item == null) {
            System.out.println("Item not found.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Item is already borrowed.");
            return false;
        }
        if (!m.canBorrow()) {
            System.out.println("Member reached max limit.");
            return false;
        }

        item.borrowBy(memberId);
        m.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        if (daysLate < 0) {
            System.out.println("Late days cannot be negative.");
            return -1;
        }
        Member m = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (m == null) {
            System.out.println("Member not found.");
            return -1;
        }
        if (item == null) {
            System.out.println("Item not found.");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("Item is not borrowed.");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("This member did not borrow this item.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        item.returnBy(memberId);
        m.removeBorrowed();
        return fee;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items found.");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members found.");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}
