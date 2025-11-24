package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import org.springframework.stereotype.Repository;

import javax.xml.crypto.Data;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryChefRepository implements ChefRepository{
    @Override
    public List<Chef> findAll(){
        return DataHolder.chefs;
    }

    @Override
    public Optional<Chef> findById(Long id){
        return DataHolder.chefs.stream().filter(chef->chef.getId().equals(id)).findFirst();
    }

    @Override
    public Chef save(Chef chef){
        if (DataHolder.chefs.contains(chef)){
            int ind = DataHolder.chefs.indexOf(chef);
            DataHolder.chefs.set(ind, chef);
        }else{
            DataHolder.chefs.add(chef);
        }
        return chef;
    }
}
