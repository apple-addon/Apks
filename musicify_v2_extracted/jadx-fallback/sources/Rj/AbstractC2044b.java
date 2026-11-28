package Rj;

import Rj.d;

/* JADX INFO: renamed from: Rj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2044b<S extends Rj.d<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S[] f18462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rj.A f18465d;

    public AbstractC2044b() {
            r0 = this;
            r0.<init>()
            return
    }

    public final Rj.A b() {
            r5 = this;
            monitor-enter(r5)
            Rj.A r0 = r5.f18465d     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L1e
            Rj.A r0 = new Rj.A     // Catch: java.lang.Throwable -> L1c
            int r1 = r5.f18463b     // Catch: java.lang.Throwable -> L1c
            Pj.a r2 = Pj.a.DROP_OLDEST     // Catch: java.lang.Throwable -> L1c
            r3 = 1
            r4 = 2147483647(0x7fffffff, float:NaN)
            r0.<init>(r3, r4, r2)     // Catch: java.lang.Throwable -> L1c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L1c
            r0.a(r1)     // Catch: java.lang.Throwable -> L1c
            r5.f18465d = r0     // Catch: java.lang.Throwable -> L1c
            goto L1e
        L1c:
            r0 = move-exception
            goto L20
        L1e:
            monitor-exit(r5)
            return r0
        L20:
            monitor-exit(r5)
            throw r0
    }

    public final S e() {
            r4 = this;
            monitor-enter(r4)
            S extends Rj.d<?>[] r0 = r4.f18462a     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto Le
            Rj.d[] r0 = r4.g()     // Catch: java.lang.Throwable -> Lc
            r4.f18462a = r0     // Catch: java.lang.Throwable -> Lc
            goto L26
        Lc:
            r0 = move-exception
            goto L4f
        Le:
            int r1 = r4.f18463b     // Catch: java.lang.Throwable -> Lc
            int r2 = r0.length     // Catch: java.lang.Throwable -> Lc
            if (r1 < r2) goto L26
            int r1 = r0.length     // Catch: java.lang.Throwable -> Lc
            int r1 = r1 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> Lc
            r1 = r0
            Rj.d[] r1 = (Rj.d[]) r1     // Catch: java.lang.Throwable -> Lc
            r4.f18462a = r1     // Catch: java.lang.Throwable -> Lc
            Rj.d[] r0 = (Rj.d[]) r0     // Catch: java.lang.Throwable -> Lc
        L26:
            int r1 = r4.f18464c     // Catch: java.lang.Throwable -> Lc
        L28:
            r2 = r0[r1]     // Catch: java.lang.Throwable -> Lc
            if (r2 != 0) goto L32
            Rj.d r2 = r4.f()     // Catch: java.lang.Throwable -> Lc
            r0[r1] = r2     // Catch: java.lang.Throwable -> Lc
        L32:
            int r1 = r1 + 1
            int r3 = r0.length     // Catch: java.lang.Throwable -> Lc
            if (r1 < r3) goto L38
            r1 = 0
        L38:
            boolean r3 = r2.a(r4)     // Catch: java.lang.Throwable -> Lc
            if (r3 == 0) goto L28
            r4.f18464c = r1     // Catch: java.lang.Throwable -> Lc
            int r0 = r4.f18463b     // Catch: java.lang.Throwable -> Lc
            r1 = 1
            int r0 = r0 + r1
            r4.f18463b = r0     // Catch: java.lang.Throwable -> Lc
            Rj.A r0 = r4.f18465d     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r4)
            if (r0 == 0) goto L4e
            r0.w(r1)
        L4e:
            return r2
        L4f:
            monitor-exit(r4)
            throw r0
    }

    public abstract S f();

    public abstract Rj.d[] g();

    public final void i(S r6) {
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.f18463b     // Catch: java.lang.Throwable -> Lf
            r1 = -1
            int r0 = r0 + r1
            r5.f18463b = r0     // Catch: java.lang.Throwable -> Lf
            Rj.A r2 = r5.f18465d     // Catch: java.lang.Throwable -> Lf
            r3 = 0
            if (r0 != 0) goto L11
            r5.f18464c = r3     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r6 = move-exception
            goto L30
        L11:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"
            kotlin.jvm.internal.l.e(r6, r0)     // Catch: java.lang.Throwable -> Lf
            kotlin.coroutines.Continuation[] r6 = r6.b(r5)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r5)
            int r5 = r6.length
        L1c:
            if (r3 >= r5) goto L2a
            r0 = r6[r3]
            if (r0 == 0) goto L27
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r0.resumeWith(r4)
        L27:
            int r3 = r3 + 1
            goto L1c
        L2a:
            if (r2 == 0) goto L2f
            r2.w(r1)
        L2f:
            return
        L30:
            monitor-exit(r5)
            throw r6
    }
}
