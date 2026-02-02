package com.matthewleal.javaauthoriztion.modules.candidate.useCases;

import com.matthewleal.javaauthoriztion.exceptions.UserFoundException;
import com.matthewleal.javaauthoriztion.modules.candidate.CandidateEntity;
import com.matthewleal.javaauthoriztion.modules.candidate.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCandidateUseCase {
    @Autowired
    private CandidateRepository candidateRepository;

    public CandidateEntity execute(CandidateEntity candidateEntity) {
        this.candidateRepository
                .findByUsernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail())
                .ifPresent((user) -> {
                    throw new UserFoundException();
                });

        return this.candidateRepository.save(candidateEntity);
    }
}
