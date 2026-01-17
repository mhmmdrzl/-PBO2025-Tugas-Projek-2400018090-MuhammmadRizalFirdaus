package com.gym.app.model;

import java.util.Date;

public class Member {
    private static int idCounter = 1;

    private int id;
    private String name;
    private String email;
    private String phone;
    private String membershipType; // Basic, Premium, VIP
    private Date joinDate;
    private boolean isActive;

    public Member(String name, String email, String phone, String membershipType) {
        this.id = idCounter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipType = membershipType;
        this.joinDate = new Date();
        this.isActive = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", membershipType='" + membershipType + '\'' +
                ", joinDate=" + joinDate +
                ", isActive=" + isActive +
                '}';
    }
}