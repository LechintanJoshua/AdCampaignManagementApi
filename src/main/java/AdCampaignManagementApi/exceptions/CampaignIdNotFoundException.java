package AdCampaignManagementApi.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CampaignIdNotFoundException extends RuntimeException {
    public CampaignIdNotFoundException(String message) {
        super(message);
    }
}
