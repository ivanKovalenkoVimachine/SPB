package org.no.service.impl;

import org.no.model.Bond;
import org.no.repository.BondRepository;
import org.no.service.BondService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BondServiceImpl implements BondService {

    @Override
    public List<Bond> getAllBonds() {
        return BondRepository.getSomeBonds();
    }

    @Override
    public List<Bond> getBondById(String id) {
        return BondRepository.getBondById(id);
    }
}
