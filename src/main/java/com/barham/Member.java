package com.barham;

public class Member {

    private static int nextId = 0;
    private int id;
    private String name;
    private String phone;
    private String email;

    public Member(int nextId, String name, String phone, String email) {
        this.id = nextId++;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}