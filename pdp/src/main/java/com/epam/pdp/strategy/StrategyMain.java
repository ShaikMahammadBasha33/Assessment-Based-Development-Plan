package com.epam.pdp.strategy;

public class StrategyMain {
    public static void main(String[] args) {

        DiscountService discountService = new DiscountService(new RegularDiscount());
        System.out.println(discountService.calculateFinalPrice(500));

        discountService.setDiscountStrategy(new PremiumDiscount());
        System.out.println(discountService.calculateFinalPrice(500));

        discountService.setDiscountStrategy(new FestiveDiscount());
        System.out.println(discountService.calculateFinalPrice(500));

    }
}
