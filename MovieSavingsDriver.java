import java.util.ArrayList;
import java.util.Scanner;

public class MovieSavingsDriver
{
    // Method to validate age
    public static void validAge(String age)
            throws AgeException
    {
        // Check if age length is valid
        if(age.length() < 1 || age.length() > 2)
        {
            throw new AgeException(
                "Age must contain one or two digits"
            );
        }

        int userAge;

        // Check if age is numeric
        try
        {
            userAge = Integer.parseInt(age);
        }
        catch(NumberFormatException e)
        {
            throw new AgeException(
                "Age must be a valid number"
            );
        }

        // Check age range
        if(userAge < 5 || userAge > 17)
        {
            throw new AgeException(
                "You must be between 5 and 17 to be eligible for savings"
            );
        }
    }

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        // ArrayLists
        ArrayList<GRatedMovieSavings> gMovieList =
                new ArrayList<>();

        ArrayList<PGRatedMovieSavings> pgMovieList =
                new ArrayList<>();

        String choice = "Y";

        // Loop for entering users
        while(choice.equalsIgnoreCase("Y"))
        {
            System.out.print("Enter Name: ");
            String name = input.nextLine();

            System.out.print("Age: ");
            String age = input.nextLine();

            try
            {
                // Validate age
                validAge(age);

                int userAge = Integer.parseInt(age);

                System.out.println(
                    "\nUser is of valid age to get a discount"
                );

                // Ages 5-12
                if(userAge >= 5 && userAge <= 12)
                {
                    GRatedMovieSavings gUser =
                        new GRatedMovieSavings(name, age);

                    gMovieList.add(gUser);

                    System.out.println(
                        name +
                        " is eligble for savings on a G-Rated movie"
                    );
                }

                // Ages 13-17
                else if(userAge >= 13 && userAge <= 17)
                {
                    PGRatedMovieSavings pgUser =
                        new PGRatedMovieSavings(name, age);

                    pgMovieList.add(pgUser);

                    System.out.println(
                        name +
                        " is eligble for savings on a PG-Rated movie"
                    );
                }
            }
            catch(AgeException e)
            {
                System.out.println("\n" + e.getMessage());
            }

            // Ask user to continue
            System.out.print(
                "\nWould you like to enter another name? (Y/N): "
            );

            choice = input.nextLine();

            System.out.println();
        }

        // Display savings lists
        System.out.println(
            "**********Savings List***********\n"
        );

        // Display G-Movie Savers
        System.out.println("****G-Movie Savers****\n");

        for(GRatedMovieSavings saver : gMovieList)
        {
            System.out.println(saver.displaySavings());
        }

        // Display PG-Movie Savers
        System.out.println("****PG-Movie Savers****\n");

        for(PGRatedMovieSavings saver : pgMovieList)
        {
            System.out.println(saver.displaySavings());
        }

        input.close();
    }
}