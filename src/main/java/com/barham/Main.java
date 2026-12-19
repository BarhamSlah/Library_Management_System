import com.barham.Book;
import com.barham.Member;

void main(){

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    Book book1 = new Book(1, "Clean Code", "Robert C. Martin", "9780132350884");
    Book book2 = new Book(2, "Effective Java", "Joshua Bloch", "9780134685991");
    Book book3 = new Book(3, "The Pragmatic Programmer", "David Thomas", "9780135957059");
    Book book4 = new Book(4, "Head First Java", "Kathy Sierra", "9781491910771");
    Book book5 = new Book(5, "Java: The Complete Reference", "Herbert Schildt", "9781260440232");

    books.add(book1);
    books.add(book2);
    books.add(book3);
    books.add(book4);
    books.add(book5);

    Member member1 = new Member(1, "Barham", "07701234567", "barham@gmail.com");
    Member member2 = new Member(2, "Ahmed", "07711234567", "ahmed@gmail.com");
    Member member3 = new Member(3, "Sara", "07501234567", "sara@gmail.com");
    Member member4 = new Member(4, "Dilan", "07721234567", "dilan@gmail.com");
    Member member5 = new Member(5, "Karwan", "07511234567", "karwan@gmail.com");

    members.add(member1);
    members.add(member2);
    members.add(member3);
    members.add(member4);
    members.add(member5);

deleteMember(members);

}

public void displayBooks(ArrayList<Book> books ){

    for (Book book : books ){
        System.out.println("--------------------------------");
        System.out.println("           BOOK DETAILS         ");
        System.out.println("--------------------------------");
        System.out.println("ID:         " + book.getId());
        System.out.println("Title:      " + book.getTitle());
        System.out.println("Author:     " + book.getAuthor());
        System.out.println("ISBN:       " + book.getIsbn());
        System.out.println("Available:  " + book.isAvailable());
        System.out.println("--------------------------------");
    }

}

public void displayMember(ArrayList<Member> members){

    for(Member member : members){
        System.out.println("--------------------------------");
        System.out.println("         MEMBER DETAILS         ");
        System.out.println("--------------------------------");
        System.out.println("ID:         " + member.getId());
        System.out.println("Name:       " + member.getName());
        System.out.println("Phone:      " + member.getPhone());
        System.out.println("Email:      " + member.getEmail());
        System.out.println("--------------------------------");
    }

}

public void searchBookByID(ArrayList<Book> books){


    int bookId = Integer.parseInt(IO.readln("Enter book ID: "));

    boolean foundId = false;

        for (Book book : books) {
            if (bookId == book.getId()) {
                System.out.println("The book was found");
                System.out.println("ID:         " + book.getId());
                System.out.println("Title:      " + book.getTitle());
                System.out.println("Author:     " + book.getAuthor());
                System.out.println("ISBN:       " + book.getIsbn());
                System.out.println("Available:  " + book.isAvailable());
                foundId = true;
                break;
            }

        }

    if(!foundId){
        System.out.println("The book was not found");
    }

}

public void searchMembersByName(ArrayList<Member> members) {

    String name = IO.readln("Write name that you search for ");

    boolean foundName = false;

    for (Member member : members) {
        if (name.equalsIgnoreCase(member.getName())) {
            IO.println("----------------------------------------");
            IO.println("             MEMBER FOUND               ");
            IO.println("----------------------------------------");
            IO.println("Member ID:    " + member.getId());
            IO.println("Name:         " + member.getName());
            IO.println("Email:        " + member.getEmail());
            IO.println("Phone:        " + member.getPhone());
            IO.println("----------------------------------------");
foundName = true;
break;
        }

    }

    if(!foundName){
        IO.println("Member was not found");
    }

}


public void searchMembersById(ArrayList<Member> members) {

    int memberId = Integer.parseInt(IO.readln("Enter member ID: "));

    boolean foundID = false;

    for (Member member : members) {
        if (memberId == member.getId()) {
            IO.println("----------------------------------------");
            IO.println("             MEMBER FOUND               ");
            IO.println("----------------------------------------");
            IO.println("Member ID:    " + member.getId());
            IO.println("Name:         " + member.getName());
            IO.println("Email:        " + member.getEmail());
            IO.println("Phone:        " + member.getPhone());
            IO.println("----------------------------------------");
            foundID = true;
            break;
        }

    }

    if(!foundID){
        IO.println("Member was not found");
    }

}

public void updateMember(ArrayList<Member> members){

    int memberId = Integer.parseInt(IO.readln("Enter member ID: "));

    boolean memberFound = false;

    for(Member member : members){
      if(memberId == member.getId()){
String phoneNumber = IO.readln("Enter new number phone: ");
member.setPhone(phoneNumber);
String email = IO.readln("Enter new email: ");
member.setEmail(email);
IO.println("Email:        " + member.getEmail());
IO.println("Phone:        " + member.getPhone());
IO.println("Info was updateded successfully");
memberFound = true;
break;
      }
    }

if(!memberFound){
  IO.println("Member not found \nYou cannot update member's info");
}

}

public void deleteMember(ArrayList<Member> members){

    int memberId = Integer.parseInt(IO.readln("Enter member ID: "));

    boolean foundMember = false;

    for(Member member : members){
        if(memberId == member.getId()){
            members.remove(member);
            IO.println("Member was deleted successfully");
            foundMember = true;
            break;
        }
    }

    if(!foundMember){
      IO.println("Member was not found\nYou can not delete member");
    }

}