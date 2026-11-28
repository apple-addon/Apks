package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class p1 extends M0.x implements p506z0.InterfaceC6995q0, M0.o<java.lang.Float> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0.p1.a f86119b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends M0.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f86120c;

        public a(long r1, float r3) {
                r0 = this;
                r0.<init>(r1)
                r0.f86120c = r3
                return
        }

        @Override // M0.y
        public final void a(M0.y r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"
                kotlin.jvm.internal.l.e(r2, r0)
                z0.p1$a r2 = (z0.p1.a) r2
                float r2 = r2.f86120c
                r1.f86120c = r2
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
                z0.p1$a r0 = new z0.p1$a
                float r1 = r1.f86120c
                r0.<init>(r2, r1)
                return r0
        }
    }

    @Override // M0.w
    public final M0.y L() {
            r0 = this;
            z0.p1$a r0 = r0.f86119b
            return r0
    }

    @Override // p506z0.InterfaceC6995q0, p506z0.W
    public final float a() {
            r1 = this;
            z0.p1$a r0 = r1.f86119b
            M0.y r1 = M0.n.t(r0, r1)
            z0.p1$a r1 = (z0.p1.a) r1
            float r1 = r1.f86120c
            return r1
    }

    @Override // M0.o
    public final p506z0.t1<java.lang.Float> b() {
            r0 = this;
            z0.G1 r0 = p506z0.G1.f85886a
            return r0
    }

    @Override // M0.w
    public final void d(M0.y r1) {
            r0 = this;
            z0.p1$a r1 = (z0.p1.a) r1
            r0.f86119b = r1
            return
    }

    @Override // p506z0.InterfaceC6995q0
    public final void o(float r5) {
            r4 = this;
            z0.p1$a r0 = r4.f86119b
            M0.y r0 = M0.n.h(r0)
            z0.p1$a r0 = (z0.p1.a) r0
            float r1 = r0.f86120c
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto Lf
            return
        Lf:
            z0.p1$a r1 = r4.f86119b
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            M0.g r3 = M0.n.j()     // Catch: java.lang.Throwable -> L27
            M0.y r0 = M0.n.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L27
            z0.p1$a r0 = (z0.p1.a) r0     // Catch: java.lang.Throwable -> L27
            r0.f86120c = r5     // Catch: java.lang.Throwable -> L27
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L27
            monitor-exit(r2)
            M0.n.n(r3, r4)
            return
        L27:
            r4 = move-exception
            monitor-exit(r2)
            throw r4
    }

    public final java.lang.String toString() {
            r3 = this;
            z0.p1$a r0 = r3.f86119b
            M0.y r0 = M0.n.h(r0)
            z0.p1$a r0 = (z0.p1.a) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableFloatState(value="
            r1.<init>(r2)
            float r0 = r0.f86120c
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
            z0.p1$a r0 = (z0.p1.a) r0
            z0.p1$a r3 = (z0.p1.a) r3
            float r0 = r0.f86120c
            float r1 = r3.f86120c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Le
            return r2
        Le:
            r0 = 0
            return r0
    }
}
