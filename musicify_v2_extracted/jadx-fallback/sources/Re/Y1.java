package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y1 implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17681a;

    public Y1(Re.I1 r1) {
            r0 = this;
            r0.<init>()
            r0.f17681a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            Re.I1 r0 = r0.f17681a
            Re.O0 r0 = r0.k()
            r0.r(r1)
            return
    }
}
