package p172i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f59388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f59389c;

    public /* synthetic */ a(java.lang.Object r1, p020ai.InterfaceC2826f r2, int r3, int r4) {
            r0 = this;
            r0.f59387a = r4
            r0.f59388b = r1
            r0.f59389c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f59387a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L20;
                default: goto Lc;
            }
        Lc:
            r3 = 49
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            ai.f r0 = r1.f59389c
            H0.h r0 = (H0.h) r0
            java.lang.Object r1 = r1.f59388b
            z1.X r1 = (p507z1.X) r1
            p331q0.g1.a(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L20:
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f59388b
            i0.c r0 = (p172i0.c) r0
            ai.f r1 = r1.f59389c
            oi.a r1 = (p308oi.a) r1
            r0.b(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
