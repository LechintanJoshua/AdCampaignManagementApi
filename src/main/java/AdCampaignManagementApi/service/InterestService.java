package AdCampaignManagementApi.service;

import AdCampaignManagementApi.exceptions.InterestIdNotFoundException;
import AdCampaignManagementApi.model.Interest;
import AdCampaignManagementApi.repository.InterestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clasa Service responsabila de logica pentru entitatea Interest
 */
@Service
public class InterestService {
    @Autowired
    private InterestRepository interestRepository;

    /**
     * Metoda pentru gasirea tuturor intereselor
     * @return Lista de interese
     */
    public List<Interest> getAllInterests () {
        return interestRepository.findAll();
    }

    /**
     * Metoda pentru gasirea unui interes dupa un Id
     * @param id Id-ul interesului
     * @return Interesul gasit
     * @throws InterestIdNotFoundException Exceptie daca id-ul nu exista
     */
    public Interest getInterestById (Long id)
        throws InterestIdNotFoundException {
        return interestRepository.findById(id)
                .orElseThrow(() -> new InterestIdNotFoundException("Interesul cu id-ul: " + id + " nu exista."));
    }

    /**
     * Metoda pentru adaugarea unui Interes
     * @param interest Interesul care va fi adaugat
     * @return Noul Interes
     */
    public Interest addInterest (Interest interest) {
        return interestRepository.save(interest);
    }

    /**
     * Metoda pentru updatarea Interesului
     * @param id Id-ul interesului
     * @param interestDetails Noile sale detalii/Noul Interes
     * @return Nou Interes actualizat
     */
    public Interest updateInterest (Long id, Interest interestDetails) {
        Interest i = interestRepository.findById(id)
                        .orElseThrow(() ->
                                new InterestIdNotFoundException("Interesul cu id-ul: " + id + " nu exista."));

        i.setName(interestDetails.getName());

        return interestRepository.save(i);
    }

    /**
     * Metoda pentru stergerea unui Interes
     * @param id Id-ul interesului care va fi sters
     */
    public void deleteInterest (Long id) {
        interestRepository.deleteById(id);
    }
}
