package V;

/* JADX INFO: renamed from: V.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2526q implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23154d;

    public /* synthetic */ C2526q(java.lang.Object r1, int r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f23151a = r5
            r0.f23153c = r1
            r0.f23152b = r2
            r0.f23154d = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C2526q(kotlin.Pair r2, Ta.C2389n r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f23151a = r0
            r1.<init>()
            r1.f23153c = r2
            r1.f23154d = r3
            r1.f23152b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f23151a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L21;
                default: goto L9;
            }
        L9:
            r4.getClass()
            r4 = 7
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f23154d
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r2.f23153c
            O0.i r1 = (O0.i) r1
            int r2 = r2.f23152b
            p456wa.C6694o.a(r1, r2, r0, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            r4.intValue()
            int r4 = r2.f23152b
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f23153c
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r2 = r2.f23154d
            Ta.n r2 = (Ta.C2389n) r2
            Va.k.e(r0, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3a:
            r4.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            int r0 = r2.f23152b
            java.lang.Object r1 = r2.f23154d
            java.lang.Object r2 = r2.f23153c
            V.r r2 = (V.r) r2
            r2.h(r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
