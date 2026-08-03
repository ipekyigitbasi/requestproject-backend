package com.poproject.featurerequestbackend.config;

import com.poproject.featurerequestbackend.model.RequestStatus;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToRequestStatusConverter implements Converter<String, RequestStatus> {
    @Override
    public RequestStatus convert(String source) {
        return RequestStatus.fromDisplayName(source);
    }
}