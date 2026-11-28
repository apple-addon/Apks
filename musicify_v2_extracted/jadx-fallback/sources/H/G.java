package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.N0 f5611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H.P0 f5612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f5613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5616h;

    public G(boolean r1, O0.i r2, H.N0 r3, H.P0 r4, java.lang.String r5, H0.h r6, int r7, int r8) {
            r0 = this;
            r0.f5609a = r1
            r0.f5610b = r2
            r0.f5611c = r3
            r0.f5612d = r4
            r0.f5613e = r5
            r0.f5614f = r6
            r0.f5615g = r7
            r0.f5616h = r8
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
            int r10 = r9.f5615g
            r10 = r10 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r10)
            H0.h r5 = r9.f5614f
            H.P0 r3 = r9.f5612d
            int r8 = r9.f5616h
            boolean r0 = r9.f5609a
            O0.i r1 = r9.f5610b
            H.N0 r2 = r9.f5611c
            java.lang.String r4 = r9.f5613e
            H.S.d(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
