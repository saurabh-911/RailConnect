package com.IRCTC.RailConnect.service;

import com.IRCTC.RailConnect.dto.TrainDTO;
import com.IRCTC.RailConnect.entity.Train;
import com.IRCTC.RailConnect.exception.TrainNotFoundException;
import com.IRCTC.RailConnect.repository.TrainRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TrainService {

    @Autowired
    private TrainRepository trainRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Train addTrain(Train train){
        return trainRepository.save(train);
    }

    //get (search)
    public Train getTrainById(String trainId){
        return trainRepository.findById(trainId).orElseThrow(()->new TrainNotFoundException("Train with ID "+trainId+" not found"));    // in service, where exception generates
                                                                                                                                       // declare/use runtime/custom exceptio// means: Service = throw + message
    }

    //getAll
    public Page<TrainDTO> getAllTrain(int page, int size, String sortBy, String sortDir){
        Sort sort = sortDir.trim().equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Train> all = trainRepository.findAll(pageable);
        return all.map(train -> modelMapper.map(train, TrainDTO.class));
    }

    //delete
    public void deleteTrainByID(String trainId){

        if (!trainRepository.existsById(trainId)) {
            throw new TrainNotFoundException("Train with ID " + trainId + " can't be deleted!");
        }
//        try {
        trainRepository.deleteById(trainId);
//        }catch (Exception e){
//            throw new TrainNotFoundException("Train with ID "+trainId+" can't be deleted");
//        }
    }
}
