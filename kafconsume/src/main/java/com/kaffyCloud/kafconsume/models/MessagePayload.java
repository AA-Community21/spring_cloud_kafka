package com.kaffyCloud.kafconsume.models;



import java.util.Map;

public class MessagePayload implements IMessagePayload {


    private Object payload;
    private Map<String, Object> headers;

    @Override
    public Object getPayload() {
        return this.payload;
    }

    @Override
    public void setPayload(Object payload) {
        this.payload = payload;
    }

    @Override
    public Map<String, Object> getHeaders() {
        return this.headers;
    }

    @Override
    public void setHeaders(Map<String, Object> headers) {
        this.headers = headers;
    }

    @Override
    public String toString() {
        return "MessagePayload{" +
                "payload=" + payload +
                ", headers=" + headers +
                '}';
    }
}
