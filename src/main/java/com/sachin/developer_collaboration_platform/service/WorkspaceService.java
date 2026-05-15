package com.sachin.developer_collaboration_platform.service;

import com.sachin.developer_collaboration_platform.dto.workspace.WorkspaceRequest;
import com.sachin.developer_collaboration_platform.dto.workspace.WorkspaceResponse;

public interface WorkspaceService {
    WorkspaceResponse createWorkspace(WorkspaceRequest request);
}
