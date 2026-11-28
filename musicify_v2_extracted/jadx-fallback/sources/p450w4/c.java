package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.E<B3.a> f80210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f80211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f80212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f80213d;

    public c(java.util.List<B3.a> r3, long r4, long r6) {
            r2 = this;
            r2.<init>()
            Uf.E r3 = Uf.E.y(r3)
            r2.f80210a = r3
            r2.f80211b = r4
            r2.f80212c = r6
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 == 0) goto L1d
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 != 0) goto L1b
            goto L1d
        L1b:
            long r0 = r4 + r6
        L1d:
            r2.f80213d = r0
            return
    }
}
