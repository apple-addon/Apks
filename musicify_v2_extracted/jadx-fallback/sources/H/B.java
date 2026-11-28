package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<java.lang.Object> f5580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Object, java.lang.Boolean> f5581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f5582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H.M0 f5583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H.O0 f5584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<H.EnumC1176m0, H.EnumC1176m0, java.lang.Boolean> f5585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f5586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5587h;

    public B(I.C0 r1, p308oi.l r2, O0.i r3, H.M0 r4, H.O0 r5, p308oi.p r6, H0.h r7, int r8) {
            r0 = this;
            r0.f5580a = r1
            r0.f5581b = r2
            r0.f5582c = r3
            r0.f5583d = r4
            r0.f5584e = r5
            r0.f5585f = r6
            r0.f5586g = r7
            r0.f5587h = r8
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r7 = r10
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            int r10 = r9.f5587h
            r10 = r10 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r10)
            H0.h r6 = r9.f5586g
            H.O0 r4 = r9.f5584e
            oi.p<H.m0, H.m0, java.lang.Boolean> r5 = r9.f5585f
            I.C0<java.lang.Object> r0 = r9.f5580a
            oi.l<java.lang.Object, java.lang.Boolean> r1 = r9.f5581b
            O0.i r2 = r9.f5582c
            H.M0 r3 = r9.f5583d
            H.S.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
