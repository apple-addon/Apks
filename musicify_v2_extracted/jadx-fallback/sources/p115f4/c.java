package p115f4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p115f4.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f57891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f57892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f57893d;

    public static java.io.Serializable a(int r3, C3.K r4) {
            if (r3 == 0) goto L7b
            r0 = 1
            r1 = 0
            if (r3 == r0) goto L6e
            r0 = 2
            if (r3 == r0) goto L69
            r2 = 3
            if (r3 == r2) goto L4d
            r2 = 8
            if (r3 == r2) goto L48
            r2 = 10
            if (r3 == r2) goto L2c
            r1 = 11
            if (r3 == r1) goto L1a
            r3 = 0
            return r3
        L1a:
            java.util.Date r3 = new java.util.Date
            long r1 = r4.u()
            double r1 = java.lang.Double.longBitsToDouble(r1)
            long r1 = (long) r1
            r3.<init>(r1)
            r4.O(r0)
            return r3
        L2c:
            int r3 = r4.E()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
        L35:
            if (r1 >= r3) goto L47
            int r2 = r4.A()
            java.io.Serializable r2 = a(r2, r4)
            if (r2 == 0) goto L44
            r0.add(r2)
        L44:
            int r1 = r1 + 1
            goto L35
        L47:
            return r0
        L48:
            java.util.HashMap r3 = b(r4)
            return r3
        L4d:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L52:
            java.lang.String r0 = c(r4)
            int r1 = r4.A()
            r2 = 9
            if (r1 != r2) goto L5f
            return r3
        L5f:
            java.io.Serializable r1 = a(r1, r4)
            if (r1 == 0) goto L52
            r3.put(r0, r1)
            goto L52
        L69:
            java.lang.String r3 = c(r4)
            return r3
        L6e:
            int r3 = r4.A()
            if (r3 != r0) goto L75
            goto L76
        L75:
            r0 = r1
        L76:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            return r3
        L7b:
            long r3 = r4.u()
            double r3 = java.lang.Double.longBitsToDouble(r3)
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            return r3
    }

    public static java.util.HashMap<java.lang.String, java.lang.Object> b(C3.K r5) {
            int r0 = r5.E()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>(r0)
            r2 = 0
        La:
            if (r2 >= r0) goto L20
            java.lang.String r3 = c(r5)
            int r4 = r5.A()
            java.io.Serializable r4 = a(r4, r5)
            if (r4 == 0) goto L1d
            r1.put(r3, r4)
        L1d:
            int r2 = r2 + 1
            goto La
        L20:
            return r1
    }

    public static java.lang.String c(C3.K r3) {
            int r0 = r3.H()
            int r1 = r3.f1639b
            r3.O(r0)
            java.lang.String r2 = new java.lang.String
            byte[] r3 = r3.f1638a
            r2.<init>(r3, r1, r0)
            return r2
    }
}
