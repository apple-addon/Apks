package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U1 implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1377b2 f8286a;

    public /* synthetic */ U1(J4.C1377b2 r1) {
            r0 = this;
            r0.<init>()
            r0.f8286a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            J4.b2 r0 = r0.f8286a
            J4.C1377b2.D(r0, r1)
            return
    }
}
