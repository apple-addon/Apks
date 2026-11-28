package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ServerException extends RuntimeException {
    private static final long serialVersionUID = 1;
    private int errorCode;
    private BaseResponse errorResponse;

    public ServerException() {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public BaseResponse getErrorResponse() {
        return this.errorResponse;
    }

    public void setErrorResponse(BaseResponse baseResponse) {
        this.errorResponse = baseResponse;
    }

    public ServerException(String str) {
        super(str);
    }

    public ServerException(int i10, String str) {
        super(str);
        this.errorCode = i10;
    }

    public ServerException(BaseResponse baseResponse) {
        super(baseResponse.getErrorMessage());
        int errorNumber = baseResponse.getErrorNumber();
        this.errorCode = errorNumber;
        if (errorNumber == 0 && baseResponse.getCode() != null) {
            this.errorCode = ((Integer) baseResponse.getCode()).intValue();
        }
        this.errorResponse = baseResponse;
    }

    public ServerException(String str, Throwable th2) {
        super(str, th2);
    }

    public ServerException(Throwable th2) {
        super(th2 == null ? null : th2.toString(), th2);
    }
}
