package S;

/* JADX INFO: renamed from: S.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2089s implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f18844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f18848f;

    public /* synthetic */ C2089s(O0.i r2, O0.e r3, H0.h r4, int r5, int r6) {
            r1 = this;
            r0 = 0
            r1.f18843a = r0
            r1.<init>()
            r1.f18844b = r2
            r1.f18847e = r3
            r1.f18848f = r4
            r1.f18845c = r5
            r1.f18846d = r6
            return
    }

    public /* synthetic */ C2089s(p308oi.a r2, O0.i r3, p308oi.a r4, int r5, int r6) {
            r1 = this;
            r0 = 1
            r1.f18843a = r0
            r1.<init>()
            r1.f18847e = r2
            r1.f18844b = r3
            r1.f18848f = r4
            r1.f18845c = r5
            r1.f18846d = r6
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f18843a
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r8 = r7.f18845c
            r8 = r8 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            ai.f r8 = r7.f18848f
            r3 = r8
            oi.a r3 = (p308oi.a) r3
            int r6 = r7.f18846d
            java.lang.Object r8 = r7.f18847e
            r1 = r8
            oi.a r1 = (p308oi.a) r1
            O0.i r2 = r7.f18844b
            p057cb.C3153b0.c(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L29:
            r3 = r8
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r8 = r7.f18845c
            r8 = r8 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r8)
            ai.f r8 = r7.f18848f
            r2 = r8
            H0.h r2 = (H0.h) r2
            int r5 = r7.f18846d
            O0.i r0 = r7.f18844b
            java.lang.Object r7 = r7.f18847e
            r1 = r7
            O0.e r1 = (O0.e) r1
            S.C2093u.a(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
