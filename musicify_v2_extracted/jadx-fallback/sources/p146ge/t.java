package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.Object f58814i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p146ge.C4993b f58815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f58817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f58818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f58819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f58820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p146ge.r f58821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p146ge.s f58822h;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p146ge.t.f58814i = r0
            return
    }

    public t(long r1, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f58816b = r1
            r0.f58817c = r3
            r1 = -1
            r0.f58819e = r1
            r1 = 0
            r0.f58820f = r1
            com.google.android.gms.internal.cast.s0 r1 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r0.f58818d = r1
            ge.b r1 = new ge.b
            java.lang.String r2 = "RequestTracker"
            r1.<init>(r2, r3)
            r0.f58815a = r1
            return
    }

    public final void a(long r10, p146ge.r r12) {
            r9 = this;
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Object r8 = p146ge.t.f58814i
            monitor-enter(r8)
            ge.r r0 = r9.f58821g     // Catch: java.lang.Throwable -> L3b
            long r2 = r9.f58819e     // Catch: java.lang.Throwable -> L3b
            long r4 = r9.f58820f     // Catch: java.lang.Throwable -> L3b
            r9.f58819e = r10     // Catch: java.lang.Throwable -> L3b
            r9.f58821g = r12     // Catch: java.lang.Throwable -> L3b
            r9.f58820f = r6     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L1b
            java.lang.String r1 = r9.f58817c
            r0.b(r1, r2, r4, r6)
        L1b:
            monitor-enter(r8)
            ge.s r10 = r9.f58822h     // Catch: java.lang.Throwable -> L26
            if (r10 == 0) goto L29
            com.google.android.gms.internal.cast.s0 r11 = r9.f58818d     // Catch: java.lang.Throwable -> L26
            r11.removeCallbacks(r10)     // Catch: java.lang.Throwable -> L26
            goto L29
        L26:
            r0 = move-exception
            r9 = r0
            goto L39
        L29:
            ge.s r10 = new ge.s     // Catch: java.lang.Throwable -> L26
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L26
            r9.f58822h = r10     // Catch: java.lang.Throwable -> L26
            com.google.android.gms.internal.cast.s0 r11 = r9.f58818d     // Catch: java.lang.Throwable -> L26
            long r0 = r9.f58816b     // Catch: java.lang.Throwable -> L26
            r11.postDelayed(r10, r0)     // Catch: java.lang.Throwable -> L26
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L26
            return
        L39:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L26
            throw r9
        L3b:
            r0 = move-exception
            r9 = r0
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3b
            throw r9
    }

    public final boolean b() {
            r5 = this;
            java.lang.Object r0 = p146ge.t.f58814i
            monitor-enter(r0)
            long r1 = r5.f58819e     // Catch: java.lang.Throwable -> L10
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Ld
            r5 = 1
            goto Le
        Ld:
            r5 = 0
        Le:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r5
        L10:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r5
    }

    public final boolean c(long r6) {
            r5 = this;
            java.lang.Object r0 = p146ge.t.f58814i
            monitor-enter(r0)
            long r1 = r5.f58819e     // Catch: java.lang.Throwable -> L13
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r3 = 0
            if (r5 == 0) goto L11
            int r5 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r5 != 0) goto L11
            r3 = 1
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return r3
        L13:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r5
    }

    public final void d(long r4, int r6, G.b r7) {
            r3 = this;
            java.lang.String r0 = "request "
            java.lang.Object r1 = p146ge.t.f58814i
            monitor-enter(r1)
            boolean r2 = r3.c(r4)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L25
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L23
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L23
            r2.append(r4)     // Catch: java.lang.Throwable -> L23
            java.lang.String r4 = " completed"
            r2.append(r4)     // Catch: java.lang.Throwable -> L23
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L23
            r3.f(r6, r7, r4)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            r3 = move-exception
            goto L27
        L25:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            return
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r3
    }

    public final boolean e(int r6) {
            r5 = this;
            java.lang.String r0 = "clearing request "
            java.lang.Object r1 = p146ge.t.f58814i
            monitor-enter(r1)
            boolean r2 = r5.b()     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L24
            java.util.Locale r2 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L22
            long r2 = r5.f58819e     // Catch: java.lang.Throwable -> L22
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L22
            r4.append(r2)     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L22
            r2 = 0
            r5.f(r6, r2, r0)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            r5 = 1
            return r5
        L22:
            r5 = move-exception
            goto L27
        L24:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            r5 = 0
            return r5
        L27:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            throw r5
    }

    public final void f(int r12, G.b r13, java.lang.String r14) {
            r11 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            ge.b r1 = r11.f58815a
            r1.a(r14, r0)
            java.lang.Object r14 = p146ge.t.f58814i
            monitor-enter(r14)
            ge.r r0 = r11.f58821g     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L27
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L24
            ge.r r1 = r11.f58821g     // Catch: java.lang.Throwable -> L24
            p283ne.C5538m.h(r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = r11.f58817c     // Catch: java.lang.Throwable -> L24
            long r3 = r11.f58819e     // Catch: java.lang.Throwable -> L24
            long r7 = r11.f58820f     // Catch: java.lang.Throwable -> L24
            r5 = r12
            r6 = r13
            r1.a(r2, r3, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            r11 = r0
            goto L44
        L27:
            r12 = -1
            r11.f58819e = r12     // Catch: java.lang.Throwable -> L24
            r12 = 0
            r11.f58821g = r12     // Catch: java.lang.Throwable -> L24
            monitor-enter(r14)     // Catch: java.lang.Throwable -> L24
            ge.s r13 = r11.f58822h     // Catch: java.lang.Throwable -> L35
            if (r13 != 0) goto L38
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L35
            goto L40
        L35:
            r0 = move-exception
            r11 = r0
            goto L42
        L38:
            com.google.android.gms.internal.cast.s0 r0 = r11.f58818d     // Catch: java.lang.Throwable -> L35
            r0.removeCallbacks(r13)     // Catch: java.lang.Throwable -> L35
            r11.f58822h = r12     // Catch: java.lang.Throwable -> L35
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L35
        L40:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L24
            return
        L42:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L35
            throw r11     // Catch: java.lang.Throwable -> L24
        L44:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L24
            throw r11
    }
}
