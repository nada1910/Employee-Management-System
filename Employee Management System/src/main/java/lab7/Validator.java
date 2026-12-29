package lab7;
import java.util.List;

public class Validator {
    public static void requireNotEmpty(String value, String fieldName) throws ValidationException {
        if(value == null || value.trim().isEmpty()) {
            throw new ValidationException(fieldName + " must not be  empty.");
        }
        if(value.contains(",")) {
            throw new ValidationException(fieldName + " must not contain commas.");
        }
    }
    public static void validateId(int id, String fieldName) throws ValidationException {
        if(id <= 0) {
            throw new ValidationException(fieldName + " must be a positive whole number");
        }
    }

    public static void validateDepartment(Department d, List<Department> all) throws ValidationException {
        if(d == null) {
            throw new ValidationException("Please select a department.");
        }
        if(all == null || !all.contains(d)) {
            throw new ValidationException("The selected department does not exist.");
        }
    }
    public static void  validateDepartmentUnique(int id, String name, List<Department> all) throws ValidationException {
        requireNotEmpty(name, "Department Name");
        String trimmed = name.trim();
        if(all != null) {
            for(Department existing: all) {
                if(existing.getName().equalsIgnoreCase(trimmed)) {
                    throw new ValidationException("Department " + trimmed +  " already exists.");
                }
                if(existing.getId() == id) {
                    throw new ValidationException("Department ID " + id +  " already exists.");
                }
            }
        }
    }
    public static void validateCredentials(String username,String password)
              throws ValidationException {
        if(username==null || username.trim().isEmpty()){
            throw new ValidationException("Username Must Not Be Empty");
           
        }
        if(password==null || password.isEmpty()){
            throw new ValidationException("Password Must Not Be Empty");
        }
        
        
    }
    public static void validateSearchQuery(String search)
            throws ValidationException{
                if(search==null || search.trim().isEmpty()){
            throw new ValidationException("Search Query Must Not Be Empty");
           
        }
            }
    public static void validateName(String name)throws ValidationException{
        if(name==null||name.trim().isEmpty()){
            throw new ValidationException("Name Must Not Be Empty");
        }
        if(!name.matches("[a-zA-Z ]+")){
            throw new ValidationException("Fullname must contain letters only.");
        }
    }

    public static void validateNameD(String name)throws ValidationException{
        if(name==null||name.trim().isEmpty()){
            throw new ValidationException("Name Must Not Be Empty");
        }
        if(!name.matches("[a-zA-Z ]+")){
            throw new ValidationException("Department name must contain letters only.");
        }
    }    
    
    public static int parseInt(String text, String fieldName) throws ValidationException
    {
        if (text == null || text.trim().isEmpty())
            throw new ValidationException(fieldName + " is required.");
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException(fieldName + " must be a whole number.");
        }
    }
    
    public static double parseDouble(String text, String fieldName) throws ValidationException
    {
        if (text == null || text.trim().isEmpty())
            throw new ValidationException(fieldName + " is required.");
        try {
            double value = Double.parseDouble(text.trim());
            if (Double.isNaN(value) || Double.isInfinite(value))
                throw new ValidationException(fieldName + " must be a valid number.");
            return value;
        } catch (NumberFormatException e) {
            throw new ValidationException(fieldName + " must be a valid number.");
        }
    }
    
    public static void validateId(int id) throws ValidationException
    {
        if (id <= 0)
            throw new ValidationException("Employee ID must be a positive whole number.");
    }
    
    // Age must be > 0
    public static void validateAge(int age) throws ValidationException
    {
        if (age <= 20)
            throw new ValidationException("Age must be greater than 20.");
    }
    
    public static void validateNonNegative(double v, String fieldName) throws ValidationException
    {
        if (v < 0)
            throw new ValidationException(fieldName + " must not be negative.");
    }
    
    public static void validateType(String type) throws ValidationException
    {
        if (!"Full-Time".equals(type) && !"Part-Time".equals(type))
            throw new ValidationException("Employee type must be Full-Time or Part-Time.");
    }
    
    public static void validateEmployee(Employee e) throws ValidationException
    {
        if (e == null)
            throw new ValidationException("Employee must not be null.");

        validateId(e.getId());
        requireNotEmpty(e.getName(), "Full Name");
        validateAge(e.getAge());
        requireNotEmpty(e.getPosition(), "Position");
        validateType(e.getType());

        if (e instanceof FullTimeEmployee)
            validateNonNegative(((FullTimeEmployee) e).getBonus(), "Bonus");
        else if (e instanceof PartTimeEmployee)
            validateNonNegative(((PartTimeEmployee) e).getHoursWorked(), "Hours Worked");
    }
    public static void validateForUpdate(Employee e, EmployeeService es) throws ValidationException {
        validateEmployee(e);

        if (es == null) {
            throw new ValidationException("Employee service is not available.");
        }

        if (!es.idExists(e.getId())) {
            throw new ValidationException("Employee no longer exists.");
        }
    }
    public static void validateSelection(int selectedRow) throws ValidationException {
        if (selectedRow < 0) {
            throw new ValidationException("Please select an employee.");
        }
    }
    public static void validateSelectionD(int selectedRow) throws ValidationException {
        if (selectedRow < 0) {
            throw new ValidationException("Please select a department.");
        }
    }
    
}

