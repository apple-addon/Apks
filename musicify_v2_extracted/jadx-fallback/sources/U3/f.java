package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21918b;

    public /* synthetic */ f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f21917a = r2
            r0.f21918b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f21917a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f21918b
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            return
        Ld:
            java.lang.Object r1 = r1.f21918b
            U3.n r1 = (U3.n) r1
            r1.o()
            return
    }
}
