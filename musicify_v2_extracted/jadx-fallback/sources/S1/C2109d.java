package S1;

/* JADX INFO: renamed from: S1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2109d extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f19042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S1.H f19043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f19044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19045d;

    public C2109d(p308oi.a r1, S1.H r2, H0.h r3, int r4) {
            r0 = this;
            r0.f19042a = r1
            r0.f19043b = r2
            r0.f19044c = r3
            r0.f19045d = r4
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            r4.intValue()
            int r4 = r2.f19045d
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            H0.h r0 = r2.f19044c
            oi.a<kotlin.Unit> r1 = r2.f19042a
            S1.H r2 = r2.f19043b
            S1.C2115j.a(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
