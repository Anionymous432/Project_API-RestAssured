
public class POJO {
     String name;
     String loaction;
     String phone;
     String[] course;


    // Getters
    public String getName() {
        return name;
    }

    public String getLoaction() {
        return loaction;
    }

    public String getPhone() {
        return phone;
    }

    public String[] getCourse(String[] arr) {
        return course;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLoaction(String loaction) {
        this.loaction = loaction;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCourse(String[] course) {
        this.course = course;
    }
}