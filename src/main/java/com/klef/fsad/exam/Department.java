package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "department")
public class Department 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;

    @Temporal(TemporalType.DATE)
    private Date createdDate;

    private String status;

    public Department() {}

    public Department(String name, String description, Date createdDate, String status) {
        this.name = name;
        this.description = description;
        this.createdDate = createdDate;
        this.status = status;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Date getCreatedDate() { return createdDate; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    public void setStatus(String status) { this.status = status; }
}