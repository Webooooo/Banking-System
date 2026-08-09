package project2458345;

import java.util.LinkedList;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;


public class GUI extends JFrame {
	//private static final long serialVersionUID=1L;
    private LinkedList<Account> globalAccounts;
    private StringBuilder sbAllData = new StringBuilder();

    private JLabel showAllData;
    private JButton showAllButton, depositButton, withdrawButton, transferButton;
    private JTextField accDeposit, depositInput;
    private JTextField accWithdraw, withdrawInput;
    private JTextField acc1Transfer,transferAmount, acc2Transfer;

    public GUI(LinkedList<Account> accounts) {
        super("Banking System");
        setLayout(null);

       
        globalAccounts = accounts;

      
        for (Account acc : globalAccounts) {
            sbAllData.append(acc.getFirstName()).append(" ");
            sbAllData.append(acc.getLastName()).append(" - Account Number: ");
            sbAllData.append(acc.getAccountNumber()).append(" - Balance: £");
            sbAllData.append(acc.getBalance()).append("\n");
        }

       
        showAllData = new JLabel("<html>" + sbAllData.toString().replaceAll("\n", "<br>") + "</html>");
        
        showAllData.setBounds(30, 30, 400, 300);

   
        showAllButton = new JButton("Show All");
        showAllButton.setBounds(450, 20, 100, 30);

        depositButton = new JButton("Deposit");
        depositButton.setBounds(300, 340, 100, 30);
        
        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(300, 380, 100, 30);

        transferButton = new JButton("Transfer");
        transferButton.setBounds(400, 420, 100, 30);

       
        accDeposit = new JTextField("Acc# to deposit");
        depositInput = new JTextField("Amount to deposit ");
        accWithdraw = new JTextField("Acc# to Withdraw");
        withdrawInput = new JTextField("Amount to withdraw");
        acc1Transfer = new JTextField("From Account");
        acc2Transfer = new JTextField("To Account");
        transferAmount = new JTextField("Amount");

       
        accDeposit.setBounds(20, 340, 100, 30);
        depositInput.setBounds(130, 340, 115, 30);
        accWithdraw.setBounds(20, 380, 100, 30);
        withdrawInput.setBounds(130, 380, 115, 30);
        acc1Transfer.setBounds(20, 420, 100, 30);
        acc2Transfer.setBounds(130, 420, 100, 30);
        transferAmount.setBounds(240, 420, 100, 30);

        
        add(showAllData);
        add(showAllButton);
        add(depositButton);
        add(withdrawButton);
        add(transferButton);
        add(accDeposit);
        add(depositInput);
        add(accWithdraw);
        add(withdrawInput);
        add(acc1Transfer);
        add(acc2Transfer);
        add(transferAmount);

       
        HandlerClass handler = new HandlerClass();
        showAllButton.addActionListener(handler);
        depositButton.addActionListener(handler);
        withdrawButton.addActionListener(handler);
        transferButton.addActionListener(handler);
    }

    private class HandlerClass implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == showAllButton) {
                sbAllData.setLength(0);
                for (Account acc : globalAccounts) {
                	sbAllData.append(acc.getFirstName()).append(" ");
                    sbAllData.append(acc.getLastName()).append(" - Account Number: ");
                    sbAllData.append(acc.getAccountNumber()).append(" - Balance: £");
                    sbAllData.append(acc.getBalance()).append("\n");
                }
                showAllData.setText("<html>" + sbAllData.toString().replaceAll("\n", "<br>") + "</html>");
            }

            if (e.getSource() == depositButton) {
                try {
                    int accNum = Integer.parseInt(accDeposit.getText());
                    int amount = Integer.parseInt(depositInput.getText());
                    for (Account acc : globalAccounts) {
                        if (acc.getAccountNumber() == accNum) {
                            acc.deposit(amount);
                            showAllData.setText("<html>" + sbAllData.toString().replaceAll("\n", "<br>") + "</html>");
                            break;
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Deposit validation failed.");
                }
            }

            if (e.getSource() == withdrawButton) {
                try {
                    int accNum = Integer.parseInt(accWithdraw.getText());
                    int amount = Integer.parseInt(withdrawInput.getText());
                    for (Account acc : globalAccounts) {
                        if (acc.getAccountNumber() == accNum) {
                            acc.withdraw(amount);
                            showAllData.setText("<html>" + sbAllData.toString().replaceAll("\n", "<br>") + "</html>");
                            break;
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Withdrawal input error.");
                }
            }

            if (e.getSource() == transferButton) {
                try {
                    int fromAcc = Integer.parseInt(acc1Transfer.getText());
                    int toAcc = Integer.parseInt(acc2Transfer.getText());
                    int amount = Integer.parseInt(transferAmount.getText());
                    Account a1 = null, a2 = null;

                    for (Account acc : globalAccounts) {
                        if (acc.getAccountNumber() == fromAcc) a1 = acc;
                        if (acc.getAccountNumber() == toAcc) a2 = acc;
                    }

                    if (a1 != null && a2 != null && a1.getBalance() >= amount) {
                        a1.withdraw(amount);
                        a2.deposit(amount);
                    } else {
                        JOptionPane.showMessageDialog(null, "Transfer failed. Confirm account numbers or balance.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "transfer validation failed.");
                }
            }
        }
    }
}