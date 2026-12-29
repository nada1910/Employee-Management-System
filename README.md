# Employee Management System

A Java Swing desktop app for managing employees and departments. You log in, add employees (full-time or part-time), view/update/delete them, search, and manage department salary rates. Everything is saved in plain text files, so no database is needed.

**Team:** Amr, Farah Elsaid, Farah Ahmed, Nada

---

## How salary is calculated

| Type | Formula |
|------|---------|
| Full-Time | Department monthly salary + bonus |
| Part-Time | Department hourly rate × hours worked |

Salary is **never stored** on the employee. It is calculated from the department's current rates, so changing a department's rates changes everyone's salary in it right away.

---

## Run it

| Username | Password |
|----------|----------|
| `nada` | `nadaa1910` |

---

## How the project is organized

Code is in package `lab7` (logic) and `lab7.gui` (screens).

```
Main  ->  creates FileHandler, DepartmentService, EmployeeService, Manager, MainFrame

MainFrame (CardLayout) shows one panel at a time:
  LoginPanel, HomePanel, AddEmployeePanel, ViewEmployeesPanel, SearchPanel,
  DepartmentManagePanel, SalaryInfoPanel, UserManualPanel, AboutAuthorPanel

Employee (abstract)
  |-- FullTimeEmployee
  |-- PartTimeEmployee

Services: EmployeeService, DepartmentService
Helpers:  Validator, ValidationException, FileHandler, Theme, Refreshable
```

**Data files** (all inside the `data` folder, created automatically):

| File | What it holds |
|------|---------------|
| `employees.txt` | ID, name, age, department ID, position, bonus or hours |
| `departments.txt` | ID, name, full-time salary, hourly rate |
| `employees.bak` | Backup made when bad or duplicate employee lines are found while loading |

---

## Who did what

### Farah Elsaid: employees, validation, add screen, home, manual

| File | What it does |
|------|--------------|
| `Employee` | Abstract parent class: id, name, age, department, position. Validates everything it receives |
| `FullTimeEmployee` | Adds `bonus`. Salary = department monthly salary + bonus. Type text `"Full-Time"` |
| `PartTimeEmployee` | Adds `hoursWorked`. Salary = hourly rate × hours. Type text `"Part-Time"` |
| `EmployeeService` | Keeps the employee list in memory and saves it to file |
| `Validator` | One place for all the input checks (shared by everyone) |
| `AddEmployeePanel` | The "Add Employee" form |
| `HomePanel` | The home menu with the navigation buttons and Logout |
| `UserManualPanel` | A read-only page with short steps for every feature |

**Employee classes**
- Each employee has two constructors: one that creates a **new** ID automatically, and one that takes an ID **loaded from the file**. When loading, the app moves the ID counter forward so new employees never reuse an old ID.
- `toCsv()` turns an employee into one line for the file, starting with `FULL` or `PART`.
- Setters check the new value before changing anything.

**EmployeeService methods I wrote:** `addEmployee`, `idExists`, `getById`
- `addEmployee` validates the employee, rejects duplicate IDs, adds it, then saves. If saving fails, it removes the employee again so the list matches the file.

**Validator methods I wrote**

| Method | Checks |
|--------|--------|
| `requireNotEmpty` | Not empty and no commas (commas would break the file format) |
| `validateId(int)` | ID is a positive number |
| `parseInt` / `parseDouble` | Text turns into a number, with a clear error if not (also rejects NaN/infinity) |
| `validateAge` | Age must be **greater than 20** |
| `validateNonNegative` | Bonus / hours / rates are not negative |
| `validateType` | Type is exactly "Full-Time" or "Part-Time" |
| `validateEmployee` | Runs all of the above on a whole employee |

**AddEmployeePanel**
- Fields: name, age, department, position, type, and either bonus (full-time) or hours worked (part-time). The unused field is hidden.
- A label under the form shows the selected department's rate, and it changes with the type.
- **Save** builds the employee, validates it, and calls `es.addEmployee`. Errors show in a dialog.
- **Clear** empties the form. **Back to Home** returns to the menu.
- `refresh()` reloads the department list each time the panel is shown, so new departments appear.

### Amr: file handling, view/edit/delete, update logic

| File | What it does |
|------|--------------|
| `FileHandler` | Saves and loads employees and departments (TXT files) |
| `ViewEmployeesPanel` | Table of all employees with a department filter, plus edit and delete |
| `ValidationException` | The error type shown to the user in dialogs |

**FileHandler**
- `ensureDataFolder()` creates the `data` folder.
- `saveDepartments` / `loadDepartments` store department names and rates. Bad lines are skipped.
- `saveEmployees` / `loadEmployees` store and rebuild employees. Each line becomes a `FullTimeEmployee` or `PartTimeEmployee` through `parseLine`.
- Invalid or duplicate-ID lines are skipped, a backup `employees.bak` is made, and `getWarnings()` reports what was skipped.

**ViewEmployeesPanel**
- Columns: ID, Name, Age, Department, Position, Type, Salary.
- Pick a department in the filter to narrow the list.
- Click a row to load that employee into the edit fields (bonus field for full-time, hours field for part-time).
- **Save Changes** validates and updates. **Delete** asks for confirmation first. **Back to Home** returns.
- `refresh()` reloads the table every time you open the screen.

**EmployeeService methods I wrote:** `getAll`, `getSalary`, `deleteEmployee`, `updateEmployee`
- `getAll` returns a **copy** of the list so other code can't change the original by accident.
- `deleteEmployee` and `updateEmployee` change the list, then save. If saving fails, they **undo** the change so memory and file never disagree.

