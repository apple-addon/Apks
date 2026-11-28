package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f9506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f9508d;

    public /* synthetic */ N(O0.i r1, p020ai.InterfaceC2826f r2, int r3, int r4) {
            r0 = this;
            r0.f9505a = r4
            r0.f9506b = r1
            r0.f9508d = r2
            r0.f9507c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f9505a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            switch(r0) {
                case 0: goto L20;
                default: goto L9;
            }
        L9:
            r3.getClass()
            int r3 = r1.f9507c
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            ai.f r0 = r1.f9508d
            H0.h r0 = (H0.h) r0
            O0.i r1 = r1.f9506b
            p132g0.h.a(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L20:
            r3.intValue()
            int r3 = r1.f9507c
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            O0.i r0 = r1.f9506b
            ai.f r1 = r1.f9508d
            oi.l r1 = (p308oi.l) r1
            H1.n.c(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
