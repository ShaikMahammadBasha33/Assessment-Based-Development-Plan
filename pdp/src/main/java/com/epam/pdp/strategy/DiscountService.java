package com.epam.pdp.strategy;

public class DiscountService {

  private DiscountStrategy discountStrategy;

  public DiscountService(DiscountStrategy discountStrategy)
  {
      this.discountStrategy = discountStrategy;
  }

  public void setDiscountStrategy(DiscountStrategy discountStrategy)
  {
      this.discountStrategy = discountStrategy;
  }

  public double calculateFinalPrice(double amount)
  {
      if(amount<0)
      {
          throw new IllegalArgumentException("Amount can not be negative");
      }

      double discount = discountStrategy.calculateDiscount(amount);

      return amount-discount;
  }
}
