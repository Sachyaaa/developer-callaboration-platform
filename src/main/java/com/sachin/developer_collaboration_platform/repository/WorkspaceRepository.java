package com.sachin.developer_collaboration_platform.repository;

import com.sachin.developer_collaboration_platform.model.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    boolean existsByName(String name);
}
