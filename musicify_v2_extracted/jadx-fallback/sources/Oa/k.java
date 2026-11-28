package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f14909b;

    public /* synthetic */ k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14908a = r2
            r0.f14909b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f14908a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            r0 = 0
            android.os.Process.setThreadPriority(r0)
            java.lang.Object r1 = r1.f14909b
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
            return
        L11:
            java.lang.Object r1 = r1.f14909b
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            Oa.o.a(r1)
            return
    }
}
