package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class r1 extends M0.x implements p506z0.InterfaceC6998s0, M0.o<java.lang.Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0.r1.a f86177b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends M0.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f86178c;

        public a(long r1, long r3) {
                r0 = this;
                r0.<init>(r1)
                r0.f86178c = r3
                return
        }

        @Override // M0.y
        public final void a(M0.y r3) {
                r2 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"
                kotlin.jvm.internal.l.e(r3, r0)
                z0.r1$a r3 = (z0.r1.a) r3
                long r0 = r3.f86178c
                r2.f86178c = r0
                return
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
        public final M0.y c(long r4) {
                r3 = this;
                z0.r1$a r0 = new z0.r1$a
                long r1 = r3.f86178c
                r0.<init>(r4, r1)
                return r0
        }
    }

    @Override // M0.w
    public final M0.y L() {
            r0 = this;
            z0.r1$a r0 = r0.f86177b
            return r0
    }

    @Override // M0.o
    public final p506z0.t1<java.lang.Long> b() {
            r0 = this;
            z0.G1 r0 = p506z0.G1.f85886a
            return r0
    }

    @Override // M0.w
    public final void d(M0.y r1) {
            r0 = this;
            z0.r1$a r1 = (z0.r1.a) r1
            r0.f86177b = r1
            return
    }

    @Override // p506z0.InterfaceC6998s0
    public final long m() {
            r2 = this;
            z0.r1$a r0 = r2.f86177b
            M0.y r2 = M0.n.t(r0, r2)
            z0.r1$a r2 = (z0.r1.a) r2
            long r0 = r2.f86178c
            return r0
    }

    @Override // p506z0.InterfaceC6998s0
    public final void r(long r5) {
            r4 = this;
            z0.r1$a r0 = r4.f86177b
            M0.y r0 = M0.n.h(r0)
            z0.r1$a r0 = (z0.r1.a) r0
            long r1 = r0.f86178c
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L29
            z0.r1$a r1 = r4.f86177b
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            M0.g r3 = M0.n.j()     // Catch: java.lang.Throwable -> L26
            M0.y r0 = M0.n.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L26
            z0.r1$a r0 = (z0.r1.a) r0     // Catch: java.lang.Throwable -> L26
            r0.f86178c = r5     // Catch: java.lang.Throwable -> L26
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L26
            monitor-exit(r2)
            M0.n.n(r3, r4)
            return
        L26:
            r4 = move-exception
            monitor-exit(r2)
            throw r4
        L29:
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            z0.r1$a r0 = r4.f86177b
            M0.y r0 = M0.n.h(r0)
            z0.r1$a r0 = (z0.r1.a) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableLongState(value="
            r1.<init>(r2)
            long r2 = r0.f86178c
            r1.append(r2)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r4 = r4.hashCode()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
    }

    @Override // M0.w
    public final M0.y u(M0.y r3, M0.y r4, M0.y r5) {
            r2 = this;
            r2 = r4
            z0.r1$a r2 = (z0.r1.a) r2
            z0.r1$a r5 = (z0.r1.a) r5
            long r2 = r2.f86178c
            long r0 = r5.f86178c
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto Le
            return r4
        Le:
            r2 = 0
            return r2
    }
}
