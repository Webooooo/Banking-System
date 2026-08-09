package project2458345;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class ReadAccounts {
    public BufferedReader reader;
    public String url;

 
    private LinkedList<String> firstNames = new LinkedList<>();
    private LinkedList<String>  lastNames = new LinkedList<>();
    private LinkedList<Integer> BankAccounts = new LinkedList<>();
    private LinkedList<Integer> BankBalances = new LinkedList<>();


    public ReadAccounts(String URL) {
        this.url = URL;

        try {
            reader = new BufferedReader(new FileReader(url));
            String line;

            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
               
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    firstNames.add(parts[0].trim());
                    lastNames.add(parts[1].trim());
                    BankAccounts.add(Integer.parseInt(parts[2].trim()));
                    BankBalances.add(Integer.parseInt(parts[3].trim()));
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Number parsing failed: " + e.getMessage());
        }
    }

  
    public LinkedList<String> getFirstNames() {
        return firstNames;
    }

    public LinkedList<String> getSecondNames() {
        return lastNames;
    }

    public LinkedList<Integer> getBankAccounts() {
        return BankAccounts;
    }

    public LinkedList<Integer> getBankBalances() {
        return BankBalances;
    }
}