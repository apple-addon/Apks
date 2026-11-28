package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3100b;

    public /* synthetic */ V(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3099a = r2
            r0.f3100b = r1
            r0.<init>()
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r2) {
            r1 = this;
            int r0 = r1.f3099a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f3100b
            J4.D r1 = (J4.D) r1
            android.os.Handler r1 = r1.f8025h
            C3.d0.S(r1, r2)
            return
        Lf:
            E1.W r0 = new E1.W
            r0.<init>(r2)
            java.lang.Object r1 = r1.f3100b
            android.view.Choreographer r1 = (android.view.Choreographer) r1
            r1.postFrameCallback(r0)
            return
    }
}
