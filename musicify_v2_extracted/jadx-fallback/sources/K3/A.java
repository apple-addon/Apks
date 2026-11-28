package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.Handler f10138a;

    public /* synthetic */ A(android.os.Handler r1) {
            r0 = this;
            r0.<init>()
            r0.f10138a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            android.os.Handler r0 = r0.f10138a
            r0.post(r1)
            return
    }
}
