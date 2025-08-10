import javax.swing.SwingUtilities;

public class main {
    public static void main(String[] args) {
        // Create an instance of the JDBCExample class
        JDBCExample dbConnection = new JDBCExample();

        // Connect to the database and create the table
        dbConnection.connect();

        // Insert an item into the database
        dbConnection.addItemToDatabase("Apple", 5, 20.0, 10.0, 90.0);  // Example of inserting an item

        // Close the connection
        dbConnection.close();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create the GroceryBillingWithDelete instance and make the frame visible
                GroceryBillingWithDelete g = new GroceryBillingWithDelete();
                g.getFrame().setVisible(true); // Make the frame visible
            }
        });

    }
}
//javac -cp .;"C:\Ruzki\New folder\mysql\mysql.jar" main.java
//java -cp .;"C:\Ruzki\New folder\mysql\mysql.jar" main
