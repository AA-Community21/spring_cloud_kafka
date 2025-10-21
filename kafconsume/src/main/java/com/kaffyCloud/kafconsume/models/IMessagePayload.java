package com.kaffyCloud.kafconsume.models;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.util.Map;

@JsonDeserialize(as = MessagePayload.class)
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "@class", defaultImpl = MessagePayload.class)
public interface IMessagePayload {

    Object getPayload();

    void setPayload(Object payload);

    Map<String, Object> getHeaders();

    void setHeaders(Map<String, Object> headers);
}
