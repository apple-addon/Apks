package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8070c;

    public /* synthetic */ G1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8068a = r2
            r0.f8069b = r1
            r0.f8070c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f8068a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f8069b
            java.util.concurrent.Callable r0 = (java.util.concurrent.Callable) r0
            java.lang.Object r3 = r3.f8070c
            qg.j$a r3 = (qg.j.a) r3
            qg.j r3 = r3.f74361a
            java.lang.Object r0 = r0.call()     // Catch: java.lang.Exception -> L17
            r3.u(r0)     // Catch: java.lang.Exception -> L17
            goto L1b
        L17:
            r0 = move-exception
            r3.v(r0)
        L1b:
            return
        L1c:
            java.lang.Object r0 = r3.f8069b
            Zf.v r0 = (Zf.v) r0
            java.lang.Object r3 = r3.f8070c
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.Object r0 = r0.f28391a
            boolean r0 = r0 instanceof Zf.b.C0323b
            if (r0 == 0) goto L44
            r0 = 0
            r1 = r0
        L2c:
            int r2 = r3.size()
            if (r1 >= r2) goto L44
            java.lang.Object r2 = r3.get(r1)
            if (r2 == 0) goto L41
            java.lang.Object r2 = r3.get(r1)
            Zf.q r2 = (Zf.q) r2
            r2.cancel(r0)
        L41:
            int r1 = r1 + 1
            goto L2c
        L44:
            return
    }
}
