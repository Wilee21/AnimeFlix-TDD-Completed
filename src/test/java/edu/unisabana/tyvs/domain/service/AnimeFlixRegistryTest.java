package edu.unisabana.tyvs.domain.service;
import org.junit.*;
import edu.unisabana.tyvs.domain.model.*;
public class AnimeFlixRegistryTest {
@Test
public void shouldRegisterValidUser(){
AnimeFlixRegistry r=new AnimeFlixRegistry();
User u=new User("Naruto","naruto@animeflix.com",20,false);
Assert.assertEquals(RegistrationResult.VALID,r.registerUser(u));
}
@Test
public void shouldRejectNullUser(){
AnimeFlixRegistry r=new AnimeFlixRegistry();
Assert.assertEquals(RegistrationResult.INVALID,r.registerUser(null));
}
@Test
public void shouldRejectUnderageUser(){
AnimeFlixRegistry r=new AnimeFlixRegistry();
User u=new User("Luffy","luffy@animeflix.com",12,false);
Assert.assertEquals(RegistrationResult.UNDERAGE,r.registerUser(u));
}
@Test
public void shouldRejectAgeOver120(){
AnimeFlixRegistry r=new AnimeFlixRegistry();
User u=new User("Goku","goku@animeflix.com",121,false);
Assert.assertEquals(RegistrationResult.INVALID_AGE,r.registerUser(u));
}
@Test
public void shouldRejectBlockedUser(){
AnimeFlixRegistry r=new AnimeFlixRegistry();
User u=new User("Aizen","aizen@animeflix.com",25,true);
Assert.assertEquals(RegistrationResult.BLOCKED,r.registerUser(u));
}
@Test
public void shouldRejectDuplicatedEmail(){
AnimeFlixRegistry r=new AnimeFlixRegistry();
User a=new User("A","a@animeflix.com",20,false);
User b=new User("B","a@animeflix.com",22,false);
r.registerUser(a);
Assert.assertEquals(RegistrationResult.DUPLICATED,r.registerUser(b));
}
}