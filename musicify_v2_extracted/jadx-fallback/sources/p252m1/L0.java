package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p252m1.M0 f64849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f64850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p252m1.N0, O1.a, p252m1.InterfaceC5436b0> f64851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f64852d;

    public L0(p252m1.M0 r1, O0.i r2, p308oi.p r3, int r4) {
            r0 = this;
            r0.f64849a = r1
            r0.f64850b = r2
            r0.f64851c = r3
            r0.f64852d = r4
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
            int r4 = r2.f64852d
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            oi.p<m1.N0, O1.a, m1.b0> r0 = r2.f64851c
            m1.M0 r1 = r2.f64849a
            O0.i r2 = r2.f64850b
            p252m1.K0.b(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
