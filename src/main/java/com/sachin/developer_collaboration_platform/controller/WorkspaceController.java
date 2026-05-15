package com.sachin.developer_collaboration_platform.controller;

import com.sachin.developer_collaboration_platform.dto.workspace.WorkspaceRequest;
import com.sachin.developer_collaboration_platform.dto.workspace.WorkspaceResponse;
import com.sachin.developer_collaboration_platform.service.WorkspaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/workspace")
@RequiredArgsConstructor
public class WorkspaceController {

    private final WorkspaceService service;

    @PostMapping
    public ResponseEntity<WorkspaceResponse> createWorkspace(@Valid @RequestBody WorkspaceRequest request){
        WorkspaceResponse response = service.createWorkspace(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
}
