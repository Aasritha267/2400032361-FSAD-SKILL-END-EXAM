package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner 
{

 @Autowired
 InventoryRepository repo;

 public static void main(String[] args) 
 {
  SpringApplication.run(ClientDemo.class, args);
 }

 @Override
 public void run(String... args) 
 {
  Scanner sc = new Scanner(System.in);

  System.out.println("1.Insert  2.Delete");
  int ch = sc.nextInt();

  if(ch==1)
  {
   Inventory i = new Inventory();
   i.setName("Item1");
   i.setDescription("Test");
   i.setDate(new Date());
   i.setStatus("Available");

   repo.save(i);
   System.out.println("Inserted!");
  }
  else if(ch==2)
  {
   int id = sc.nextInt();
   Optional<Inventory> obj = repo.findById(id);

   if(obj.isPresent())
   {
    repo.delete(obj.get());
    System.out.println("Deleted!");
   }
   else
    System.out.println("Not Found!");
  }
 }
}