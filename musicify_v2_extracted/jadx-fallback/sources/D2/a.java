package D2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Set<java.lang.Integer> f2539a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2540b = 0;

    /* JADX INFO: renamed from: D2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0025a {
        public static void a(android.os.ResultReceiver r3, java.lang.String r4, java.lang.String r5) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "errMsg"
                kotlin.jvm.internal.l.g(r5, r0)
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.lang.String r1 = "FAILURE_RESPONSE"
                r2 = 1
                r0.putBoolean(r1, r2)
                java.lang.String r1 = "EXCEPTION_TYPE"
                r0.putString(r1, r4)
                java.lang.String r4 = "EXCEPTION_MESSAGE"
                r0.putString(r4, r5)
                r4 = 2147483647(0x7fffffff, float:NaN)
                r3.send(r4, r0)
                return
        }

        public static void b(android.os.ResultReceiver r3, int r4, int r5, android.content.Intent r6) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r3, r0)
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.lang.String r1 = "FAILURE_RESPONSE"
                r2 = 0
                r0.putBoolean(r1, r2)
                java.lang.String r1 = "ACTIVITY_REQUEST_CODE"
                r0.putInt(r1, r4)
                java.lang.String r4 = "RESULT_DATA"
                r0.putParcelable(r4, r6)
                r3.send(r5, r0)
                return
        }
    }

    static {
            r0 = 7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            D2.a.f2539a = r0
            r0 = 1
            D2.a.f2540b = r0
            return
    }
}
