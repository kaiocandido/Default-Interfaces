package serviço;

import java.security.InvalidParameterException;

public class BrazilInterestService implements InterestService {
    private Double interestRate;

    public BrazilInterestService(){

    }


    public BrazilInterestService(Double interestRate){
        this.interestRate = interestRate;
    }

    @Override
    public Double getInterstRate(){
        return  interestRate;
    }

}
