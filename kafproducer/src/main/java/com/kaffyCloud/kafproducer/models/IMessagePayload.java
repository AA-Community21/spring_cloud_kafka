package com.kaffyCloud.kafproducer.models;

import java.util.Map;

public interface IMessagePayload {

    Object getPayload();

    void setPayload(Object payload);

    Map<String, Object> getHeaders();

    void setHeaders(Map<String, Object> headers);
}
