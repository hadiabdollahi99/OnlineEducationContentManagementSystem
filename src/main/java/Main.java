import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.Category;
import model.ContentStatus;
import model.Course;
import model.Tutorial;
import repository.ContentRepository;
import repository.CourseRepository;
import repository.TutorialRepository;
import repository.impl.ContentRepositoryImpl;
import repository.impl.CourseRepositoryImpl;
import repository.impl.TutorialRepositoryImpl;
import service.ContentService;
import service.CourseService;
import service.TutorialService;
import service.impl.ContentServiceImpl;
import service.impl.CourseServiceImpl;
import service.impl.TutorialServiceImpl;
import util.EntityManagerProvider;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContentRepository contentRepository = new ContentRepositoryImpl();
        CourseRepository courseRepository = new CourseRepositoryImpl();
        TutorialRepository tutorialRepository = new TutorialRepositoryImpl();
        ContentService contentService = new ContentServiceImpl(contentRepository);
        CourseService courseService = new CourseServiceImpl(courseRepository);
        TutorialService tutorialService = new TutorialServiceImpl(tutorialRepository);

        while (true) {
            System.out.println("--------------------------------------");
            System.out.println("Online Education Management System:");
            System.out.println("1. Add new Course");
            System.out.println("2. Add new Tutorial");
            System.out.println("3. Display all Content");
            System.out.println("4. Display all Course");
            System.out.println("5. Display all Tutorial");
            System.out.println("6. Find an content by id");
            System.out.println("7. Find an course by id");
            System.out.println("8. Find an tutorial by id");
            System.out.println("9. Find content by title");
            System.out.println("10. Find course by title");
            System.out.println("11. Find tutorial by title");
            System.out.println("12. Change duration or author of content by Id");
            System.out.println("13. Change duration or author of course by Id");
            System.out.println("14. Change duration or author of tutorial by Id");
            System.out.println("15. Remove a content by Id");
            System.out.println("16. Remove a course by Id");
            System.out.println("17. Remove a tutorial by Id");
            System.out.println("18. Find all free tutorials and print their titles.");
            System.out.println("19. List all paid courses with price greater than 100 USD.");
            System.out.println("20. Calculate the total duration of all content.");
            System.out.println("21. Group content by author and count how many items each has created.");
            System.out.println("22. Exit");
            System.out.println("-------------------------------------------");
            System.out.print("Please Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Enter Title:");
                    String title = scanner.nextLine();
                    System.out.println("Enter author:");
                    String author = scanner.nextLine();
                    System.out.println("Enter duration:");
                    Integer duration = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter description:");
                    String description = scanner.nextLine();
                    System.out.println("Enter course Status:");
                    String courseStatus = scanner.nextLine().toUpperCase();
                    System.out.println("Enter level:");
                    String level = scanner.nextLine();
                    System.out.println("Enter price:");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    Category category = new Category(name, description);
                    try {
                        courseService.saveOrUpdate(new Course(title,author,duration,category, ContentStatus.valueOf(courseStatus),level,price));
                        System.out.println("Course added successfully");
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "2":
                    System.out.println("Enter Title:");
                    String titleTutorial = scanner.nextLine();
                    System.out.println("Enter author:");
                    String authorTutorial = scanner.nextLine();
                    System.out.println("Enter duration:");
                    Integer durationTutorial = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter name:");
                    String nameTutorial = scanner.nextLine();
                    System.out.println("Enter description:");
                    String descriptionTutorial = scanner.nextLine();
                    System.out.println("Enter tutorial Status:");
                    String courseStatusTutorial = scanner.nextLine().toUpperCase();
                    System.out.println("Enter topic:");
                    String topic = scanner.nextLine();
                    System.out.println("Enter is Free:");
                    boolean isFree = scanner.nextBoolean();
                    scanner.nextLine();
                    Category categoryTutorial = new Category(nameTutorial, descriptionTutorial);
                    try {
                        tutorialService.saveOrUpdate(new Tutorial(titleTutorial,authorTutorial,durationTutorial,categoryTutorial, ContentStatus.valueOf(courseStatusTutorial),topic,isFree));
                        System.out.println("tutorial added successfully");
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "3":
                    try {
                        contentService.findAll().forEach(System.out::println);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "4":
                    try {
                        courseService.findAll().forEach(System.out::println);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "5":
                    try {
                        tutorialService.findAll().forEach(System.out::println);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "6":
                    System.out.println("Enter id:");
                    Long findById = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        System.out.println(contentService.findById(findById));
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "7":
                    System.out.println("Enter id:");
                    Long findByIdCar = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        System.out.println(courseService.findById(findByIdCar));
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "8":
                    System.out.println("Enter id:");
                    Long findByIdTruck = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        System.out.println(tutorialService.findById(findByIdTruck));
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "9":
                    System.out.println("Enter title:");
                    String brandVehicle = scanner.nextLine();
                    try {
                        contentService.findByTitle(brandVehicle).forEach(System.out::println);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "10":
                    System.out.println("Enter title:");
                    String brandCar1 = scanner.nextLine();
                    try {
                        courseService.findByTitle(brandCar1).forEach(System.out::println);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "11":
                    System.out.println("Enter title:");
                    String brandTruck1 = scanner.nextLine();
                    try {
                        tutorialService.findByTitle(brandTruck1).forEach(System.out::println);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "12":
                    System.out.println("Enter id:");
                    Long idToModify = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter author:");
                    String modelVehicle = scanner.nextLine();
                    System.out.println("Enter duration:");
                    Integer yearVehicle = scanner.nextInt();
                    scanner.nextLine();
                    try {
                        contentService.updateDurationAndAuthor(idToModify,yearVehicle,modelVehicle);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "13":
                    System.out.println("Enter id:");
                    Long idToModifyCar = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter author:");
                    String modelCar1 = scanner.nextLine();
                    System.out.println("Enter duration:");
                    Integer yearCar1 = scanner.nextInt();
                    scanner.nextLine();
                    try {
                        courseService.updateDurationAndAuthor(idToModifyCar,yearCar1,modelCar1);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "14":
                    System.out.println("Enter id:");
                    Long idToModifyTruck = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Enter author:");
                    String modelTruck1 = scanner.nextLine();
                    System.out.println("Enter duration:");
                    Integer yearTruck1 = scanner.nextInt();
                    scanner.nextLine();
                    try {
                        tutorialService.updateDurationAndAuthor(idToModifyTruck,yearTruck1,modelTruck1);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "15":
                    System.out.println("Enter id:");
                    Long idToRemove = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        contentService.deleteById(idToRemove);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "16":
                    System.out.println("Enter id:");
                    Long idToRemoveCar = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        courseService.deleteById(idToRemoveCar);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "17":
                    System.out.println("Enter id:");
                    Long idToRemoveTruck = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        tutorialService.deleteById(idToRemoveTruck);
                    } catch (RuntimeException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case "18":
                    contentService.printFreeTutorials();
                    break;
                case "19":
                    contentService.getExpensiveCourses()
                            .forEach(System.out::println);
                    break;
                case "20":
                    System.out.println("Total Duration: " + contentService.calculateTotalDuration());
                    break;
                case "21":
                    contentService.countContentByAuthor()
                            .entrySet()
                            .forEach(entry ->
                                    System.out.println(entry.getKey() + " ->" + entry.getValue()));
                    break;
                case "22":
                    System.out.println("Exit the Vehicle Management System!");
                    return;
                default:
                    System.out.println("Please enter choice between 1 to 22!");
            }

        }
    }
}
