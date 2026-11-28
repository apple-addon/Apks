package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21274c;

    public /* synthetic */ b0(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f21272a = r2
            r0.f21273b = r3
            r0.f21274c = r4
            r0.<init>()
            return
    }

    public /* synthetic */ b0(p268mh.C5525w r1, p308oi.a r2, int r3) {
            r0 = this;
            r3 = 2
            r0.f21272a = r3
            r0.<init>()
            r0.f21274c = r1
            r0.f21273b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f21273b
            java.lang.Object r1 = r3.f21274c
            r2 = 1
            int r3 = r3.f21272a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            switch(r3) {
                case 0: goto L3b;
                case 1: goto L2d;
                case 2: goto L1f;
                default: goto L11;
            }
        L11:
            int r3 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.widget.charts.a r0 = (com.apple.android.music.widget.charts.a) r0
            r0.f1(r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1f:
            int r3 = com.apple.android.music.library3.librarypin.o.m(r2)
            mh.w r1 = (p268mh.C5525w) r1
            oi.a r0 = (p308oi.a) r0
            com.apple.android.music.library3.i1.a(r1, r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2d:
            int r3 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = (java.lang.String) r1
            p057cb.C3181p0.a(r0, r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3b:
            int r3 = com.apple.android.music.library3.librarypin.o.m(r2)
            oi.a r0 = (p308oi.a) r0
            oi.a r1 = (p308oi.a) r1
            Ta.j0.d(r0, r1, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
