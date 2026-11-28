package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements java.io.Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.logging.Logger f74633f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.B f74634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.C6716f f74635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qk.d.b f74638e;

    static {
            java.lang.Class<qk.e> r0 = qk.e.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            qk.s.f74633f = r0
            return
    }

    public s(wk.B r2) {
            r1 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f74634a = r2
            wk.f r2 = new wk.f
            r2.<init>()
            r1.f74635b = r2
            r0 = 16384(0x4000, float:2.2959E-41)
            r1.f74636c = r0
            qk.d$b r0 = new qk.d$b
            r0.<init>(r2)
            r1.f74638e = r0
            return
    }

    public final synchronized void a(qk.v r6) throws java.io.IOException {
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "peerSettings"
            kotlin.jvm.internal.l.g(r6, r0)     // Catch: java.lang.Throwable -> L6b
            boolean r0 = r5.f74637d     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L78
            int r0 = r5.f74636c     // Catch: java.lang.Throwable -> L6b
            int r1 = r6.f74646a     // Catch: java.lang.Throwable -> L6b
            r2 = r1 & 32
            if (r2 == 0) goto L17
            int[] r0 = r6.f74647b     // Catch: java.lang.Throwable -> L6b
            r2 = 5
            r0 = r0[r2]     // Catch: java.lang.Throwable -> L6b
        L17:
            r5.f74636c = r0     // Catch: java.lang.Throwable -> L6b
            r0 = r1 & 2
            r2 = -1
            r3 = 1
            if (r0 == 0) goto L24
            int[] r0 = r6.f74647b     // Catch: java.lang.Throwable -> L6b
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L6b
            goto L25
        L24:
            r0 = r2
        L25:
            r4 = 0
            if (r0 == r2) goto L6d
            qk.d$b r0 = r5.f74638e     // Catch: java.lang.Throwable -> L6b
            r1 = r1 & 2
            if (r1 == 0) goto L32
            int[] r6 = r6.f74647b     // Catch: java.lang.Throwable -> L6b
            r2 = r6[r3]     // Catch: java.lang.Throwable -> L6b
        L32:
            r0.getClass()     // Catch: java.lang.Throwable -> L6b
            r6 = 16384(0x4000, float:2.2959E-41)
            int r6 = java.lang.Math.min(r2, r6)     // Catch: java.lang.Throwable -> L6b
            int r1 = r0.f74518d     // Catch: java.lang.Throwable -> L6b
            if (r1 != r6) goto L40
            goto L6d
        L40:
            if (r6 >= r1) goto L4a
            int r1 = r0.f74516b     // Catch: java.lang.Throwable -> L6b
            int r1 = java.lang.Math.min(r1, r6)     // Catch: java.lang.Throwable -> L6b
            r0.f74516b = r1     // Catch: java.lang.Throwable -> L6b
        L4a:
            r0.f74517c = r3     // Catch: java.lang.Throwable -> L6b
            r0.f74518d = r6     // Catch: java.lang.Throwable -> L6b
            int r1 = r0.f74522h     // Catch: java.lang.Throwable -> L6b
            if (r6 >= r1) goto L6d
            if (r6 != 0) goto L66
            qk.c[] r6 = r0.f74519e     // Catch: java.lang.Throwable -> L6b
            int r1 = r6.length     // Catch: java.lang.Throwable -> L6b
            r2 = 0
            p242la.C5335f0.v(r6, r2, r4, r1)     // Catch: java.lang.Throwable -> L6b
            qk.c[] r6 = r0.f74519e     // Catch: java.lang.Throwable -> L6b
            int r6 = r6.length     // Catch: java.lang.Throwable -> L6b
            int r6 = r6 - r3
            r0.f74520f = r6     // Catch: java.lang.Throwable -> L6b
            r0.f74521g = r4     // Catch: java.lang.Throwable -> L6b
            r0.f74522h = r4     // Catch: java.lang.Throwable -> L6b
            goto L6d
        L66:
            int r1 = r1 - r6
            r0.a(r1)     // Catch: java.lang.Throwable -> L6b
            goto L6d
        L6b:
            r6 = move-exception
            goto L80
        L6d:
            r6 = 4
            r5.c(r4, r4, r6, r3)     // Catch: java.lang.Throwable -> L6b
            wk.B r6 = r5.f74634a     // Catch: java.lang.Throwable -> L6b
            r6.flush()     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r5)
            return
        L78:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = "closed"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L6b
            throw r6     // Catch: java.lang.Throwable -> L6b
        L80:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6b
            throw r6
    }

    public final synchronized void b(boolean r2, int r3, wk.C6716f r4, int r5) throws java.io.IOException {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f74637d     // Catch: java.lang.Throwable -> L1e
            if (r0 != 0) goto L16
            r0 = 0
            r1.c(r3, r5, r0, r2)     // Catch: java.lang.Throwable -> L1e
            if (r5 <= 0) goto L14
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L1e
            long r2 = (long) r5     // Catch: java.lang.Throwable -> L1e
            wk.B r5 = r1.f74634a     // Catch: java.lang.Throwable -> L1e
            r5.a0(r4, r2)     // Catch: java.lang.Throwable -> L1e
        L14:
            monitor-exit(r1)
            return
        L16:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L1e
            java.lang.String r3 = "closed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1e
            throw r2     // Catch: java.lang.Throwable -> L1e
        L1e:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r2
    }

    public final void c(int r3, int r4, int r5, int r6) throws java.io.IOException {
            r2 = this;
            java.util.logging.Level r0 = java.util.logging.Level.FINE
            java.util.logging.Logger r1 = qk.s.f74633f
            boolean r0 = r1.isLoggable(r0)
            if (r0 == 0) goto L17
            qk.e r0 = qk.e.f74523a
            r0.getClass()
            r0 = 0
            java.lang.String r0 = qk.e.a(r0, r3, r4, r5, r6)
            r1.fine(r0)
        L17:
            int r0 = r2.f74636c
            if (r4 > r0) goto L5e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r3
            if (r0 != 0) goto L4e
            byte[] r0 = kk.b.f62957a
            wk.B r2 = r2.f74634a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r4 >>> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.k0(r0)
            int r0 = r4 >>> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2.k0(r0)
            r4 = r4 & 255(0xff, float:3.57E-43)
            r2.k0(r4)
            r4 = r5 & 255(0xff, float:3.57E-43)
            r2.k0(r4)
            r4 = r6 & 255(0xff, float:3.57E-43)
            r2.k0(r4)
            r4 = 2147483647(0x7fffffff, float:NaN)
            r3 = r3 & r4
            r2.b(r3)
            return
        L4e:
            java.lang.String r2 = "reserved bit set: "
            java.lang.String r2 = F9.c.a(r3, r2)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L5e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "FRAME_SIZE_ERROR length > "
            r3.<init>(r5)
            int r2 = r2.f74636c
            r3.append(r2)
            java.lang.String r2 = ": "
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws java.io.IOException {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.f74637d = r0     // Catch: java.lang.Throwable -> Lb
            wk.B r0 = r1.f74634a     // Catch: java.lang.Throwable -> Lb
            r0.close()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return
        Lb:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    public final synchronized void flush() throws java.io.IOException {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f74637d     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto Le
            wk.B r0 = r2.f74634a     // Catch: java.lang.Throwable -> Lc
            r0.flush()     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        Lc:
            r0 = move-exception
            goto L16
        Le:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Lc
            java.lang.String r1 = "closed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0     // Catch: java.lang.Throwable -> Lc
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    public final synchronized void h(int r4, qk.b r5, byte[] r6) throws java.io.IOException {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r5, r0)     // Catch: java.lang.Throwable -> L37
            boolean r0 = r3.f74637d     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L41
            int r0 = r5.a()     // Catch: java.lang.Throwable -> L37
            r1 = -1
            if (r0 == r1) goto L39
            int r0 = r6.length     // Catch: java.lang.Throwable -> L37
            int r0 = r0 + 8
            r1 = 7
            r2 = 0
            r3.c(r2, r0, r1, r2)     // Catch: java.lang.Throwable -> L37
            wk.B r0 = r3.f74634a     // Catch: java.lang.Throwable -> L37
            r0.b(r4)     // Catch: java.lang.Throwable -> L37
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L37
            int r5 = r5.a()     // Catch: java.lang.Throwable -> L37
            r4.b(r5)     // Catch: java.lang.Throwable -> L37
            int r4 = r6.length     // Catch: java.lang.Throwable -> L37
            if (r4 != 0) goto L2b
            goto L30
        L2b:
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L37
            r4.W(r6)     // Catch: java.lang.Throwable -> L37
        L30:
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L37
            r4.flush()     // Catch: java.lang.Throwable -> L37
            monitor-exit(r3)
            return
        L37:
            r4 = move-exception
            goto L49
        L39:
            java.lang.String r4 = "errorCode.httpCode == -1"
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L37
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L37
            throw r5     // Catch: java.lang.Throwable -> L37
        L41:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L37
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L37
            throw r4     // Catch: java.lang.Throwable -> L37
        L49:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L37
            throw r4
    }

    public final synchronized void i(boolean r9, int r10, java.util.ArrayList r11) throws java.io.IOException {
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.f74637d     // Catch: java.lang.Throwable -> L56
            if (r0 != 0) goto L58
            qk.d$b r0 = r8.f74638e     // Catch: java.lang.Throwable -> L56
            r0.d(r11)     // Catch: java.lang.Throwable -> L56
            wk.f r11 = r8.f74635b     // Catch: java.lang.Throwable -> L56
            long r0 = r11.f82414b     // Catch: java.lang.Throwable -> L56
            int r11 = r8.f74636c     // Catch: java.lang.Throwable -> L56
            long r2 = (long) r11     // Catch: java.lang.Throwable -> L56
            long r2 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> L56
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r4 = 0
            r5 = 4
            if (r11 != 0) goto L1d
            r6 = r5
            goto L1e
        L1d:
            r6 = r4
        L1e:
            if (r9 == 0) goto L22
            r6 = r6 | 1
        L22:
            int r9 = (int) r2     // Catch: java.lang.Throwable -> L56
            r7 = 1
            r8.c(r10, r9, r7, r6)     // Catch: java.lang.Throwable -> L56
            wk.B r9 = r8.f74634a     // Catch: java.lang.Throwable -> L56
            wk.f r6 = r8.f74635b     // Catch: java.lang.Throwable -> L56
            r9.a0(r6, r2)     // Catch: java.lang.Throwable -> L56
            if (r11 <= 0) goto L54
            long r0 = r0 - r2
        L31:
            r2 = 0
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 <= 0) goto L54
            int r9 = r8.f74636c     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r9     // Catch: java.lang.Throwable -> L56
            long r6 = java.lang.Math.min(r6, r0)     // Catch: java.lang.Throwable -> L56
            long r0 = r0 - r6
            int r9 = (int) r6     // Catch: java.lang.Throwable -> L56
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 != 0) goto L46
            r11 = r5
            goto L47
        L46:
            r11 = r4
        L47:
            r2 = 9
            r8.c(r10, r9, r2, r11)     // Catch: java.lang.Throwable -> L56
            wk.B r9 = r8.f74634a     // Catch: java.lang.Throwable -> L56
            wk.f r11 = r8.f74635b     // Catch: java.lang.Throwable -> L56
            r9.a0(r11, r6)     // Catch: java.lang.Throwable -> L56
            goto L31
        L54:
            monitor-exit(r8)
            return
        L56:
            r9 = move-exception
            goto L60
        L58:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L56
            java.lang.String r10 = "closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L60:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            throw r9
    }

    public final synchronized void j(int r4, int r5, boolean r6) throws java.io.IOException {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f74637d     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1f
            r0 = 8
            r1 = 6
            r2 = 0
            r3.c(r2, r0, r1, r6)     // Catch: java.lang.Throwable -> L1d
            wk.B r6 = r3.f74634a     // Catch: java.lang.Throwable -> L1d
            r6.b(r4)     // Catch: java.lang.Throwable -> L1d
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L1d
            r4.b(r5)     // Catch: java.lang.Throwable -> L1d
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L1d
            r4.flush()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)
            return
        L1d:
            r4 = move-exception
            goto L27
        L1f:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L1d
            throw r4     // Catch: java.lang.Throwable -> L1d
        L27:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r4
    }

    public final synchronized void k(int r4, qk.b r5) throws java.io.IOException {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r5, r0)     // Catch: java.lang.Throwable -> L27
            boolean r0 = r3.f74637d     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L31
            int r0 = r5.a()     // Catch: java.lang.Throwable -> L27
            r1 = -1
            if (r0 == r1) goto L29
            r0 = 0
            r1 = 4
            r2 = 3
            r3.c(r4, r1, r2, r0)     // Catch: java.lang.Throwable -> L27
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L27
            int r5 = r5.a()     // Catch: java.lang.Throwable -> L27
            r4.b(r5)     // Catch: java.lang.Throwable -> L27
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L27
            r4.flush()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r3)
            return
        L27:
            r4 = move-exception
            goto L39
        L29:
            java.lang.String r4 = "Failed requirement."
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L27
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L27
            throw r5     // Catch: java.lang.Throwable -> L27
        L31:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L27
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L27
            throw r4     // Catch: java.lang.Throwable -> L27
        L39:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L27
            throw r4
    }

    public final synchronized void l(int r4, long r5) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: "
            monitor-enter(r3)
            boolean r1 = r3.f74637d     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L40
            r1 = 0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 == 0) goto L2a
            r1 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 > 0) goto L2a
            r0 = 0
            r1 = 4
            r2 = 8
            r3.c(r4, r1, r2, r0)     // Catch: java.lang.Throwable -> L28
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L28
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L28
            r4.b(r5)     // Catch: java.lang.Throwable -> L28
            wk.B r4 = r3.f74634a     // Catch: java.lang.Throwable -> L28
            r4.flush()     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)
            return
        L28:
            r4 = move-exception
            goto L48
        L2a:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L28
            r4.append(r5)     // Catch: java.lang.Throwable -> L28
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L28
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L28
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L28
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L28
            throw r5     // Catch: java.lang.Throwable -> L28
        L40:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L28
            java.lang.String r5 = "closed"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L28
            throw r4     // Catch: java.lang.Throwable -> L28
        L48:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
    }
}
