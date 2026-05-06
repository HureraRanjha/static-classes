package com.pluralsight;

public class Main
{
    public static void main(String[] args)
    {
        //String firstname and lastname
        System.out.println(NameFormatter.format("Hurera", "Ranjha"));

        System.out.println(NameFormatter.format("Dr.", "Hurera", "S", "Ranjha", "PhD"));
        System.out.println(NameFormatter.format("", "Hurera", "S", "Ranjha", "PhD"));
        System.out.println(NameFormatter.format("Dr.", "Hurera", "", "Ranjha", "PhD"));

        System.out.println(NameFormatter.format("Dr. Mel B Johnson, PhD"));
    }
}
