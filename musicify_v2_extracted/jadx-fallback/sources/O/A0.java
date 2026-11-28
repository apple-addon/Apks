package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f13692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f13693b;

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r2) {
            r1 = this;
            java.lang.Object r2 = r1.f13692a
            Pf.p r2 = (Pf.p) r2
            java.lang.Object r1 = r1.f13693b
            Ve.l r1 = (Ve.l) r1
            java.lang.Object r0 = r2.f15451f
            monitor-enter(r0)
            java.util.HashSet r2 = r2.f15450e     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r1
    }
}
