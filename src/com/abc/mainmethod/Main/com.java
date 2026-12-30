package com.abc.mainmethod.Main;

import com.abc.heros.IreonMan;
import com.abc.heros.SpiderMan;

public class com {
    public static void main(String[] args) {
        IreonMan im = new IreonMan();


        im.walk();
        im.eat("pasta");
        im.sleep();
        im.usePower();


        System.out.println("Here is spider man details: ");
        SpiderMan sp = new SpiderMan();
        sp.usePower();
        sp.eat("momo");
    }
}
