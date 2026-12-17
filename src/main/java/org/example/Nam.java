package org.example;

public class Nam {
    public boolean Year(int x){
        if(x < 1 || x > 9999){
            throw new IllegalArgumentException("nam ko hop le");
        }
        return (x % 400 == 0 || (x % 4 == 0 && x % 100 != 0));
    }
}
