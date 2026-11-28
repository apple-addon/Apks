package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p290o0.m f66385c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.A f66386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.Q f66387b;

    static {
            o0.m r0 = new o0.m
            r1 = 0
            r0.<init>(r1, r1)
            p290o0.m.f66385c = r0
            return
    }

    public m(p252m1.A r1, p507z1.Q r2) {
            r0 = this;
            r0.<init>()
            r0.f66386a = r1
            r0.f66387b = r2
            return
    }

    public static p290o0.m a(p290o0.m r1, p291o1.AbstractC5558d0 r2, p507z1.Q r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L6
            m1.A r2 = r1.f66386a
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            z1.Q r3 = r1.f66387b
        Lc:
            o0.m r1 = new o0.m
            r1.<init>(r2, r3)
            return r1
    }
}
