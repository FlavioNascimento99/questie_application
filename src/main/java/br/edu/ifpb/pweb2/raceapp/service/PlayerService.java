package br.edu.ifpb.pweb2.raceapp.service;

import br.edu.ifpb.pweb2.raceapp.dto.PlayerDto;
import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final ModelMapper modelMapper;

    public Player loginOrRegisterPlayer(PlayerDto playerDto) {
        return playerRepository.findByName(playerDto.getName())
                .orElseGet(() -> {
                    Player player = modelMapper.map(playerDto, Player.class);
                    return playerRepository.save(player);
                });
    }

}
