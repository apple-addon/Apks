package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3.InterfaceC1001t f6998a;

    public /* synthetic */ T(C3.InterfaceC1001t r1) {
            r0 = this;
            r0.<init>()
            r0.f6998a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            C3.t r0 = r0.f6998a
            r0.post(r1)
            return
    }
}
