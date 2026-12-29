package lab7;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    
    // Variables
    private final List<Employee> employees = new ArrayList();
    private final FileHandler fileHandler;
    private final DepartmentService departmentService;
    
    public EmployeeService(FileHandler fh, DepartmentService ds) throws ValidationException
    {
        this.fileHandler = fh;
        this.departmentService = ds;
        this.employees.addAll(fileHandler.loadEmployees(departmentService.getAll()));
    }
    
    public void addEmployee(Employee e) throws ValidationException
    {
        Validator.validateEmployee(e);
        
        if(idExists(e.getId()))
            throw new ValidationException("An employee with this id already exists");
        
        employees.add(e);
        try{
            fileHandler.saveEmployees(employees);
        } catch (ValidationException ex) {
            employees.remove(e);   
            throw ex;
            
        }
    }
    
    public boolean idExists(int id)
    {
        for (Employee e : employees) {
            if (e.getId() == id) return true;
        }
        return false;
    }
        
    public Employee getById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }     

    public List<Employee> searchByDepartment(String deptName) {
        List<Employee> found = new ArrayList<>();
        if (deptName == null) {
            return found;
        }
        String wanted = deptName.trim();
        for (Employee e : employees) {
            if (e.getDepartment().getName().equalsIgnoreCase(wanted)) {
                found.add(e);
            }
        }
        return found;
    }

    public List<Employee> getAll(){
        return new ArrayList<>(employees);
    }
    
    public double getSalary(Employee e){
        return e.calculateSalary(departmentService.getRates()); 
    }

    public void deleteEmployee(int id) throws ValidationException{
        Employee e = getById(id);

        if(e == null)
            throw new ValidationException("Employee not found");

        employees.remove(e);

        try{
            fileHandler.saveEmployees(employees);
        }
        catch(ValidationException ex){
            employees.add(e);
            throw ex;
        }
    }
   
    public void updateEmployee(Employee updated) throws ValidationException{
        int index = -1;

        for(int i = 0; i < employees.size(); i++){
            if(employees.get(i).getId() == updated.getId()){
                index = i;
                break;
            }
        }

        if(index == -1)
            throw new ValidationException("Employee not found");

        Employee old = employees.get(index);
        employees.set(index, updated);

        try{
            fileHandler.saveEmployees(employees);
        }
        catch(ValidationException ex){
            employees.set(index, old);
            throw ex;
        }
    }
    
}
