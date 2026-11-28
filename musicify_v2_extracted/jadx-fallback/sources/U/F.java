package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.A0 f21587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A0 f21588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f21590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W.C2630a0 f21591e;

    public F(int r3, int r4) {
            r2 = this;
            r2.<init>()
            z0.A0 r0 = new z0.A0
            r0.<init>(r3)
            r2.f21587a = r0
            z0.A0 r0 = new z0.A0
            r0.<init>(r4)
            r2.f21588b = r0
            W.a0 r4 = new W.a0
            r0 = 30
            r1 = 100
            r4.<init>(r3, r0, r1)
            r2.f21591e = r4
            return
    }

    public final void a(int r3, int r4) {
            r2 = this;
            float r0 = (float) r3
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L7
            goto L1d
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index should be non-negative ("
            r0.<init>(r1)
            r0.append(r3)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            R.d.a(r0)
        L1d:
            z0.A0 r0 = r2.f21587a
            r0.f(r3)
            W.a0 r0 = r2.f21591e
            r0.d(r3)
            z0.A0 r2 = r2.f21588b
            r2.f(r4)
            return
    }
}
