package S0;

/* JADX INFO: renamed from: S0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2105a extends kotlin.jvm.internal.n implements p308oi.l<V0.M, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f18908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f18909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0.a0.a f18911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18912e;

    public C2105a(float r1, float r2, int r3, V0.a0.a r4, boolean r5) {
            r0 = this;
            r0.f18908a = r1
            r0.f18909b = r2
            r0.f18910c = r3
            r0.f18911d = r4
            r0.f18912e = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(V0.M r5) {
            r4 = this;
            V0.M r5 = (V0.M) r5
            float r0 = r4.f18908a
            float r0 = r5.A1(r0)
            float r1 = r4.f18909b
            float r1 = r5.A1(r1)
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L1f
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L1f
            V0.u r2 = new V0.u
            int r3 = r4.f18910c
            r2.<init>(r0, r1, r3)
            goto L20
        L1f:
            r2 = 0
        L20:
            r5.L(r2)
            V0.a0$a r0 = r4.f18911d
            if (r0 != 0) goto L29
            V0.a0$a r0 = V0.a0.f23213a
        L29:
            r5.B1(r0)
            boolean r4 = r4.f18912e
            r5.v0(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
