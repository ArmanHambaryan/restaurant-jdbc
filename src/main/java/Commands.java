public interface Commands {

    String EXIT = "0";
    String ADD_DISH = "1";
    String DELETE_DISH = "2";
    String EDIT_DISH = "3";
    String ADD_CUSTOMER = "4";
    String PRINT_CUSTOMERS = "5";
    String EXCUTE_NEW_ORDER = "6";
    String ADD_DISHES_TO_ORDER = "7";
    String PRINT_ALL_ORDERS = "8";
    String PRINT_SHOW_ORDERS_DETAILS = "9";
    String UPDATE_ORDER_STATUS = "10";
    String ORDERS_SUM = "11";
    String PRINT_MENU_BY_CATEGORIES = "12";

    static void printCommands() {
        System.out.println("Please input " + EXIT + " for EXIT ");
        System.out.println("Please input " + ADD_DISH + " for ADD_DISH ");
        System.out.println("Please input " + DELETE_DISH + " for DELETE_DISH ");
        System.out.println("Please input " + EDIT_DISH + " for EDIT_DISH ");
        System.out.println("Please input " + ADD_CUSTOMER + " for ADD_CUSTOMER ");
        System.out.println("Please input " + PRINT_CUSTOMERS + " for PRINT_CUSTOMERS ");
        System.out.println("Please input " + EXCUTE_NEW_ORDER + " for EXCUTE_NEW_ORDER ");
        System.out.println("Please input " + ADD_DISHES_TO_ORDER + " for ADD_DISH ");
        System.out.println("Please input " + PRINT_ALL_ORDERS + " for PRINT_ALL_ORDERS ");
        System.out.println("Please input " + PRINT_SHOW_ORDERS_DETAILS + " for PRINT_SHOW_ORDERS_DETAILS ");
        System.out.println("Please input " + UPDATE_ORDER_STATUS + " for UPDATE_ORDER_STATUS ");
        System.out.println("Please input " + ORDERS_SUM + " for ORDERS_SUM ");
        System.out.println("Please input " + PRINT_MENU_BY_CATEGORIES + " for PRINT_MENU_BY_CATEGORIES ");


    }

}
