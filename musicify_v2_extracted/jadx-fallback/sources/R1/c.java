package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16368b;

    public /* synthetic */ c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16367a = r2
            r0.f16368b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            int r0 = r8.f16367a
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue
            r7.<init>()
            r3 = 1
            r4 = 0
            r2 = 0
            r1.<init>(r2, r3, r4, r6, r7)
            K3.b r0 = new K3.b
            java.lang.Object r8 = r8.f16368b
            android.content.Context r8 = (android.content.Context) r8
            r2 = 1
            r0.<init>(r8, r2)
            r1.execute(r0)
            return
        L23:
            java.lang.Object r8 = r8.f16368b
            R1.b$q r8 = (R1.b.q) r8
            r8.invoke()
            return
    }
}
