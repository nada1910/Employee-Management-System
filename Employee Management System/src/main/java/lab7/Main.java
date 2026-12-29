package lab7;
import lab7.gui.MainFrame;
import javax.swing.*;
public class Main {
    public static void main(String[] args){
 
        //invoke later puts the task in the queue to be executed by the gui thread
        SwingUtilities.invokeLater(() -> {
            try {
                FileHandler fileHandler = new FileHandler();
                fileHandler.ensureDataFolder();                                 
                DepartmentService ds = new DepartmentService(fileHandler);    
                EmployeeService es = new EmployeeService(fileHandler, ds);      
                Manager manager = new Manager();                                 
                MainFrame frame = new MainFrame(es, ds, manager);                
                frame.setVisible(true);
                if (!fileHandler.getWarnings().isEmpty())
                    JOptionPane.showMessageDialog(frame,
                    fileHandler.getWarnings().size() + " record(s) in the data file were skipped.\nA backup was saved as data/employees.bak.",
                    "Data Warning", JOptionPane.WARNING_MESSAGE);  
                    //return number of warnings
                }
            //java jumps to the catch if the try block throw any exception
            catch (Exception ex) {
        
                JOptionPane.showMessageDialog(null,
                        "The application could not start:\n" + ex.getMessage(),
                        "Startup Error", JOptionPane.ERROR_MESSAGE);//make it red
                System.exit(1);
            }
        });
    }   
}