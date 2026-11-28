package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v<T> extends M0.y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D0.c f11951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11953e;

    public v(long r1, D0.c r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f11951c = r3
            return
    }

    @Override // M0.y
    public final void a(M0.y r3) {
            r2 = this;
            java.lang.Object r0 = M0.r.f11921a
            monitor-enter(r0)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>"
            kotlin.jvm.internal.l.e(r3, r1)     // Catch: java.lang.Throwable -> L20
            r1 = r3
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L20
            D0.c r1 = r1.f11951c     // Catch: java.lang.Throwable -> L20
            r2.f11951c = r1     // Catch: java.lang.Throwable -> L20
            r1 = r3
            M0.v r1 = (M0.v) r1     // Catch: java.lang.Throwable -> L20
            int r1 = r1.f11952d     // Catch: java.lang.Throwable -> L20
            r2.f11952d = r1     // Catch: java.lang.Throwable -> L20
            M0.v r3 = (M0.v) r3     // Catch: java.lang.Throwable -> L20
            int r3 = r3.f11953e     // Catch: java.lang.Throwable -> L20
            r2.f11953e = r3     // Catch: java.lang.Throwable -> L20
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)
            return
        L20:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    @Override // M0.y
    public final M0.y b() {
            r2 = this;
            M0.g r0 = M0.n.j()
            long r0 = r0.g()
            M0.y r2 = r2.c(r0)
            return r2
    }

    @Override // M0.y
    public final M0.y c(long r2) {
            r1 = this;
            M0.v r0 = new M0.v
            D0.c r1 = r1.f11951c
            r0.<init>(r2, r1)
            return r0
    }
}
