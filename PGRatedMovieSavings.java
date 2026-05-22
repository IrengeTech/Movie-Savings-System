public class PGRatedMovieSavings implements MovieSavings
{
    // Private fields
    private String name;
    private String age;

    // Constructor
    public PGRatedMovieSavings(String n, String a)
    {
        name = n;
        age = a;
    }

    // Getter for name
    public String getName()
    {
        return name;
    }

    // Getter for age
    public String getAge()
    {
        return age;
    }

    // Setter for name
    public void setName(String name)
    {
        this.name = name;
    }

    // Setter for age
    public void setAge(String age)
    {
        this.age = age;
    }

    // Display savings
    @Override
    public String displaySavings()
    {
        return "Name:      " + name +
               "\nAge:       " + age +
               "\nSavings: $4.00 off a PG-Rated Movie\n";
    }
}