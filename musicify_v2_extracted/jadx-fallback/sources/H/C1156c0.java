package H;

/* JADX INFO: renamed from: H.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1156c0 extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.E<java.lang.Float> f5774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f5775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f5776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5778g;

    public C1156c0(java.lang.Object r1, O0.i r2, I.E r3, java.lang.String r4, H0.h r5, int r6, int r7) {
            r0 = this;
            r0.f5772a = r1
            r0.f5773b = r2
            r0.f5774c = r3
            r0.f5775d = r4
            r0.f5776e = r5
            r0.f5777f = r6
            r0.f5778g = r7
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            int r9 = r8.f5777f
            r9 = r9 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r9)
            H0.h r4 = r8.f5776e
            I.E<java.lang.Float> r2 = r8.f5774c
            int r7 = r8.f5778g
            java.lang.Object r0 = r8.f5772a
            O0.i r1 = r8.f5773b
            java.lang.String r3 = r8.f5775d
            H.C1174l0.b(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
