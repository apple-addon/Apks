package K3;

/* JADX INFO: renamed from: K3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1599b implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10325b;

    public /* synthetic */ RunnableC1599b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f10324a = r2
            r0.f10325b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f10324a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            a5.i r0 = new a5.i
            r0.<init>()
            androidx.profileinstaller.c$a r1 = androidx.profileinstaller.c.f33034a
            r2 = 0
            java.lang.Object r3 = r3.f10325b
            android.content.Context r3 = (android.content.Context) r3
            androidx.profileinstaller.c.b(r3, r0, r1, r2)
            return
        L15:
            java.lang.Object r3 = r3.f10325b
            K3.c r3 = (K3.C1600c) r3
            r3.c()
            return
    }
}
