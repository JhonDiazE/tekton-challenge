package com.tekton.sample.hexagonal.application.service;

import com.tekton.sample.hexagonal.application.port.output.CallHistoryRepositoryPort;
import com.tekton.sample.hexagonal.application.port.output.PercentageClientPort;
import com.tekton.sample.hexagonal.domain.exceptions.InvalidPercentageRequestException;
import org.junit.jupiter.api.*;
import org.mockito.*;

import org.springframework.cache.concurrent.ConcurrentMapCacheManager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CalculationServiceTest {

    @Mock
    PercentageClientPort percentageClient;

    @Mock
    CallHistoryRepositoryPort historyRepo;

    CalculationService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        var cacheManager = new ConcurrentMapCacheManager("percentageCache");
        service = new CalculationService(percentageClient, historyRepo, cacheManager);
    }

    @Test
    void testSumAndApply_whenExternalReturnsValue() throws Exception {
        when(percentageClient.fetchPercentage()).thenReturn(0.2); // 20%
        double result = service.sumAndApplyPercentage(100, 50); // sum=150 => +20% => 180
        assertEquals(180.0, result, 1e-6);
        verify(historyRepo, times(1)).save(any());
    }

    @Test
    void testCacheFallback_whenExternalFails_usesCached() throws Exception {
        // first call: external returns 10%
        when(percentageClient.fetchPercentage()).thenReturn(0.10);
        double r1 = service.sumAndApplyPercentage(10, 0);
        assertEquals(11.0, r1, 1e-6);

        // second call: external fails, service should use cached 10%
        when(percentageClient.fetchPercentage()).thenThrow(new InvalidPercentageRequestException("fail"));
        double r2 = service.sumAndApplyPercentage(20, 0);
        assertEquals(22.0, r2, 1e-6);
    }


}
