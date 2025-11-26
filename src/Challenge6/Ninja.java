package Challenge6;

public class Ninja {

    private String  Name;
    private String  Village;
    private int     Age;


    public Ninja() {
    }

    public Ninja(String name, String village, int age) {
        Name = name;
        Village = village;
        Age = age;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getVillage() {
        return Village;
    }

    public void setVillage(String village) {
        Village = village;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    @Override
    public String toString() {
        return "Ninja{" +
                "Name='" + Name + '\'' +
                ", Village='" + Village + '\'' +
                ", Age=" + Age +
                '}';
    }
}
