package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static java.lang.String a(int r2) {
            switch(r2) {
                case -1: goto L52;
                case 0: goto L4f;
                case 1: goto L3;
                case 2: goto L4c;
                case 3: goto L49;
                case 4: goto L46;
                case 5: goto L43;
                case 6: goto L40;
                case 7: goto L3d;
                case 8: goto L3a;
                case 9: goto L3;
                case 10: goto L37;
                case 11: goto L3;
                case 12: goto L3;
                case 13: goto L34;
                case 14: goto L31;
                case 15: goto L2e;
                case 16: goto L2b;
                case 17: goto L28;
                case 18: goto L25;
                case 19: goto L22;
                case 20: goto L1f;
                case 21: goto L1c;
                case 22: goto L19;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 21
            r1.<init>(r0)
            java.lang.String r0 = "unknown status code: "
            java.lang.String r2 = C3.c0.a(r2, r0, r1)
            return r2
        L19:
            java.lang.String r2 = "RECONNECTION_TIMED_OUT"
            return r2
        L1c:
            java.lang.String r2 = "RECONNECTION_TIMED_OUT_DURING_UPDATE"
            return r2
        L1f:
            java.lang.String r2 = "CONNECTION_SUSPENDED_DURING_CALL"
            return r2
        L22:
            java.lang.String r2 = "REMOTE_EXCEPTION"
            return r2
        L25:
            java.lang.String r2 = "DEAD_CLIENT"
            return r2
        L28:
            java.lang.String r2 = "API_NOT_CONNECTED"
            return r2
        L2b:
            java.lang.String r2 = "CANCELED"
            return r2
        L2e:
            java.lang.String r2 = "TIMEOUT"
            return r2
        L31:
            java.lang.String r2 = "INTERRUPTED"
            return r2
        L34:
            java.lang.String r2 = "ERROR"
            return r2
        L37:
            java.lang.String r2 = "DEVELOPER_ERROR"
            return r2
        L3a:
            java.lang.String r2 = "INTERNAL_ERROR"
            return r2
        L3d:
            java.lang.String r2 = "NETWORK_ERROR"
            return r2
        L40:
            java.lang.String r2 = "RESOLUTION_REQUIRED"
            return r2
        L43:
            java.lang.String r2 = "INVALID_ACCOUNT"
            return r2
        L46:
            java.lang.String r2 = "SIGN_IN_REQUIRED"
            return r2
        L49:
            java.lang.String r2 = "SERVICE_DISABLED"
            return r2
        L4c:
            java.lang.String r2 = "SERVICE_VERSION_UPDATE_REQUIRED"
            return r2
        L4f:
            java.lang.String r2 = "SUCCESS"
            return r2
        L52:
            java.lang.String r2 = "SUCCESS_CACHE"
            return r2
    }
}
