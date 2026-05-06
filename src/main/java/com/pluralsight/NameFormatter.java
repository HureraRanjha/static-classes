package com.pluralsight;

public class NameFormatter
{
    private NameFormatter(){}

    public static String format(String firstName, String lastName)
    {
        return lastName + ", " + firstName;
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix)
    {
        if (!prefix.isEmpty()) prefix += " ";
        if (!middleName.isEmpty()) middleName += ", ";
//        if (!suffix.isEmpty()) suffix = suffix;

        return lastName + ", " + prefix + firstName + " " + middleName + suffix;
    }

    public static String format(String fullName)
    {
        String[] splitName = fullName.split(" ");
        String formattedName = "";
        for(String s: splitName)
        {
            if(!s.isEmpty())
            {
                s = s + " ";
            }
        }
        formattedName = splitName[3] + splitName[0] + splitName[1] + splitName[2] + splitName[4].trim();

        return formattedName;
    }


}
