package serviço;

import java.security.InvalidParameterException;

public interface InterestService {
    Double getInterstRate();

    default Double payment(double amount, int months){
        if (months < 1) {
            throw new InvalidParameterException(("Months must be greater than zero"));
        }
        return amount * Math.pow ((1 + getInterstRate() / 100), months);
    }


}
