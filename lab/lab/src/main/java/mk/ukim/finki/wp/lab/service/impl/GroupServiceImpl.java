package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Group;
import mk.ukim.finki.wp.lab.repository.GroupRepository;
import mk.ukim.finki.wp.lab.service.GroupService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public List<Group> findAll() {
        return groupRepository.findAll(Sort.by("id"));
    }
}
