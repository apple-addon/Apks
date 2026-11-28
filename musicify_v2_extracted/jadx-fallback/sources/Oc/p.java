package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends p103ed.i<Oc.q.a<java.lang.Object>, java.lang.Object> {
    @Override // p103ed.i
    public final void c(Oc.q.a<java.lang.Object> r1, java.lang.Object r2) {
            r0 = this;
            Oc.q$a r1 = (Oc.q.a) r1
            r1.getClass()
            java.util.ArrayDeque r0 = Oc.q.a.f14969d
            monitor-enter(r0)
            r0.offer(r1)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }
}
