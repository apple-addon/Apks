package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ServerException extends java.lang.RuntimeException {
    private static final long serialVersionUID = 1;
    private int errorCode;
    private com.apple.android.music.model.BaseResponse errorResponse;

    public ServerException() {
            r0 = this;
            r0.<init>()
            return
    }

    public ServerException(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>(r2)
            r0.errorCode = r1
            return
    }

    public ServerException(com.apple.android.music.model.BaseResponse r2) {
            r1 = this;
            java.lang.String r0 = r2.getErrorMessage()
            r1.<init>(r0)
            int r0 = r2.getErrorNumber()
            r1.errorCode = r0
            if (r0 != 0) goto L21
            java.lang.Object r0 = r2.getCode()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r2.getCode()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.errorCode = r0
        L21:
            r1.errorResponse = r2
            return
    }

    public ServerException(java.lang.String r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public ServerException(java.lang.String r1, java.lang.Throwable r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public ServerException(java.lang.Throwable r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r0 = 0
            goto L8
        L4:
            java.lang.String r0 = r2.toString()
        L8:
            r1.<init>(r0, r2)
            return
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public com.apple.android.music.model.BaseResponse getErrorResponse() {
            r0 = this;
            com.apple.android.music.model.BaseResponse r0 = r0.errorResponse
            return r0
    }

    public void setErrorResponse(com.apple.android.music.model.BaseResponse r1) {
            r0 = this;
            r0.errorResponse = r1
            return
    }
}
