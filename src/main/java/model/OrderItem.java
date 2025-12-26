package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderItem {

    private int id;
    private int quantity;
    private Order orderId;
    private Dish dishId;
    private double price;

}
