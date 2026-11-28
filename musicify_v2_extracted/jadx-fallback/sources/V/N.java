package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.A0 f23043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A0 f23044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f23046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W.C2630a0 f23047e;

    public N(int r3, int r4) {
            r2 = this;
            r2.<init>()
            z0.A0 r0 = new z0.A0
            r0.<init>(r3)
            r2.f23043a = r0
            z0.A0 r0 = new z0.A0
            r0.<init>(r4)
            r2.f23044b = r0
            W.a0 r4 = new W.a0
            r0 = 90
            r1 = 200(0xc8, float:2.8E-43)
            r4.<init>(r3, r0, r1)
            r2.f23047e = r4
            return
    }

    public final void a(int r3, int r4) {
            r2 = this;
            float r0 = (float) r3
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L7
            goto Lc
        L7:
            java.lang.String r0 = "Index should be non-negative"
            R.d.a(r0)
        Lc:
            z0.A0 r0 = r2.f23043a
            r0.f(r3)
            W.a0 r0 = r2.f23047e
            r0.d(r3)
            z0.A0 r2 = r2.f23044b
            r2.f(r4)
            return
    }
}
