package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f24654a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f24655b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f24656c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f24657d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f24658e = 0;

    static {
            r0 = 3
            long r0 = (long) r0
            r2 = 32
            long r3 = r0 << r2
            r5 = 0
            long r5 = (long) r5
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r5 = r5 | r3
            W0.b.f24654a = r5
            r5 = 1
            long r5 = (long) r5
            long r5 = r5 & r7
            long r5 = r5 | r3
            W0.b.f24655b = r5
            r5 = 2
            long r5 = (long) r5
            long r5 = r5 & r7
            long r3 = r3 | r5
            W0.b.f24656c = r3
            r3 = 4
            long r3 = (long) r3
            long r2 = r3 << r2
            long r0 = r0 & r7
            long r0 = r0 | r2
            W0.b.f24657d = r0
            return
    }

    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static java.lang.String b(long r2) {
            long r0 = W0.b.f24654a
            boolean r0 = a(r2, r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "Rgb"
            return r2
        Lb:
            long r0 = W0.b.f24655b
            boolean r0 = a(r2, r0)
            if (r0 == 0) goto L16
            java.lang.String r2 = "Xyz"
            return r2
        L16:
            long r0 = W0.b.f24656c
            boolean r0 = a(r2, r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "Lab"
            return r2
        L21:
            long r0 = W0.b.f24657d
            boolean r2 = a(r2, r0)
            if (r2 == 0) goto L2c
            java.lang.String r2 = "Cmyk"
            return r2
        L2c:
            java.lang.String r2 = "Unknown"
            return r2
    }
}
