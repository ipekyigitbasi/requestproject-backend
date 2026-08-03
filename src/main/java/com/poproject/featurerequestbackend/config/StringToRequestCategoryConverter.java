package com.poproject.featurerequestbackend.config;

import com.poproject.featurerequestbackend.model.RequestCategory;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToRequestCategoryConverter implements Converter<String, RequestCategory> {
    @Override
    public RequestCategory convert(String source) {
        return RequestCategory.fromDisplayName(source);
    }
}
