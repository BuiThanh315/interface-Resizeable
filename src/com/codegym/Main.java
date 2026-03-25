package com.codegym;

public class Main {
    public static void main(String[] args){
        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle();
        shapes[1] = new Rectangle();

        for (int i = 0; i < 2; i++){
            int randomPercent = (int) (Math.random() * 100) + 1;
            shapes[i].resize(randomPercent);
            System.out.println(shapes[i].toString());
        }
    }
}
