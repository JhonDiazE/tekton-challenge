package com.tekton.sample.hexagonal.application.service;

import com.tekton.sample.hexagonal.application.port.input.CalculationUseCase;
import com.tekton.sample.hexagonal.application.port.output.CallHistoryRepositoryPort;
import com.tekton.sample.hexagonal.application.port.output.PercentageClientPort;
import com.tekton.sample.hexagonal.domain.exceptions.PercentageNotFoundException;
import com.tekton.sample.hexagonal.domain.model.CallHistory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Objects;

@RequiredArgsConstructor
@Service
@Slf4j
public class CalculationService implements CalculationUseCase {

    private static final String PERCENT_CACHE = "percentageCache";
    private static final String PERCENT_CACHE_KEY = "currentPercent";

    private final PercentageClientPort percentageClient;
    private final CallHistoryRepositoryPort historyRepository;
    private final CacheManager cacheManager;

    @Override
    public double sumAndApplyPercentage(double num1, double num2){
        double sum = num1 + num2;
        double percent = obtainPercentageWithCacheFallback();
        double result = sum + (sum * percent);

        CallHistory record = new CallHistory(null,
                Instant.now(),
                "/api/calc/sum",
                String.format("{\"num1\":%s,\"num2\":%s}", num1, num2),
                String.valueOf(result),
                true);
        historyRepository.save(record);
        return result;
    }

    @Override
    public Page<CallHistory> getHistory(Pageable pageable) {
        return historyRepository.findAll(pageable);
    }

    private double obtainPercentageWithCacheFallback() {
        Cache cache = cacheManager.getCache(PERCENT_CACHE);
        Double cached = Objects.nonNull(cache) ? cache.get(PERCENT_CACHE_KEY, Double.class) : null;
        try {
            double fetched = percentageClient.fetchPercentage();
            if (Objects.nonNull(cache))
                cache.put(PERCENT_CACHE_KEY, fetched);
            return fetched;
        } catch (Exception e) {
            log.warn("External percentage service failed: {}. Using cached value if available.", e.getMessage());
            if (Objects.nonNull(cache)) {
                return cached;
            } else {
                throw new PercentageNotFoundException("External percentage service failed and no cached value available");
            }
        }
    }
}
