package com.crio.qcontest.repositories;

import java.util.List;
import java.util.Optional;

import com.crio.qcontest.entities.Contestant;
import com.crio.qcontest.entities.User;

public interface IContestantRepository {
    Contestant save(Contestant contestant);
    Optional<Contestant> findById(Long contestId, Long userId);
    List<Contestant> findByContestId(Long contestId);
    void deleteById(Long contestId, Long userId);
    Boolean exists(Long contestId, Long userId);
    Optional<User> findByContestIdAndUserId(Long contestId, Long userId);
    void delete(Long id);
}