**Validator methods I wrote:** `validateSelection` ("Please select an employee."), `validateSelectionD` ("Please select a department."), `validateName`, `validateNameD` (letters and spaces only), `validateForUpdate` (employee is valid and its ID still exists).

### Farah Ahmed: departments and salary rates

| File | What it does |
|------|--------------|
| `DepartmentNames` | Interface with the 5 default department names |
| `Department` | A department with a fixed `id` and a validated `name`. `equals`/`hashCode` use only the ID, so it works as a map key and in drop-downs |
| `SalaryRates` | Two maps: full-time monthly salary and part-time hourly rate per department. Missing values return `0.0` |
| `DepartmentService` | Loads/saves departments, adds new ones, updates rates |
| `DepartmentManagePanel` | Table of departments and rates, plus Add Department and Update Rates |
| `SalaryInfoPanel` | Read-only rates table with the salary formulas |
| `AboutAuthorPanel` | Table of the team members |
| `UML_ClassDiagram.drawio` / `.png` | Class diagram of the whole system |

**Default departments** (created on first launch if `departments.txt` is missing):

| ID | Department | Monthly salary | Hourly rate |
|:--:|-----------|---------------:|------------:|
| 1 | IT | 50000.00 EGP | 90.00 EGP |
| 2 | Human Resources | 15000.00 EGP | 60.00 EGP |
| 3 | Finance | 20000.00 EGP | 75.00 EGP |
| 4 | Marketing | 18000.00 EGP | 70.00 EGP |
| 5 | Sales | 16000.00 EGP | 65.00 EGP |

- `addDepartment` gives the next free ID, rejects duplicate names (ignoring case), checks the rates, and saves.
- `updateRates` checks the department exists and the rates are not negative, then saves.

**Validator methods I wrote:** `validateDepartment` (not null and registered), `validateDepartmentUnique` (name not empty, no duplicate name or ID), `validateId(int, String fieldName)` (positive ID with a custom error label).

### Nada: login, search, window, theme, startup

| File | What it does |
|------|--------------|
| `Manager` | Holds the fixed login and a logged-in flag (`login`, `logout`, `isLoggedIn`) |
| `LoginPanel` | Login screen with an animated monster (idle, angry, happy) |
| `SearchPanel` | Search by Employee ID or Department |
| `Theme` | Shared colours, fonts, rounded buttons, table style, background image |
| `Refreshable` | Interface with `refresh()`, called every time a panel is shown |
| `MainFrame` | The main window; switches screens with a `CardLayout` |
| `Main` | Starts the app |

**Login**
- Enter in the username field jumps to the password; Enter in the password field logs in.
- Empty input shows a warning. Wrong login shows "Incorrect username or password.", clears the password, and the monster gets angry.
- Correct login makes the monster happy and opens the home screen.

**Search**
- Choose a search type first; the text box and Search button stay disabled until you do.
- By ID: the text must be a number. By department: the match ignores letter case.
- Results use the same columns as View Employees. If nothing matches: "No matching employees found."

**MainFrame**
- `showPanel(name)` sends you back to Login if you are not logged in, so no screen can be opened without logging in.
- `logout()` logs out and returns to Login.

**Main**: ensures the data folder, creates `DepartmentService`, `EmployeeService`, `Manager`, then opens `MainFrame`. Startup errors show in a dialog and the program exits cleanly.

**Validator methods I wrote:** `validateCredentials`, `validateSearchQuery`.
**EmployeeService methods I wrote:** `searchById`, `searchByDepartment`.

---

## How a few features work end to end

**Adding an employee:** form → `AddEmployeePanel.buildEmployeeFromForm()` checks every field → creates a `FullTimeEmployee` or `PartTimeEmployee` (new auto ID) → `EmployeeService.addEmployee()` → `FileHandler.saveEmployees()` → `employees.txt`.

**Changing a department's rates:** Departments screen → `DepartmentService.updateRates()` → saved to `departments.txt` → every employee's salary is calculated from the new rates the next time it is shown.

**Starting the app:** `FileHandler` loads departments (or seeds defaults) → loads employees (matching each to its department by ID) → login screen.

---

## Test checklist

| Area | Test | Expected |
|------|------|----------|
| Login | Empty fields | Warning |
| Login | Wrong password | Error message, password cleared |
| Login | Correct login | Happy monster, home screen opens |
| Login | Logout, then open another screen | Login screen appears |
| Add | Valid full-time / part-time employee | "Employee added successfully!" and it appears in the file |
| Add | Name with numbers or commas | Error dialog |
| Add | Age 20 or less, or letters in age | Error dialog |
| Add | Negative bonus or hours | Error dialog |
| Add | Switch type | Bonus and hours fields swap, rate label changes |
| View | Open the screen | All employees listed with salaries |
| View | Filter by department | Only that department's employees |
| View | Select a row | Fields filled in (bonus or hours, by type) |
| View | Save valid change / invalid name or age | Updated / error dialog |
| View | Save or Delete with nothing selected | Warning message |
| View | Delete and confirm / choose No | Deleted / kept |
| Search | By ID with letters | Invalid input warning |
| Search | ID that does not exist | "No matching employees found." |
| Search | Department in different case (`it`) | IT employees listed |
| Departments | Add "Operations", 22000, 85 | New department with the next ID; shows in Add Employee |
| Departments | Add "it" (duplicate) | Error, nothing added |
| Departments | Negative or non-numeric rate | Error, data unchanged |
| Departments | Update IT's salary, then open View Employees | IT salaries recalculated |
| Files | Delete `departments.txt`, restart | 5 default departments created |
| Files | Duplicate IDs or bad lines in `employees.txt` | Lines skipped, `employees.bak` created |
| Files | Close and reopen the app | All data still there |

---
