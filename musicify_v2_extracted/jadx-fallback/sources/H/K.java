package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.N0 f5631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H.P0 f5632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f5633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5636h;

    public K(boolean r1, O0.i r2, H.N0 r3, H.P0 r4, java.lang.String r5, H0.h r6, int r7, int r8) {
            r0 = this;
            r0.f5629a = r1
            r0.f5630b = r2
            r0.f5631c = r3
            r0.f5632d = r4
            r0.f5633e = r5
            r0.f5634f = r6
            r0.f5635g = r7
            r0.f5636h = r8
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r9 = this;
            r6 = r10
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            int r10 = r9.f5635g
            r10 = r10 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r10)
            H0.h r5 = r9.f5634f
            H.P0 r3 = r9.f5632d
            int r8 = r9.f5636h
            boolean r0 = r9.f5629a
            O0.i r1 = r9.f5630b
            H.N0 r2 = r9.f5631c
            java.lang.String r4 = r9.f5633e
            H.S.f(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
