package p312p1;

/* JADX INFO: renamed from: p1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5678q implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f68009b;

    public /* synthetic */ RunnableC5678q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f68008a = r2
            r0.f68009b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f68008a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f68009b
            com.google.android.material.search.SearchView r1 = (com.google.android.material.search.SearchView) r1
            r1.i()
            return
        Ld:
            java.lang.Object r1 = r1.f68009b
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            return
    }
}
