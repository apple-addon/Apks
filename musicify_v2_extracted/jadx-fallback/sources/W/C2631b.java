package W;

/* JADX INFO: renamed from: W.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2631b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f24465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24467e;

    public C2631b() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f24467e = r0
            return
    }

    public static long a(long r4, long r6) {
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            return r4
        L7:
            r0 = 4
            long r0 = (long) r0
            long r6 = r6 / r0
            r2 = 3
            long r2 = (long) r2
            long r6 = r6 * r2
            long r4 = r4 / r0
            long r4 = r4 + r6
            return r4
    }
}
