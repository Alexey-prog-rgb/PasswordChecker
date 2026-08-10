package org.example;

public class PasswordChecker {
    private int minLength;
    private int maxLength;

    public PasswordChecker(){
        minLength = 0;
        maxLength = 0;
    }

    public void setMinLength(int minLength) throws IllegalArgumentException{
        if(minLength <= 0) throw new IllegalArgumentException("Минимальная длина пароля должна быть больше 0!");

        this.minLength = minLength;
    }

    public void setMaxLength(int maxLength) throws IllegalArgumentException{
        if(maxLength <= 0) throw new IllegalArgumentException("Максимальная длина пароля должна быть больше 0!");

        this.maxLength = maxLength;
    }

    public boolean verify(String password) throws IllegalStateException{
        if(minLength == 0 || maxLength == 0) throw new IllegalStateException("Минимальная и максимальная длина пароля не заданы!");

        if(password.length() >= minLength && password.length() <= maxLength){
            return true;
        }else{
            return false;
        }
    }

}
