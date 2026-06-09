package edu.unisabana.tyvs.domain.model;
public class User{
private final String username;
private final String email;
private final int age;
private final boolean blocked;
public User(String username,String email,int age,boolean blocked){
this.username=username;this.email=email;this.age=age;this.blocked=blocked;}
public String getUsername(){return username;}
public String getEmail(){return email;}
public int getAge(){return age;}
public boolean isBlocked(){return blocked;}
}