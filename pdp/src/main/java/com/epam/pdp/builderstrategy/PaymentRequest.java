package com.epam.pdp.builderstrategy;

public class PaymentRequest {
    private final double amount;
    private String currency;
    private String description;

   private PaymentRequest(Builder builder)
   {
       this.amount=builder.amount;
       this.currency= builder.currency;
       this.description= builder.description;

   }

   public double getAmount()
   {
       return amount;
   }

   public String getCurrency(){
       return currency;
   }

   public String getDescription()
   {
       return description;
   }

   public static Builder builder(double amount)
   {
       return new Builder(amount);
   }

   static final class Builder{
       private final double amount;
       private String currency;
       private String description;

       private Builder(double amount)
       {
           this.amount = amount;
       }
       public Builder currency(String currency)
       {
           this.currency=currency;
           return this;
       }

       public Builder description(String description)
       {
           this.description=description;
           return this;
       }

       public PaymentRequest build()
       {
           return new PaymentRequest(this);
       }
   }
}
