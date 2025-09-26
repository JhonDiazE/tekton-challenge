package com.tekton.sample.hexagonal.infra.client;

import com.tekton.sample.hexagonal.application.port.output.PercentageClientPort;
import com.tekton.sample.hexagonal.domain.exceptions.InvalidPercentageRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MockPercentageClient implements PercentageClientPort {

    /**
     * Este mock devuelve un porcentaje fijo (por ejemplo, 0.10 => 10%).
     * Puedes simular un fallo configurando mock.fail=true en las propiedades (para pruebas).
     */
    @Value("${mock.percentage.value:0.10}")
    private double percentValue;

    @Value("${mock.percentage.fail:false}")
    private boolean fail;

    @Override
    public double fetchPercentage(){
        if (fail) {
            throw new InvalidPercentageRequestException("Simulated external service failure");
        }
        return percentValue;
    }
}
