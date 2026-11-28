package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p4 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8929b;

    public /* synthetic */ p4(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8928a = r2
            r0.f8929b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            int r0 = r6.f8928a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r6.f8929b
            L3.m r6 = (L3.m) r6
            L3.m$b[] r0 = r6.f11494Y
            int r1 = r0.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            long r4 = r6.f11530x0
            r3.B(r4)
            int r2 = r2 + 1
            goto Ld
        L19:
            r0 = 1
            r6.f11507f0 = r0
            r6.u()
            return
        L20:
            java.lang.Object r6 = r6.f8929b
            J4.q4 r6 = (J4.q4) r6
            r6.c()
            return
    }
}
