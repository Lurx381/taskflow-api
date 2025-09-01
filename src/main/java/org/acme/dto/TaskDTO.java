package org.acme.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import org.acme.entity.Project;

import java.util.Date;

public class TaskDTO {

    public String name;
    public String description;
    public String status;
    public Date deadline;
    public Long projectId;
}
