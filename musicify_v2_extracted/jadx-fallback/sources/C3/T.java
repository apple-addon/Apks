package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f1690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f1691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1693d;

    public T() {
            r2 = this;
            r2.<init>()
            r0 = 10
            long[] r1 = new long[r0]
            r2.f1690a = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f1691b = r0
            return
    }

    public final synchronized void a(long r5, V r7) {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f1693d     // Catch: java.lang.Throwable -> L31
            if (r0 <= 0) goto L19
            int r1 = r4.f1692c     // Catch: java.lang.Throwable -> L31
            int r1 = r1 + r0
            int r1 = r1 + (-1)
            V[] r0 = r4.f1691b     // Catch: java.lang.Throwable -> L31
            int r0 = r0.length     // Catch: java.lang.Throwable -> L31
            int r1 = r1 % r0
            long[] r0 = r4.f1690a     // Catch: java.lang.Throwable -> L31
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L31
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L19
            r4.b()     // Catch: java.lang.Throwable -> L31
        L19:
            r4.c()     // Catch: java.lang.Throwable -> L31
            int r0 = r4.f1692c     // Catch: java.lang.Throwable -> L31
            int r1 = r4.f1693d     // Catch: java.lang.Throwable -> L31
            int r0 = r0 + r1
            V[] r2 = r4.f1691b     // Catch: java.lang.Throwable -> L31
            int r3 = r2.length     // Catch: java.lang.Throwable -> L31
            int r0 = r0 % r3
            long[] r3 = r4.f1690a     // Catch: java.lang.Throwable -> L31
            r3[r0] = r5     // Catch: java.lang.Throwable -> L31
            r2[r0] = r7     // Catch: java.lang.Throwable -> L31
            int r1 = r1 + 1
            r4.f1693d = r1     // Catch: java.lang.Throwable -> L31
            monitor-exit(r4)
            return
        L31:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
            throw r5
    }

    public final synchronized void b() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f1692c = r0     // Catch: java.lang.Throwable -> Le
            r2.f1693d = r0     // Catch: java.lang.Throwable -> Le
            V[] r0 = r2.f1691b     // Catch: java.lang.Throwable -> Le
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)
            return
        Le:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    public final void c() {
            r6 = this;
            V[] r0 = r6.f1691b
            int r0 = r0.length
            int r1 = r6.f1693d
            if (r1 >= r0) goto L8
            return
        L8:
            int r1 = r0 * 2
            long[] r2 = new long[r1]
            java.lang.Object[] r1 = new java.lang.Object[r1]
            int r3 = r6.f1692c
            int r0 = r0 - r3
            long[] r4 = r6.f1690a
            r5 = 0
            java.lang.System.arraycopy(r4, r3, r2, r5, r0)
            V[] r3 = r6.f1691b
            int r4 = r6.f1692c
            java.lang.System.arraycopy(r3, r4, r1, r5, r0)
            int r3 = r6.f1692c
            if (r3 <= 0) goto L2e
            long[] r4 = r6.f1690a
            java.lang.System.arraycopy(r4, r5, r2, r0, r3)
            V[] r3 = r6.f1691b
            int r4 = r6.f1692c
            java.lang.System.arraycopy(r3, r5, r1, r0, r4)
        L2e:
            r6.f1690a = r2
            r6.f1691b = r1
            r6.f1692c = r5
            return
    }

    public final V d(long r8, boolean r10) {
            r7 = this;
            r0 = 0
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6:
            int r3 = r7.f1693d
            if (r3 <= 0) goto L26
            long[] r3 = r7.f1690a
            int r4 = r7.f1692c
            r3 = r3[r4]
            long r3 = r8 - r3
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L20
            if (r10 != 0) goto L26
            long r5 = -r3
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 < 0) goto L20
            goto L26
        L20:
            java.lang.Object r0 = r7.g()
            r1 = r3
            goto L6
        L26:
            return r0
    }

    public final synchronized V e() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f1693d     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto L7
            r0 = 0
            goto Lb
        L7:
            java.lang.Object r0 = r1.g()     // Catch: java.lang.Throwable -> Ld
        Lb:
            monitor-exit(r1)
            return r0
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    public final synchronized V f(long r2) {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            java.lang.Object r2 = r1.d(r2, r0)     // Catch: java.lang.Throwable -> L8
            monitor-exit(r1)
            return r2
        L8:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r2
    }

    public final V g() {
            r5 = this;
            int r0 = r5.f1693d
            r1 = 1
            if (r0 <= 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            F3.m.y(r0)
            V[] r0 = r5.f1691b
            int r2 = r5.f1692c
            r3 = r0[r2]
            r4 = 0
            r0[r2] = r4
            int r2 = r2 + r1
            int r0 = r0.length
            int r2 = r2 % r0
            r5.f1692c = r2
            int r0 = r5.f1693d
            int r0 = r0 - r1
            r5.f1693d = r0
            return r3
    }

    public final synchronized int h() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f1693d     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }
}
