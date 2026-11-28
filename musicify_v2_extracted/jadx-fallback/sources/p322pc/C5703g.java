package p322pc;

/* JADX INFO: renamed from: pc.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5703g implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f68492c;

    public C5703g(boolean r1, java.lang.String r2, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f68490a = r1
            r0.f68491b = r2
            r0.f68492c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r0 = this;
            g3.k r1 = (p135g3.k) r1
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            r3.intValue()
            java.lang.String r3 = "$this$Column"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = 571733789(0x2213f71d, float:2.0053036E-18)
            r2.P(r1)
            boolean r1 = r0.f68490a
            r3 = 0
            if (r1 == 0) goto L22
            java.lang.String r1 = r0.f68491b
            if (r1 != 0) goto L1f
            java.lang.String r1 = " "
        L1f:
            p322pc.d0.a(r1, r2, r3)
        L22:
            r2.J()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            H0.h r0 = r0.f68492c
            r0.invoke(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
