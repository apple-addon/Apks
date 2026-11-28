package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class s1<T> extends M0.x implements M0.o<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.t1<T> f86179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0.s1.a<T> f86180c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends M0.y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f86181c;

        public a(long r1, T r3) {
                r0 = this;
                r0.<init>(r1)
                r0.f86181c = r3
                return
        }

        @Override // M0.y
        public final void a(M0.y r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>"
                kotlin.jvm.internal.l.e(r2, r0)
                z0.s1$a r2 = (z0.s1.a) r2
                T r2 = r2.f86181c
                r1.f86181c = r2
                return
        }

        @Override // M0.y
        public final M0.y b() {
                r3 = this;
                z0.s1$a r0 = new z0.s1$a
                M0.g r1 = M0.n.j()
                long r1 = r1.g()
                T r3 = r3.f86181c
                r0.<init>(r1, r3)
                return r0
        }

        @Override // M0.y
        public final M0.y c(long r3) {
                r2 = this;
                z0.s1$a r3 = new z0.s1$a
                M0.g r4 = M0.n.j()
                long r0 = r4.g()
                T r2 = r2.f86181c
                r3.<init>(r0, r2)
                return r3
        }
    }

    public s1(T r4, p506z0.t1<T> r5) {
            r3 = this;
            r3.<init>()
            r3.f86179b = r5
            M0.g r5 = M0.n.j()
            z0.s1$a r0 = new z0.s1$a
            long r1 = r5.g()
            r0.<init>(r1, r4)
            boolean r5 = r5 instanceof M0.C1639a
            if (r5 != 0) goto L1f
            z0.s1$a r5 = new z0.s1$a
            r1 = 1
            long r1 = (long) r1
            r5.<init>(r1, r4)
            r0.f11956b = r5
        L1f:
            r3.f86180c = r0
            return
    }

    @Override // M0.w
    public final M0.y L() {
            r0 = this;
            z0.s1$a<T> r0 = r0.f86180c
            return r0
    }

    @Override // M0.o
    public final p506z0.t1<T> b() {
            r0 = this;
            z0.t1<T> r0 = r0.f86179b
            return r0
    }

    @Override // M0.w
    public final void d(M0.y r1) {
            r0 = this;
            z0.s1$a r1 = (z0.s1.a) r1
            r0.f86180c = r1
            return
    }

    @Override // p506z0.D1
    public final T getValue() {
            r1 = this;
            z0.s1$a<T> r0 = r1.f86180c
            M0.y r1 = M0.n.t(r0, r1)
            z0.s1$a r1 = (z0.s1.a) r1
            T r1 = r1.f86181c
            return r1
    }

    @Override // p506z0.InterfaceC7000t0
    public final void setValue(T r5) {
            r4 = this;
            z0.s1$a<T> r0 = r4.f86180c
            M0.y r0 = M0.n.h(r0)
            z0.s1$a r0 = (z0.s1.a) r0
            z0.t1<T> r1 = r4.f86179b
            T r2 = r0.f86181c
            boolean r1 = r1.a(r2, r5)
            if (r1 != 0) goto L2d
            z0.s1$a<T> r1 = r4.f86180c
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            M0.g r3 = M0.n.j()     // Catch: java.lang.Throwable -> L2a
            M0.y r0 = M0.n.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L2a
            z0.s1$a r0 = (z0.s1.a) r0     // Catch: java.lang.Throwable -> L2a
            r0.f86181c = r5     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            M0.n.n(r3, r4)
            return
        L2a:
            r4 = move-exception
            monitor-exit(r2)
            throw r4
        L2d:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            z0.s1$a<T> r0 = r3.f86180c
            M0.y r0 = M0.n.h(r0)
            z0.s1$a r0 = (z0.s1.a) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableState(value="
            r1.<init>(r2)
            T r0 = r0.f86181c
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
            z0.s1$a r1 = (z0.s1.a) r1
            r1 = r2
            z0.s1$a r1 = (z0.s1.a) r1
            z0.s1$a r3 = (z0.s1.a) r3
            T r1 = r1.f86181c
            T r3 = r3.f86181c
            z0.t1<T> r0 = r0.f86179b
            boolean r0 = r0.a(r1, r3)
            if (r0 == 0) goto L14
            return r2
        L14:
            r0 = 0
            return r0
    }
}
