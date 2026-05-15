package com.sachin.developer_collaboration_platform.service.serviceImpl;

import com.sachin.developer_collaboration_platform.dto.workspace.WorkspaceRequest;
import com.sachin.developer_collaboration_platform.dto.workspace.WorkspaceResponse;
import com.sachin.developer_collaboration_platform.exception.DuplicateResourceException;
import com.sachin.developer_collaboration_platform.repository.WorkspaceRepository;
import lombok.RequiredArgsConstructor;
import com.sachin.developer_collaboration_platform.model.Workspace;
import org.springframework.stereotype.Service;
import com.sachin.developer_collaboration_platform.service.WorkspaceService;

@Service
@RequiredArgsConstructor
public class WorkspaceServiceImpl implements WorkspaceService {

    private final WorkspaceRepository workspaceRepository;

    @Override
    public WorkspaceResponse createWorkspace(WorkspaceRequest request) {
        if(workspaceRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Workspace already exist with name: "+ request.getName());
        }

        Workspace workspace = new Workspace();
        workspace.setName(request.getName());
        workspace.setDescription(request.getDescription());

        workspaceRepository.save(workspace);

        return mapToResponse(workspace);
    }

    private WorkspaceResponse mapToResponse(Workspace workspace){
        WorkspaceResponse response = new WorkspaceResponse();

        response.setId(workspace.getId());
        response.setName(workspace.getName());
        response.setDescription(workspace.getDescription());

        return response;
    }
}
