package H;

/* JADX INFO: renamed from: H.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1172k0 extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<java.lang.Object> f5818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.E<java.lang.Float> f5820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Object, java.lang.Object> f5821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f5822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5823f;

    public C1172k0(I.C0 r1, O0.i r2, I.E r3, p308oi.l r4, H0.h r5, int r6) {
            r0 = this;
            r0.f5818a = r1
            r0.f5819b = r2
            r0.f5820c = r3
            r0.f5821d = r4
            r0.f5822e = r5
            r0.f5823f = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f5823f
            r8 = r8 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r8)
            H0.h r4 = r7.f5822e
            I.C0<java.lang.Object> r0 = r7.f5818a
            O0.i r1 = r7.f5819b
            I.E<java.lang.Float> r2 = r7.f5820c
            oi.l<java.lang.Object, java.lang.Object> r3 = r7.f5821d
            H.C1174l0.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
