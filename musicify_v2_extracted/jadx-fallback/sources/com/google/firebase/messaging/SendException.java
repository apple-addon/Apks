package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SendException extends java.lang.Exception {
    public static final int ERROR_INVALID_PARAMETERS = 1;
    public static final int ERROR_SIZE = 2;
    public static final int ERROR_TOO_MANY_MESSAGES = 4;
    public static final int ERROR_TTL_EXCEEDED = 3;
    public static final int ERROR_UNKNOWN = 0;
    private final int errorCode;

    public SendException(java.lang.String r1) {
            r0 = this;
            r0.<init>(r1)
            int r1 = r0.parseErrorCode(r1)
            r0.errorCode = r1
            return
    }

    private int parseErrorCode(java.lang.String r7) {
            r6 = this;
            r6 = 4
            r0 = 3
            r1 = 2
            r2 = 1
            r3 = 0
            if (r7 != 0) goto L8
            return r3
        L8:
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r7 = r7.toLowerCase(r4)
            r7.getClass()
            r4 = -1
            int r5 = r7.hashCode()
            switch(r5) {
                case -1743242157: goto L46;
                case -1290953729: goto L3b;
                case -920906446: goto L30;
                case -617027085: goto L25;
                case -95047692: goto L1a;
                default: goto L19;
            }
        L19:
            goto L50
        L1a:
            java.lang.String r5 = "missing_to"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L23
            goto L50
        L23:
            r4 = r6
            goto L50
        L25:
            java.lang.String r5 = "messagetoobig"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L2e
            goto L50
        L2e:
            r4 = r0
            goto L50
        L30:
            java.lang.String r5 = "invalid_parameters"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L39
            goto L50
        L39:
            r4 = r1
            goto L50
        L3b:
            java.lang.String r5 = "toomanymessages"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L44
            goto L50
        L44:
            r4 = r2
            goto L50
        L46:
            java.lang.String r5 = "service_not_available"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L4f
            goto L50
        L4f:
            r4 = r3
        L50:
            switch(r4) {
                case 0: goto L57;
                case 1: goto L56;
                case 2: goto L55;
                case 3: goto L54;
                case 4: goto L55;
                default: goto L53;
            }
        L53:
            return r3
        L54:
            return r1
        L55:
            return r2
        L56:
            return r6
        L57:
            return r0
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }
}
