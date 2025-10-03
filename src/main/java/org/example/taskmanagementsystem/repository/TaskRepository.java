package org.example.taskmanagementsystem.repository;

import org.example.taskmanagementsystem.TaskStatus;
import org.example.taskmanagementsystem.repository.Entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity,Long> {


    @Query("""
        select t.assignedUserId from TaskEntity t 
        where t.status = :status
        and t.assignedUserId = :assignedUserId
""")
    List<Long> findCountAssignedTasksByUserId(
            @Param("assignedUserId") Long assignedUserId,
            @Param("status") TaskStatus status);

}
