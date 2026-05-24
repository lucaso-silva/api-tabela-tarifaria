package com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.repository.adapter;

import com.lucas.api_tabela_tarifaria_agua.core.domain.TabelaTarifaria;
import com.lucas.api_tabela_tarifaria_agua.core.gateway.TabelaTarifariaGateway;
import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.mapper.TabelaTarifariaMapper;
import com.lucas.api_tabela_tarifaria_agua.infra.gateway.db.repository.TabelaTarifariaJPARepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class TabelaTarifariaRepositoryAdapter implements TabelaTarifariaGateway {
    private final TabelaTarifariaJPARepository tabelaTarifariaRepository;
    private final TabelaTarifariaMapper mapper;

    @Override
    public TabelaTarifaria save(TabelaTarifaria tabelaTarifaria) {
        var jpaEntity = tabelaTarifariaRepository.save(mapper.toEntity(tabelaTarifaria));

        return mapper.toDomain(jpaEntity);
    }

    @Override
    public List<TabelaTarifaria> listAll(Pageable pageable) {
        return tabelaTarifariaRepository.findAll(pageable).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<TabelaTarifaria> findById(Long id) {
        return tabelaTarifariaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<TabelaTarifaria> findActive() {
        return tabelaTarifariaRepository.findFirstByTabelaAtivaTrueOrderByDataInicioDesc()
                .map(mapper::toDomain);
    }


}
