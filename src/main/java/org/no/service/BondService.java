package org.no.service;

import org.no.model.Bond;

import java.util.List;

public interface BondService {
    List<Bond> getAllBonds();

    List<Bond> getBondById(String id);
}
