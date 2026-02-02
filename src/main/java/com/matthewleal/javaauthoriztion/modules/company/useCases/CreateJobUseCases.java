package com.matthewleal.javaauthoriztion.modules.company.useCases;

import com.matthewleal.javaauthoriztion.modules.company.entities.JobEntity;
import com.matthewleal.javaauthoriztion.modules.company.repositories.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateJobUseCases {
    @Autowired
    private JobRepository jobRepository;

    public JobEntity execute(JobEntity jobEntity) {
        return this.jobRepository.save(jobEntity);
    }
}
