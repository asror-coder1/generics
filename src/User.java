public class User {
    public String firstname;
    public String lastname;
    public int age;
    public String addres;

    public User(String firstname, String lastname, int age, String addres) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.addres = addres;
    }

    public User() {
    }


    public String getAddres() {
        return addres;
    }

    public void setAddres(String addres) {
        this.addres = addres;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
}
