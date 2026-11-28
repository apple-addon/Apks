package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class FailureResponse {
    public static final int BUNDLER_EXCEPTION = 1;
    public static final int ILLEGAL_STATE_EXCEPTION = 2;
    public static final int INVALID_PARAMETER_EXCEPTION = 3;
    public static final int REMOTE_EXCEPTION = 6;
    public static final int RUNTIME_EXCEPTION = 5;
    public static final int SECURITY_EXCEPTION = 4;
    public static final int UNKNOWN_ERROR = 0;
    private final int mErrorType;
    private final java.lang.String mStackTrace;

    private FailureResponse() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStackTrace = r0
            r0 = 0
            r1.mErrorType = r0
            return
    }

    public FailureResponse(java.lang.Throwable r2) {
            r1 = this;
            r1.<init>()
            java.util.Objects.requireNonNull(r2)
            java.lang.String r0 = android.util.Log.getStackTraceString(r2)
            r1.mStackTrace = r0
            boolean r0 = r2 instanceof A.f
            if (r0 == 0) goto L14
            r2 = 1
            r1.mErrorType = r2
            return
        L14:
            boolean r0 = r2 instanceof java.lang.IllegalStateException
            if (r0 == 0) goto L1c
            r2 = 2
            r1.mErrorType = r2
            return
        L1c:
            boolean r0 = r2 instanceof java.security.InvalidParameterException
            if (r0 == 0) goto L24
            r2 = 3
            r1.mErrorType = r2
            return
        L24:
            boolean r0 = r2 instanceof java.lang.SecurityException
            if (r0 == 0) goto L2c
            r2 = 4
            r1.mErrorType = r2
            return
        L2c:
            boolean r0 = r2 instanceof java.lang.RuntimeException
            if (r0 == 0) goto L34
            r2 = 5
            r1.mErrorType = r2
            return
        L34:
            boolean r2 = r2 instanceof android.os.RemoteException
            if (r2 == 0) goto L3c
            r2 = 6
            r1.mErrorType = r2
            return
        L3c:
            r2 = 0
            r1.mErrorType = r2
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.car.app.FailureResponse
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.car.app.FailureResponse r4 = (androidx.car.app.FailureResponse) r4
            int r0 = r3.mErrorType
            int r2 = r4.mErrorType
            if (r0 != r2) goto L1a
            java.lang.String r3 = r3.mStackTrace
            java.lang.String r4 = r4.mStackTrace
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L1a
            r3 = 1
            return r3
        L1a:
            return r1
    }

    public int getErrorType() {
            r0 = this;
            int r0 = r0.mErrorType
            return r0
    }

    public java.lang.String getStackTrace() {
            r0 = this;
            java.lang.String r0 = r0.mStackTrace
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mErrorType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r1.mStackTrace
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
