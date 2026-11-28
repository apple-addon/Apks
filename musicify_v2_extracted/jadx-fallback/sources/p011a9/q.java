package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28910d;

    public /* synthetic */ q(O0.i r1, H0.h r2, int r3, int r4) {
            r0 = this;
            r3 = 0
            r0.f28907a = r3
            r0.<init>()
            r0.f28909c = r1
            r0.f28910d = r2
            r0.f28908b = r4
            return
    }

    public /* synthetic */ q(p242la.C5328d r2, java.lang.String r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f28907a = r0
            r1.<init>()
            r1.f28909c = r2
            r1.f28910d = r3
            r1.f28908b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f28907a
            switch(r0) {
                case 0: goto L2c;
                default: goto L5;
            }
        L5:
            r6 = r8
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = r9
            java.util.List r4 = (java.util.List) r4
            java.lang.String r8 = "list"
            kotlin.jvm.internal.l.g(r4, r8)
            java.lang.Object r8 = r7.f28909c
            la.d r8 = (p242la.C5328d) r8
            la.b0 r1 = r8.f63899h
            int r8 = r7.f28908b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            java.lang.String r2 = "FEATURED_CONTENT"
            java.lang.Object r7 = r7.f28910d
            r3 = r7
            java.lang.String r3 = (java.lang.String) r3
            r1.k(r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2c:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r9 = 49
            int r9 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r0 = r7.f28910d
            H0.h r0 = (H0.h) r0
            int r1 = r7.f28908b
            java.lang.Object r7 = r7.f28909c
            O0.i r7 = (O0.i) r7
            p011a9.s.a(r7, r0, r8, r9, r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
