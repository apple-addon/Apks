package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements Ve.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f24201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.InterfaceC2599b f24202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.F f24203c;

    public q(java.util.concurrent.Executor r1, Ve.InterfaceC2599b r2, Ve.F r3) {
            r0 = this;
            r0.<init>()
            r0.f24201a = r1
            r0.f24202b = r2
            r0.f24203c = r3
            return
    }

    @Override // Ve.B
    public final void a(Ve.k r2) {
            r1 = this;
            Ve.p r0 = new Ve.p
            r0.<init>(r1, r2)
            java.util.concurrent.Executor r1 = r1.f24201a
            r1.execute(r0)
            return
    }
}
