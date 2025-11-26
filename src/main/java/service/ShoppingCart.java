package service;

import model.Food;

public class ShoppingCart {
    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    //Метод считает общую сумму товаров без скидки
    public double sumWithoutDiscount(Food[] foods) {
        double sum = 0;
        for (int i = 0; i < foods.length; i++) {
            sum += foods[i].getAmount() * foods[i].getPrice();
        }
        return sum;
    }

    //Метод считает общую сумму товаров со скидкой
    public double sumWithDiscount(Food[] foods) {
        double sum = 0;
        for (int i = 0; i < foods.length; i++) {
            sum += foods[i].getAmount() * foods[i].getPrice() * (1 - foods[i].getDiscount() / 100);
        }
        return sum;
    }

    //Метод считает общую сумму всех вегетарианских продуктов в корзине без скидки
    public double sumVegetarian(Food[] foods) {
        double sum = 0;
        for (int i = 0; i < foods.length; i++) {
            if(foods[i].isVegetarian()) {
                sum += foods[i].getAmount() * foods[i].getPrice();
            }
        }
        return sum;
    }


}
