package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q1 extends M0.x implements p506z0.InterfaceC6996r0, M0.o<java.lang.Integer> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0.q1.a f86174b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends M0.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86175c;

        public a(long r1, int r3) {
                r0 = this;
                r0.<init>(r1)
                r0.f86175c = r3
                return
        }

        @Override // M0.y
        public final void a(M0.y r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"
                kotlin.jvm.internal.l.e(r2, r0)
                z0.q1$a r2 = (z0.q1.a) r2
                int r2 = r2.f86175c
                r1.f86175c = r2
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
        public final M0.y c(long r2) {
                r1 = this;
                z0.q1$a r0 = new z0.q1$a
                int r1 = r1.f86175c
                r0.<init>(r2, r1)
                return r0
        }
    }

    @Override // M0.w
    public final M0.y L() {
            r0 = this;
            z0.q1$a r0 = r0.f86174b
            return r0
    }

    @Override // M0.o
    public final p506z0.t1<java.lang.Integer> b() {
            r0 = this;
            z0.G1 r0 = p506z0.G1.f85886a
            return r0
    }

    @Override // M0.w
    public final void d(M0.y r1) {
            r0 = this;
            z0.q1$a r1 = (z0.q1.a) r1
            r0.f86174b = r1
            return
    }

    @Override // p506z0.InterfaceC6996r0
    public final void f(int r5) {
            r4 = this;
            z0.q1$a r0 = r4.f86174b
            M0.y r0 = M0.n.h(r0)
            z0.q1$a r0 = (z0.q1.a) r0
            int r1 = r0.f86175c
            if (r1 == r5) goto L27
            z0.q1$a r1 = r4.f86174b
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            M0.g r3 = M0.n.j()     // Catch: java.lang.Throwable -> L24
            M0.y r0 = M0.n.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L24
            z0.q1$a r0 = (z0.q1.a) r0     // Catch: java.lang.Throwable -> L24
            r0.f86175c = r5     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)
            M0.n.n(r3, r4)
            return
        L24:
            r4 = move-exception
            monitor-exit(r2)
            throw r4
        L27:
            return
    }

    @Override // p506z0.InterfaceC6996r0
    public final int p() {
            r1 = this;
            z0.q1$a r0 = r1.f86174b
            M0.y r1 = M0.n.t(r0, r1)
            z0.q1$a r1 = (z0.q1.a) r1
            int r1 = r1.f86175c
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            z0.q1$a r0 = r3.f86174b
            M0.y r0 = M0.n.h(r0)
            z0.q1$a r0 = (z0.q1.a) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableIntState(value="
            r1.<init>(r2)
            int r0 = r0.f86175c
            r1.append(r0)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r3 = r3.hashCode()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }

    @Override // M0.w
    public final M0.y u(M0.y r1, M0.y r2, M0.y r3) {
            r0 = this;
            r0 = r2
            z0.q1$a r0 = (z0.q1.a) r0
            z0.q1$a r3 = (z0.q1.a) r3
            int r0 = r0.f86175c
            int r1 = r3.f86175c
            if (r0 != r1) goto Lc
            return r2
        Lc:
            r0 = 0
            return r0
    }
}
