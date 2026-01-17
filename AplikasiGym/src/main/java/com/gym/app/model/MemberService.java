package com.gym.app.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MemberService {
    private List<Member> members;

    public MemberService() {
        this.members = new ArrayList<>();
        // Add sample data
        addSampleData();
    }

    private void addSampleData() {
        members.add(new Member("John Doe", "john@email.com", "081234567890", "Premium"));
        members.add(new Member("Jane Smith", "jane@email.com", "081234567891", "Basic"));
        members.add(new Member("Bob Johnson", "bob@email.com", "081234567892", "VIP"));
        members.add(new Member("Alice Williams", "alice@email.com", "081234567893", "Premium"));
        members.add(new Member("Charlie Brown", "charlie@email.com", "081234567894", "Basic"));
    }

    // Add member
    public void addMember(Member member) {
        members.add(member);
    }

    // Get all members
    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }

    // Get member by ID
    public Member getMemberById(int id) {
        return members.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Get members by membership type
    public List<Member> getMembersByType(String type) {
        return members.stream()
                .filter(m -> m.getMembershipType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    // Get active members
    public List<Member> getActiveMembers() {
        return members.stream()
                .filter(Member::isActive)
                .collect(Collectors.toList());
    }

    // Update member
    public boolean updateMember(int id, Member updatedMember) {
        Member member = getMemberById(id);
        if (member != null) {
            member.setName(updatedMember.getName());
            member.setEmail(updatedMember.getEmail());
            member.setPhone(updatedMember.getPhone());
            member.setMembershipType(updatedMember.getMembershipType());
            return true;
        }
        return false;
    }

    // Delete member
    public boolean deleteMember(int id) {
        return members.removeIf(m -> m.getId() == id);
    }

    // Deactivate member
    public boolean deactivateMember(int id) {
        Member member = getMemberById(id);
        if (member != null) {
            member.setActive(false);
            return true;
        }
        return false;
    }

    // Get member count
    public int getMemberCount() {
        return members.size();
    }

    // Get member count by type
    public int getMemberCountByType(String type) {
        return (int) members.stream()
                .filter(m -> m.getMembershipType().equalsIgnoreCase(type))
                .count();
    }

    // Search members by name
    public List<Member> searchMembersByName(String name) {
        return members.stream()
                .filter(m -> m.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}