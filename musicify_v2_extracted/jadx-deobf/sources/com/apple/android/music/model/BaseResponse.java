package com.apple.android.music.model;

import com.apple.android.music.typeadapter.StatusTypeAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseResponse implements Serializable {
    public static final String SUCCESS = "success";

    @JsonAdapter(StatusTypeAdapter.class)
    @Expose
    protected Object code;

    @Expose
    private Object dialog;

    @Expose
    protected String errorMessage;

    @Expose
    protected String errorMessageKey;

    @Expose
    protected int errorNumber;
    private Throwable errorThrowable;

    @Expose
    protected String message;

    @Expose
    protected String userPresentableErrorMessage;

    @JsonAdapter(StatusTypeAdapter.class)
    @Expose
    protected Object status = SUCCESS;
    protected transient Map<String, String> headers = Collections.EMPTY_MAP;

    public Object getCode() {
        return this.code;
    }

    public Object getDialog() {
        return this.dialog;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    public int getErrorNumber() {
        return this.errorNumber;
    }

    public Throwable getErrorThrowable() {
        return this.errorThrowable;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getMessage() {
        return this.message;
    }

    public Object getStatus() {
        return this.status;
    }

    public String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public boolean isSuccess() {
        Object obj = this.status;
        if (obj == null) {
            return true;
        }
        if (obj instanceof String) {
            return SUCCESS.equalsIgnoreCase((String) obj);
        }
        Integer num = 0;
        return num.equals(this.status);
    }

    public void setErrorThrowable(Throwable th2) {
        this.errorThrowable = th2;
        this.errorMessage = th2.getMessage();
        this.status = -1;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = map;
    }
}
