package DigitalLibrarySystem;

public class Admin extends User{

    public Admin(String name, String surname, String userId, String email){
        super(name, surname, userId, email);
        super.setAdmin(true);
    }

    @Override
    public String toString(){
        return "[Admin:" + printDetails() + "]";
    }
}
