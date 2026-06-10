package dev.handziur.app;

import dev.handziur.processor.annotations.HandziurDto;
import dev.handziur.processor.annotations.HandziurLength;
import dev.handziur.processor.annotations.HandziurNotNull;

@HandziurDto("HandziurCodegenObject")
public class HandziurUserEntity {

    @HandziurNotNull(message = "Username is mandatory")
    @HandziurLength(min = 8, max = 32, message = "Username length must be between 8 and 32")
    private String username;

    @HandziurNotNull(message = "Email is mandatory")
    private String email;

    private int age;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}