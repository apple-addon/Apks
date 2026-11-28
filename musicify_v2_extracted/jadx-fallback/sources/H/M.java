package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C1230b0<java.lang.Boolean> f5667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i.a f5668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.N0 f5669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H.P0 f5670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f5671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5673g;

    public M(I.C1230b0 r1, O0.i.a r2, H.N0 r3, H.P0 r4, java.lang.String r5, H0.h r6, int r7) {
            r0 = this;
            r0.f5667a = r1
            r0.f5668b = r2
            r0.f5669c = r3
            r0.f5670d = r4
            r0.f5671e = r5
            r0.f5672f = r6
            r0.f5673g = r7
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
            int r9 = r8.f5673g
            r9 = r9 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r9)
            H0.h r5 = r8.f5672f
            I.b0<java.lang.Boolean> r0 = r8.f5667a
            H.N0 r2 = r8.f5669c
            H.P0 r3 = r8.f5670d
            O0.i$a r1 = r8.f5668b
            java.lang.String r4 = r8.f5671e
            H.S.b(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
