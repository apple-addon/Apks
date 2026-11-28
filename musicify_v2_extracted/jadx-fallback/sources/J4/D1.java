package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8033c;

    public /* synthetic */ D1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8031a = r2
            r0.f8032b = r1
            r0.f8033c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f8033c
            java.lang.Object r1 = r2.f8032b
            int r2 = r2.f8031a
            switch(r2) {
                case 0: goto L2a;
                case 1: goto L1c;
                default: goto L9;
            }
        L9:
            K3.q r1 = (K3.C1614q) r1
            r1.getClass()
            int r2 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r2 = r1.f10419b
            java.lang.Exception r0 = (java.lang.Exception) r0
            androidx.media3.exoplayer.c r2 = r2.f31752a
            J3.a r2 = r2.f31743s
            r2.B(r0)
            return
        L1c:
            J4.a3 r1 = (J4.C1373a3) r1
            J4.n4 r0 = (J4.n4) r0
            K4.C r2 = r1.E(r0)
            K4.A r0 = r1.l
            r0.b(r2)
            return
        L2a:
            Zf.q r1 = (Zf.q) r1
            K4.j r0 = (K4.j) r0
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> L3f
            J4.v4 r2 = (J4.v4) r2     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = "SessionResult must not be null"
            F3.m.u(r2, r1)     // Catch: java.lang.Throwable -> L3f
            android.os.Bundle r2 = r2.f9079b     // Catch: java.lang.Throwable -> L3f
            r0.f(r2)     // Catch: java.lang.Throwable -> L3f
            goto L48
        L3f:
            r2 = move-exception
            java.lang.String r1 = "Custom action failed"
            C3.C1005x.h(r1, r2)
            r0.e()
        L48:
            return
    }
}
