package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f64833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f64834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p252m1.InterfaceC5434a0 f64835c;

    public I(O0.i r1, H0.h r2, p252m1.InterfaceC5434a0 r3, int r4) {
            r0 = this;
            r0.f64833a = r1
            r0.f64834b = r2
            r0.f64835c = r3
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
            r4 = 49
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            H0.h r0 = r2.f64834b
            m1.a0 r1 = r2.f64835c
            O0.i r2 = r2.f64833a
            p252m1.L.a(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
