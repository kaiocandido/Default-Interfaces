package serviço;

import java.security.InvalidParameterException;

public class UsInterestService implements InterestService {
    private Double interestRate;

    public UsInterestService(){

    }


    public UsInterestService(Double interestRate){
        this.interestRate = interestRate;
    }

    @Override
    public Double getInterstRate(){
        return  interestRate;
    }
}
