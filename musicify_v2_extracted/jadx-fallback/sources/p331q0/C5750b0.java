package p331q0;

/* JADX INFO: renamed from: q0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5750b0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f69102b;

    public /* synthetic */ C5750b0(H0.h r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f69101a = r2
            r0.<init>()
            r0.f69102b = r1
            return
    }

    public /* synthetic */ C5750b0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f69101a = r2
            r0.f69102b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f69101a
            switch(r0) {
                case 0: goto L2a;
                case 1: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f69102b
            w0.p1 r3 = (p446w0.C6472p1) r3
            java.lang.Long r4 = (java.lang.Long) r4
            java.lang.Long r5 = (java.lang.Long) r5
            r3.f(r4, r5)     // Catch: java.lang.IllegalArgumentException -> L10
        L10:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L13:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 55
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r3 = r3.f69102b
            H0.h r3 = (H0.h) r3
            p446w0.C6440k4.a(r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2a:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0 = r5 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L3a
            r0 = r2
            goto L3b
        L3a:
            r0 = 0
        L3b:
            r5 = r5 & r2
            boolean r5 = r4.s(r5, r0)
            if (r5 == 0) goto L63
            z0.E1 r5 = p331q0.i1.f69200b
            java.lang.Object r5 = r4.y(r5)
            q0.h1 r5 = (p331q0.h1) r5
            z1.X r5 = r5.f69191k
            Sb.n r0 = new Sb.n
            java.lang.Object r3 = r3.f69102b
            H0.h r3 = (H0.h) r3
            r1 = 3
            r0.<init>(r3, r1)
            r3 = -1686273317(0xffffffff9b7d82db, float:-2.0969951E-22)
            H0.h r3 = H0.i.c(r3, r2, r0, r4)
            r0 = 48
            p331q0.g1.a(r5, r3, r4, r0)
            goto L66
        L63:
            r4.I()
        L66:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
