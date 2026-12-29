package lab7.gui;
import lab7.*;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFrame extends JFrame {

    
    public static final String LOGIN = "LOGIN";
    public static final String HOME = "HOME";
    public static final String ADD = "ADD";
    public static final String VIEW = "VIEW";
    public static final String SEARCH = "SEARCH";
    public static final String DEPT = "DEPARTMENT";
    public static final String SALARY = "SALARY";
    public static final String MANUAL = "MANUAL";
    public static final String ABOUT = "ABOUT";

    
    private final CardLayout cards;  //stack panels on top of each other and shows one at a time
    private final JPanel container;  //where the panel lives
   

    private final EmployeeService es;
    private final DepartmentService ds;
    private final Manager manager;

    public MainFrame(EmployeeService es, DepartmentService ds, Manager manager) {

        this.es = es;
        this.ds = ds;
        this.manager = manager; //stored to pass to other panels

        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        cards = new CardLayout(); 
        container = new Theme.BackgroundPanel();    //a panel that puts the background
        container.setLayout(cards);//tells the container to use the card layout
        buildPanels();//create every screen
        add(container);//put the container inside the frame

        showPanel(LOGIN);

    }

    private void buildPanels() {
        //panels can call frame.showPanel(...) later.
        addCard(new LoginPanel(this, manager),         LOGIN);
        addCard(new HomePanel(this),                   HOME);
        addCard(new AddEmployeePanel(this, es, ds),    ADD);
        addCard(new ViewEmployeesPanel(this, es, ds),  VIEW);
        addCard(new SearchPanel(this, es),             SEARCH);
        addCard(new DepartmentManagePanel(this, ds),   DEPT);
        addCard(new SalaryInfoPanel(this, ds),         SALARY);
        addCard(new UserManualPanel(this),             MANUAL);
        addCard(new AboutAuthorPanel(this),            ABOUT);
    }
    //add a panel to the card layout

    private void addCard(JPanel panel, String name) {
    panel.setName(name);
    panel.setOpaque(false);
    container.add(panel, name);
}

    public void showPanel(String name) {
        //first we make sure that we are logged in to access anything 
        if (!name.equals(LOGIN) && !manager.isLoggedIn()) {
            name = LOGIN;
        }

        //find the panel and refresh it
        for (java.awt.Component c : container.getComponents()) {
            if (name.equals(c.getName()) && c instanceof Refreshable) {
                ((Refreshable) c).refresh();
            }
        }
        cards.show(container, name);
    }

    public void logout() {
        manager.logout();
        showPanel(LOGIN);
    }
    
}
