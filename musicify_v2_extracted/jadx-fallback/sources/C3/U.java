package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.ThreadLocal<java.lang.Long> f1697d;

    public U(long r2) {
            r1 = this;
            r1.<init>()
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r1.f1697d = r0
            r1.f(r2)
            return
    }

    public final synchronized long a(long r5) {
            r4 = this;
            monitor-enter(r4)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            monitor-exit(r4)
            return r0
        Lc:
            boolean r0 = r4.e()     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L35
            long r0 = r4.f1694a     // Catch: java.lang.Throwable -> L2d
            r2 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L2f
            java.lang.ThreadLocal<java.lang.Long> r0 = r4.f1697d     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L2d
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L2d
            r0.getClass()     // Catch: java.lang.Throwable -> L2d
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2d:
            r5 = move-exception
            goto L3c
        L2f:
            long r0 = r0 - r5
            r4.f1695b = r0     // Catch: java.lang.Throwable -> L2d
            r4.notifyAll()     // Catch: java.lang.Throwable -> L2d
        L35:
            r4.f1696c = r5     // Catch: java.lang.Throwable -> L2d
            long r0 = r4.f1695b     // Catch: java.lang.Throwable -> L2d
            long r5 = r5 + r0
            monitor-exit(r4)
            return r5
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r5
    }

    public final synchronized long b(long r11) {
            r10 = this;
            monitor-enter(r10)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            monitor-exit(r10)
            return r0
        Lc:
            long r3 = r10.f1696c     // Catch: java.lang.Throwable -> L49
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L47
            int r0 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L49
            java.math.RoundingMode r9 = java.math.RoundingMode.DOWN     // Catch: java.lang.Throwable -> L49
            r5 = 90000(0x15f90, double:4.4466E-319)
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = C3.d0.V(r3, r5, r7, r9)     // Catch: java.lang.Throwable -> L49
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            long r2 = r2 + r0
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            long r2 = r2 / r4
            r6 = 1
            long r6 = r2 - r6
            long r6 = r6 * r4
            long r6 = r6 + r11
            long r2 = r2 * r4
            long r2 = r2 + r11
            long r11 = r6 - r0
            long r11 = java.lang.Math.abs(r11)     // Catch: java.lang.Throwable -> L49
            long r0 = r2 - r0
            long r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L49
            int r11 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r11 >= 0) goto L46
            r11 = r6
            goto L47
        L46:
            r11 = r2
        L47:
            r0 = r11
            goto L4c
        L49:
            r0 = move-exception
            r11 = r0
            goto L60
        L4c:
            int r11 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L49
            java.math.RoundingMode r6 = java.math.RoundingMode.DOWN     // Catch: java.lang.Throwable -> L49
            r2 = 1000000(0xf4240, double:4.940656E-318)
            r4 = 90000(0x15f90, double:4.4466E-319)
            long r11 = C3.d0.V(r0, r2, r4, r6)     // Catch: java.lang.Throwable -> L49
            long r11 = r10.a(r11)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r10)
            return r11
        L60:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L49
            throw r11
    }

    public final synchronized long c(long r11) {
            r10 = this;
            monitor-enter(r10)
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 != 0) goto Lc
            monitor-exit(r10)
            return r0
        Lc:
            long r3 = r10.f1696c     // Catch: java.lang.Throwable -> L38
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L36
            int r0 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L38
            java.math.RoundingMode r9 = java.math.RoundingMode.DOWN     // Catch: java.lang.Throwable -> L38
            r5 = 90000(0x15f90, double:4.4466E-319)
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = C3.d0.V(r3, r5, r7, r9)     // Catch: java.lang.Throwable -> L38
            r2 = 8589934592(0x200000000, double:4.243991582E-314)
            long r4 = r0 / r2
            long r6 = r4 * r2
            long r6 = r6 + r11
            r8 = 1
            long r4 = r4 + r8
            long r4 = r4 * r2
            long r4 = r4 + r11
            int r11 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r11 < 0) goto L35
            r11 = r6
            goto L36
        L35:
            r11 = r4
        L36:
            r0 = r11
            goto L3b
        L38:
            r0 = move-exception
            r11 = r0
            goto L4f
        L3b:
            int r11 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L38
            java.math.RoundingMode r6 = java.math.RoundingMode.DOWN     // Catch: java.lang.Throwable -> L38
            r2 = 1000000(0xf4240, double:4.940656E-318)
            r4 = 90000(0x15f90, double:4.4466E-319)
            long r11 = C3.d0.V(r0, r2, r4, r6)     // Catch: java.lang.Throwable -> L38
            long r11 = r10.a(r11)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r10)
            return r11
        L4f:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L38
            throw r11
    }

    public final synchronized long d() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f1694a     // Catch: java.lang.Throwable -> L1c
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L15
            r2 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L1a
        L15:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L1a:
            monitor-exit(r4)
            return r0
        L1c:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            throw r0
    }

    public final synchronized boolean e() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f1695b     // Catch: java.lang.Throwable -> L11
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            monitor-exit(r4)
            return r0
        L11:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r0
    }

    public final synchronized void f(long r3) {
            r2 = this;
            monitor-enter(r2)
            r2.f1694a = r3     // Catch: java.lang.Throwable -> L1b
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 != 0) goto L14
            r3 = 0
            goto L15
        L14:
            r3 = r0
        L15:
            r2.f1695b = r3     // Catch: java.lang.Throwable -> L1b
            r2.f1696c = r0     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r2)
            return
        L1b:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }

    public final synchronized void g(long r5, boolean r7) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f1694a     // Catch: java.lang.Throwable -> L26
            r2 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            F3.m.y(r0)     // Catch: java.lang.Throwable -> L26
            boolean r0 = r4.e()     // Catch: java.lang.Throwable -> L26
            if (r0 == 0) goto L1a
            monitor-exit(r4)
            return
        L1a:
            if (r7 == 0) goto L28
            java.lang.ThreadLocal<java.lang.Long> r7 = r4.f1697d     // Catch: java.lang.Throwable -> L26
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L26
            r7.set(r5)     // Catch: java.lang.Throwable -> L26
            goto L32
        L26:
            r5 = move-exception
            goto L34
        L28:
            boolean r5 = r4.e()     // Catch: java.lang.Throwable -> L26
            if (r5 != 0) goto L32
            r4.wait()     // Catch: java.lang.Throwable -> L26
            goto L28
        L32:
            monitor-exit(r4)
            return
        L34:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L26
            throw r5
    }
}
