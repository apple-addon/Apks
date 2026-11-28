package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.WorkerWrapper", f = "WorkerWrapper.kt", l = {299}, m = "runWorker")
public final class m0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N5.j0 f13086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13087c;

    public m0(N5.j0 r1, p150gi.c r2) {
            r0 = this;
            r0.f13086b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f13085a = r2
            int r2 = r1.f13087c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f13087c = r2
            N5.j0 r2 = r1.f13086b
            java.lang.Object r1 = N5.j0.a(r2, r1)
            return r1
    }
}
