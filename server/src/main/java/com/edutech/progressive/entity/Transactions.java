package com.edutech.progressive.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
@Entity 
public class Transactions{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int transactionId;
    int accountId;
    double amount;
    String transactionType;
    Date transactionDate;
    @ManyToOne
    @JoinColumn(name = "accountId", insertable = false, updatable = false)
    @NotFound(action = NotFoundAction.IGNORE)
    private Accounts account;
    public Transactions(){}
    public Transactions(int transactionId,int accountId,double amount,Date transactionDate,String transactionType){
        this.transactionId=transactionId;
        this.accountId=accountId;
        this.amount=amount;
        this.transactionDate=transactionDate;
        this.transactionType=transactionType;
    }
    public int getTransactionId(){
        return transactionId;
    }
    public void setTransactionId(int transactionId){
        this.transactionId=transactionId;
    }
        public int getAccountId(){
        return accountId;
    }
    public void setAccountId(int accountId){
        this.accountId=accountId;
    }    
    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }
    public String getTransactionType(){
        return transactionType;
    }
    public void setTransactionType(String transactionType){
        this.transactionType=transactionType;
    }
    public Date getTransactionDate(){
        return transactionDate;
    }
    public void setTransactionDate(Date transactionDate){
        this.transactionDate=transactionDate;
    }
    public Accounts getAccounts() {
    return account;
}

public void setAccounts(Accounts accounts) {
    this.account = accounts;
}

}