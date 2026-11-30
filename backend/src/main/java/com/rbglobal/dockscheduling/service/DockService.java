package com.rbglobal.dockscheduling.service;

import com.rbglobal.dockscheduling.domain.Dock;
import com.rbglobal.dockscheduling.repository.DockRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DockService {

    private final DockRepository dockRepository;

    public List<Dock> getAllDocks() {
        return dockRepository.findAll();
    }
}
