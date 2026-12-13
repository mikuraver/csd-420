/*
 * Rebecca Palmer
 * CSD 420
 * Assignment 10.2
 * 12/13/26
 */

/*
 * This code will create a method that stores and updates fan information
 * in a MySQL database called "databasedb". It will contain a Display button
 * to show the created record, and an Update button to commit that record to
 * the database using the Swing GUI. It will not create or delete the table.
 */

/*IMPORTS*/
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class PalmerStoreData extends JFrame {
    //Database Connection Credentials.
    private static final String URL = "jdbc:mysql://localhost:3306/databasedb";
    private static final String USER = "student1";
    private static final String PASSWORD = "pass";
    
    /*Method to store and update database data*/
    public void storeData() {
        //Creates the Swing window.
        setTitle("Fan Database Manager");
        setSize(400, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        //Creates a container with text input fields
        JPanel textPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        textPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        
        textPanel.add(new JLabel("Fan ID:"));
        JTextField idField = new JTextField(); //ID Input
        textPanel.add(idField);
        
        textPanel.add(new JLabel("First Name:"));
        JTextField firstNameField = new JTextField(); //First Name Input
        textPanel.add(firstNameField);
        
        textPanel.add(new JLabel("Last Name:"));
        JTextField lastNameField = new JTextField(); //Last Name Input
        textPanel.add(lastNameField);
        
        textPanel.add(new JLabel("Favorite Team:"));
        JTextField favTeamField = new JTextField(); //Favorite Team Input
        textPanel.add(favTeamField);
        
        //Creates a container with all buttons.
        JPanel btnPanel = new JPanel(new FlowLayout (FlowLayout.CENTER, 15, 5));
        JButton displayBtn = new JButton("Display");
        btnPanel.add(displayBtn); //Display Button
        
        JButton updateBtn = new JButton("Update");
        btnPanel.add(updateBtn); //Update Button
        
        //Creates a text label that changes with actions.
        JLabel instructLbl = new JLabel("Please enter an ID to begin",
                                        SwingConstants.CENTER);
        instructLbl.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        //Adds and sets layout for the containers in the frame.
        add(textPanel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(instructLbl, BorderLayout.SOUTH);
        
        //Display button actions.
        displayBtn.addActionListener(e -> {
            String idText = idField.getText().trim();
            //Displays message if ID field is blank.
            if (idText.isEmpty()) {
                instructLbl.setText("Please enter a valid Fan ID.");
                return;
            }
            
            //SQL statement to select data that will be displayed.
            String sql = "SELECT firstname, lastname, favoriteteam FROM fans "
                       + "WHERE ID = ?";
            
            //Connects to DB and prepares sql statement.
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
                int id = Integer.parseInt(idText); //Converts ID to int.
                pstmt.setInt(1, id); //Adds int to sql string.
                
                //Executes SQL query and displays results in text fields.
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        firstNameField.setText(rs.getString("firstname"));
                        lastNameField.setText(rs.getString("lastname"));
                        favTeamField.setText(rs.getString("favoriteteam"));
                        instructLbl.setText("Displaying record for ID: " + id);
                    }
                    else {
                        firstNameField.setText("");
                        lastNameField.setText("");
                        favTeamField.setText("");
                        instructLbl.setText("No record found for ID: " + id);
                    }
                }
            }
            
            //Exception catches for non-number and database connection errors.
            catch (NumberFormatException ex) {
                instructLbl.setText("Invalid ID. Please enter an integer.");
            }
            catch (SQLException ex) {
                instructLbl.setText("Could not connect to database.");
            }
        });
        
        //Update button actions.
        updateBtn.addActionListener(e -> {
            //Displays message if ID field is blank.
            String idText = idField.getText().trim();
            if (idText.isEmpty()) {
                instructLbl.setText("Please enter a Fan ID to update.");
                return;
            }
            
            //SQL statement to update database with data entered in text fields.
            String sql = "UPDATE fans SET firstname = ?, lastname = ?,"
                    + "favoriteteam = ? WHERE ID = ?";
            
            //Connects to DB and prepares sql statement.
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
                int id = Integer.parseInt(idText); //Converts ID to int.
                
                //Adds text from fields to sql statement.
                pstmt.setString(1, firstNameField.getText().trim());
                pstmt.setString(2, lastNameField.getText().trim());
                pstmt.setString(3, favTeamField.getText().trim());
                pstmt.setInt(4, id);
                
                //Executes sql statement to update the DB.
                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    instructLbl.setText("Updated record for ID: " + id);
                }
                else {
                    instructLbl.setText("No record found for ID: " + id);
                }
            }
            
            //Exception catches for non-number and database connection errors.
            catch (NumberFormatException ex) {
                instructLbl.setText("Invalid ID. Please enter an integer.");
            }
            catch (SQLException ex) {
                instructLbl.setText("Could not connect to database.");
            }
        });
        
        setVisible(true); //Displays Swing GUI.
    }
    
    /*MAIN METHOD*/
    public static void main(String[] args) {
        PalmerStoreData application = new PalmerStoreData(); //Class object.
        application.storeData(); //Calls storeData() method.
    }    
}