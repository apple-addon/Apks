package S1;

/* JADX INFO: renamed from: S1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2124t extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.S f19081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f19082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S1.T f19083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f19084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19086f;

    public C2124t(S1.S r1, p308oi.a r2, S1.T r3, H0.h r4, int r5, int r6) {
            r0 = this;
            r0.f19081a = r1
            r0.f19082b = r2
            r0.f19083c = r3
            r0.f19084d = r4
            r0.f19085e = r5
            r0.f19086f = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f19085e
            r8 = r8 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            H0.h r3 = r7.f19084d
            oi.a<kotlin.Unit> r1 = r7.f19082b
            int r6 = r7.f19086f
            S1.S r0 = r7.f19081a
            S1.T r2 = r7.f19083c
            S1.C2116k.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
