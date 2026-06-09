package edu.unisabana.tyvs.domain.service;
import java.util.HashSet;
import java.util.Set;
import edu.unisabana.tyvs.domain.model.*;
public class AnimeFlixRegistry{
private static final int MIN_AGE=13;
private static final int MAX_AGE=120;
private final Set<String> emails=new HashSet<>();
public RegistrationResult registerUser(User user){
if(user==null)return RegistrationResult.INVALID;
if(user.isBlocked())return RegistrationResult.BLOCKED;
if(user.getAge()<0||user.getAge()>MAX_AGE)return RegistrationResult.INVALID_AGE;
if(user.getAge()<MIN_AGE)return RegistrationResult.UNDERAGE;
if(user.getEmail()==null||!user.getEmail().contains("@"))return RegistrationResult.INVALID_EMAIL;
if(emails.contains(user.getEmail()))return RegistrationResult.DUPLICATED;
emails.add(user.getEmail());
return RegistrationResult.VALID;
}}