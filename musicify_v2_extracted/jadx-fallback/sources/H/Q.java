package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<java.lang.Object> f5683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Object, java.lang.Boolean> f5684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f5685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H.N0 f5686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H.P0 f5687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5689g;

    public Q(I.C0 r1, p308oi.l r2, O0.i r3, H.N0 r4, H.P0 r5, H0.h r6, int r7) {
            r0 = this;
            r0.f5683a = r1
            r0.f5684b = r2
            r0.f5685c = r3
            r0.f5686d = r4
            r0.f5687e = r5
            r0.f5688f = r6
            r0.f5689g = r7
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            int r9 = r8.f5689g
            r9 = r9 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r9)
            H0.h r5 = r8.f5688f
            O0.i r2 = r8.f5685c
            H.N0 r3 = r8.f5686d
            I.C0<java.lang.Object> r0 = r8.f5683a
            oi.l<java.lang.Object, java.lang.Boolean> r1 = r8.f5684b
            H.P0 r4 = r8.f5687e
            H.S.g(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
