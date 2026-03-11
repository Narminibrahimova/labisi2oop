package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Customer c=new Customer();
        c.points=sc.nextDouble();

        c.addPoints(166.5);
        System.out.println("addPoints= "+c.points);
        c.upgradePoints(166.5);
        System.out.println("upgradePoints=  "+c.points);
        c.removePoints(166.5);
        System.out.println("removePoints= "+c.points);
        c.computeGroup();
    }

}