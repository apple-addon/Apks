package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f58439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f58441d;

    public /* synthetic */ r(O0.i r1, p020ai.InterfaceC2826f r2, int r3, int r4) {
            r0 = this;
            r0.f58438a = r4
            r0.f58439b = r1
            r0.f58441d = r2
            r0.f58440c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f58438a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L20;
                default: goto Lc;
            }
        Lc:
            int r3 = r1.f58440c
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            O0.i r0 = r1.f58439b
            ai.f r1 = r1.f58441d
            oi.a r1 = (p308oi.a) r1
            p221k8.H1.a(r3, r0, r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L20:
            int r3 = r1.f58440c
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            ai.f r0 = r1.f58441d
            H0.h r0 = (H0.h) r0
            O0.i r1 = r1.f58439b
            p132g0.u.b(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
