package J4;

/* JADX INFO: renamed from: J4.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1392e2 implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1442o2 f8528a;

    public /* synthetic */ ExecutorC1392e2(J4.C1442o2 r1) {
            r0 = this;
            r0.<init>()
            r0.f8528a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            J4.o2 r0 = r0.f8528a
            android.os.Handler r0 = r0.f8883d
            C3.d0.S(r0, r1)
            return
    }
}
