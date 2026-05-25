package com.udacity.jdnd.course3.critter.user;


import com.udacity.jdnd.course3.critter.schedule.Schedule;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;

@Entity
public class Employee extends Users {
    @Column
    @ElementCollection(targetClass = EmployeeSkill.class)
    private Set<EmployeeSkill> skills;
    @Column
    @ElementCollection(targetClass = DayOfWeek.class)
    private Set<DayOfWeek> workDay;
    @ManyToMany(mappedBy = "employees")
    private List<Schedule>schedules;

    public Set<EmployeeSkill> getSkills() {
        return skills;
    }

    public void setSkills(Set<EmployeeSkill> skills) {
        this.skills = skills;
    }

    public Set<DayOfWeek> getWorkDay() {
        return workDay;
    }

    public void setWorkDay(Set<DayOfWeek> workDay) {
        this.workDay = workDay;
    }

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<Schedule> schedules) {
        this.schedules = schedules;
    }
}
