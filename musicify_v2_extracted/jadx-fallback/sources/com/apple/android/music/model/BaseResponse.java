package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BaseResponse implements java.io.Serializable {
    public static final java.lang.String SUCCESS = "success";

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.StatusTypeAdapter.class)
    @com.google.gson.annotations.Expose
    protected java.lang.Object code;

    @com.google.gson.annotations.Expose
    private java.lang.Object dialog;

    @com.google.gson.annotations.Expose
    protected java.lang.String errorMessage;

    @com.google.gson.annotations.Expose
    protected java.lang.String errorMessageKey;

    @com.google.gson.annotations.Expose
    protected int errorNumber;
    private java.lang.Throwable errorThrowable;
    protected transient java.util.Map<java.lang.String, java.lang.String> headers;

    @com.google.gson.annotations.Expose
    protected java.lang.String message;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.StatusTypeAdapter.class)
    @com.google.gson.annotations.Expose
    protected java.lang.Object status;

    @com.google.gson.annotations.Expose
    protected java.lang.String userPresentableErrorMessage;

    public BaseResponse() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "success"
            r1.status = r0
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.headers = r0
            return
    }

    public java.lang.Object getCode() {
            r0 = this;
            java.lang.Object r0 = r0.code
            return r0
    }

    public java.lang.Object getDialog() {
            r0 = this;
            java.lang.Object r0 = r0.dialog
            return r0
    }

    public java.lang.String getErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.errorMessage
            return r0
    }

    public java.lang.String getErrorMessageKey() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public int getErrorNumber() {
            r0 = this;
            int r0 = r0.errorNumber
            return r0
    }

    public java.lang.Throwable getErrorThrowable() {
            r0 = this;
            java.lang.Throwable r0 = r0.errorThrowable
            return r0
    }

    public java.util.Map<java.lang.String, java.lang.String> getHeaders() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.headers
            return r0
    }

    public java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public java.lang.String getUserPresentableErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public boolean isSuccess() {
            r2 = this;
            java.lang.Object r0 = r2.status
            if (r0 != 0) goto L6
            r2 = 1
            return r2
        L6:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L13
            java.lang.String r2 = "success"
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = r2.equalsIgnoreCase(r0)
            return r2
        L13:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r2.status
            boolean r2 = r0.equals(r2)
            return r2
    }

    public void setErrorThrowable(java.lang.Throwable r1) {
            r0 = this;
            r0.errorThrowable = r1
            java.lang.String r1 = r1.getMessage()
            r0.errorMessage = r1
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.status = r1
            return
    }

    public void setHeaders(java.util.Map<java.lang.String, java.lang.String> r1) {
            r0 = this;
            r0.headers = r1
            return
    }
}
