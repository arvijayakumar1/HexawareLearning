package com.rec.vk;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Transaction {
    private String customerId;
    private double amount;
    private String name;

    @Override
    public String toString() {
        return "Transaction{" +
                "customerId='" + customerId + '\'' +
                ", amount=" + amount +
                ", name='" + name + '\'' +
                '}';
    }

    public Transaction(String customerId, double amount, String name) {
        this.customerId = customerId;
        this.amount = amount;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }
}

//public class StreamTransaction{
//    public static void main(String[] args) {
//        List<Transaction> transactions=new ArrayList();
//         transactions.add(new Transaction("C1",50000,"Raj"));
//        transactions.add(new Transaction("C2",20000,"Ram"));
//        transactions.add(new Transaction("C3",30000,"Ravi"));
//        transactions.add(new Transaction("C1",15000,"Raj"));
//        transactions.add(new Transaction("C4",40000,"Rani"));
//        transactions.add(new Transaction("C3",10000,"Ravi"));
//
//      List<Transaction> transacgreaterthan30k=  
//              transactions.stream().filter(transaction->transaction.getAmount()>30000)
//                      .toList();
//        System.out.println(transacgreaterthan30k);
//    }
//}

public class StreamTransaction{
    public static void main(String[] args) {
        List<Transaction> transactions=new ArrayList();
         transactions.add(new Transaction("C1",50000,"Raj"));
        transactions.add(new Transaction("C2",20000,"Ram"));
        transactions.add(new Transaction("C3",30000,"Ravi"));
        transactions.add(new Transaction("C1",15000,"Raj"));
        transactions.add(new Transaction("C4",40000,"Rani"));
        transactions.add(new Transaction("C3",10000,"Ravi"));
      List<Transaction> transacgreaterthan30k=
              transactions.stream().filter(transaction->transaction.getAmount()>30000)
                      .toList();
        System.out.println(transacgreaterthan30k);
        List<Double> amountPerTransaction=transactions.stream().
                map(transaction->transaction.getAmount()).toList();
        System.out.println(amountPerTransaction);
        List<Double> amountPerTransactionGT30k=transactions.stream().
                filter(transaction -> transaction.getAmount()>30000).
                map(Transaction::getAmount)
                .toList();
        System.out.println(amountPerTransactionGT30k);
        double totalTransactAmount=transactions.stream().mapToDouble(Transaction::getAmount).sum();
        System.out.println(totalTransactAmount);
        Map<String,Double> customerTotalSpent=transactions.stream().
                collect(Collectors.groupingBy(Transaction::getCustomerId,
                Collectors.summingDouble(Transaction::getAmount)));
        System.out.println(customerTotalSpent);
        customerTotalSpent.forEach((k,v)-> System.out.print(k+":"+v+" "));
       Optional<Transaction> tx= transactions.stream().filter(transaction -> transaction.getAmount()>20000).findFirst();
       tx.ifPresent(System.out::println);
    }
}