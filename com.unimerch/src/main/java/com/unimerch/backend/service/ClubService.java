package com.unimerch.backend.service;

import com.unimerch.backend.model.Club;
import com.unimerch.backend.repository.ClubRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;

    public List<Club> getAllClubs() {
        return clubRepository.findAll();
    }

    public Club getClubById(Long id) {
        return clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club not found"));
    }

    public Club createClub(Club club) {
        return clubRepository.save(club);
    }

    public Club updateClub(Long id, Club updated) {
        Club club = getClubById(id);
        club.setName(updated.getName());
        club.setDescription(updated.getDescription());
        club.setEmoji(updated.getEmoji());
        club.setBannerUrl(updated.getBannerUrl());
        club.setPickupLocation(updated.getPickupLocation());
        club.setPickupDay(updated.getPickupDay());
        return clubRepository.save(club);
    }

    public void deleteClub(Long id) {
        clubRepository.deleteById(id);
    }
}