package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f68748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68754h;

    public final void a(int r3, int r4) {
            r2 = this;
            r2.f68749c = r3
            r2.f68750d = r4
            r0 = 1
            r2.f68754h = r0
            boolean r0 = r2.f68753g
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L16
            if (r4 == r1) goto L11
            r2.f68747a = r4
        L11:
            if (r3 == r1) goto L1e
            r2.f68748b = r3
            return
        L16:
            if (r3 == r1) goto L1a
            r2.f68747a = r3
        L1a:
            if (r4 == r1) goto L1e
            r2.f68748b = r4
        L1e:
            return
    }
}
