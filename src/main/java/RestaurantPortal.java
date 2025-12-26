import model.Customer;
import model.Dish;
import model.Order;
import service.CustomerService;
import service.DishService;
import service.OrderItemService;
import service.OrderService;

import java.util.Scanner;

public class RestaurantPortal implements Commands {

    private static Scanner scanner = new Scanner(System.in);
    private static CustomerService customerService = new CustomerService();
    private static DishService dishService = new DishService();
    private static OrderItemService orderItemService = new OrderItemService();
    private static OrderService orderService = new OrderService();

    public static void main(String[] args) {
        boolean isRun = true;
        while (isRun) {
            Commands.printCommands();
            String command = scanner.nextLine();
            switch (command) {
                case "0":
                    isRun = false;
                    break;
                case "1":
                    addDish();
                    break;
                case "2":
                    System.out.println("Please enter the id of the dish you want to delete");
                    int id = Integer.parseInt(scanner.nextLine());
                    dishService.deleteDish(id);
                    System.out.println("Dish has been deleted");
                    break;
                case "3":
                    updateDish();
                    break;
                case "4":
                    addCustomer();
                    break;
                case "5":
                    customerService.allCustomers();
                    break;
                case "6":
                    updateOrder();
                    break;
                case "7":
                    break;
                case "8":
                    orderService.allOrders();
                    break;
                case "9":
                    orderItemService.printAllDishes();
                    break;
                case "10":
                    updateOrderStatus();
                    break;
                case "11":
                    sumOrderAuto();
                    break;
                case "12":
                    dishService.printMenuOrderInCategory();
            }
        }


    }

    private static void sumOrderAuto() {
        System.out.println("Please input Order ID");
        int orderId = Integer.parseInt(scanner.nextLine());
        Order order = orderService.getOrderById(orderId);
        orderService.autoSumOrders(order);
    }

    private static void updateOrderStatus() {
        System.out.println("Please input Order id");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("please input Order new status ( PENDING, PREPARING, READY, DELIVERED )");
        String status = scanner.nextLine();
        System.out.println("OKKK");
    }

    private static void updateOrder() {
        customerService.allCustomers();
        System.out.println("Please input Customer id");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("Please enter Order totalPrice,status( PENDING, PREPARING, READY, DELIVERED ) ");
        String Str = scanner.nextLine();
        String[] Arr = Str.split(",");
        Order order = new Order();
        order.setId(id);
        order.setTotalPrice(Double.parseDouble(Arr[0]));
        order.setStatus(Arr[1]);
    }

    private static void addCustomer() {
        System.out.println("Please enter name,phone_number,email");
        String customerStr = scanner.nextLine();
        String[] customerArr = customerStr.split(",");
        Customer customer = new Customer();
        customer.setCustomer_name(customerArr[0]);
        customer.setCustomer_phone(customerArr[1]);
        customer.setEmail(customerArr[2]);
        customerService.addCustomer(customer);
        System.out.println("Customer has been added");


    }

    private static void updateDish() {
        System.out.println("Please enter the id of the dish you want to update");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("Please input new name dish");
        String name = scanner.nextLine();
        System.out.println("Please input new price dish");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.println("Please input new category dish ( APPETIZER, MAIN, DESSERT, DRINK )");
        String category = scanner.nextLine();
        Dish dish = new Dish();
        dish.setId(id);
        dish.setName(name);
        dish.setPrice(price);
        dish.setCategory(category);

    }

    private static void addDish() {
        System.out.println("Please enter name,category(APPETIZER, MAIN, DESSERT, DRINK ),price");
        String dishDataStr = scanner.nextLine();
        String[] dishDataArr = dishDataStr.split(",");
        Dish dish = new Dish();
        dish.setName(dishDataArr[0]);
        dish.setCategory(dishDataArr[1]);
        dish.setPrice(Double.parseDouble(dishDataArr[2]));
        dishService.addDish(dish);
        System.out.println("dish has been added");


    }
}
