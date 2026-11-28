package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class D extends java.lang.Exception {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f86442d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86443e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86444f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f86445g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f86446h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f86447j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f86450c;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.D.f86442d = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.D.f86443e = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.D.f86444f = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.D.f86445g = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.D.f86446h = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.D.f86447j = r0
            return
    }

    public D(java.lang.String r1, java.lang.Throwable r2, int r3, android.os.Bundle r4, long r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f86448a = r3
            r0.f86450c = r4
            r0.f86449b = r5
            return
    }

    public boolean a(p509z3.D r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L5e
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L12
            goto L5e
        L12:
            java.lang.Throwable r2 = r6.getCause()
            java.lang.Throwable r3 = r7.getCause()
            if (r2 == 0) goto L3c
            if (r3 == 0) goto L3c
            java.lang.String r4 = r2.getMessage()
            java.lang.String r5 = r3.getMessage()
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 != 0) goto L2d
            return r1
        L2d:
            java.lang.Class r2 = r2.getClass()
            java.lang.Class r3 = r3.getClass()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L41
            return r1
        L3c:
            if (r2 != 0) goto L5e
            if (r3 == 0) goto L41
            goto L5e
        L41:
            int r2 = r6.f86448a
            int r3 = r7.f86448a
            if (r2 != r3) goto L5e
            java.lang.String r2 = r6.getMessage()
            java.lang.String r3 = r7.getMessage()
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L5e
            long r2 = r6.f86449b
            long r6 = r7.f86449b
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L5e
            return r0
        L5e:
            return r1
    }
}
