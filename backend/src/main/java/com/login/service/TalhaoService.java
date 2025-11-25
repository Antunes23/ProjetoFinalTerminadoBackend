package com.login.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.login.entities.talhao;
import com.login.repository.TalhaoRepository;

@Service
public class TalhaoService {
	@Autowired
	private final TalhaoRepository talhoesRepository;
	
	public TalhaoService(TalhaoRepository talhoesRepository) {
		this.talhoesRepository = talhoesRepository;
	}
	
	public List<talhao> buscarTodosTalhoes() {
		return talhoesRepository.findAll();
	}
	
	public talhao buscarTalhoesPorId(Long idTalhoes) {
		Optional<talhao> talhoes = talhoesRepository.findById(idTalhoes);
		return talhoes.orElse(null);
	}
	
	public talhao salvarTalhoes(talhao Talhoes) {
		return talhoesRepository.save(Talhoes);
	}
	
	public talhao atualizarTalhoes(Long idTalhoes, talhao atTalhoes) {
		Optional<talhao> exeTalhoes = talhoesRepository.findById(idTalhoes);
		if (exeTalhoes.isPresent()) {
			atTalhoes.setIdTalhao(idTalhoes);
			return talhoesRepository.save(atTalhoes);
		} else {
			return null;
		}
	}
	
	public Boolean apagarTalhoes(Long idTalhoes) {
		Optional<talhao> exeTalhoes = talhoesRepository.findById(idTalhoes);
		if (exeTalhoes.isPresent()) {
			talhoesRepository.deleteById(idTalhoes);
			return true;
		} else {
			return false;
		}
	}

}
