package O5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements N5.r, Q5.g, N5.InterfaceC1651b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final O5.d f14757H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f14759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O5.b f14760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Object f14762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N5.C1671w f14763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N5.C1665p f14764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N5.X f14765h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.work.a f14766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.HashMap f14767k;
    public java.lang.Boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Q5.i f14768x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final V5.b f14769y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14771b;

        public a(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f14770a = r1
                r0.f14771b = r2
                return
        }
    }

    static {
            java.lang.String r0 = "GreedyScheduler"
            M5.r.b(r0)
            return
    }

    public c(android.content.Context r3, androidx.work.a r4, S5.p r5, N5.C1665p r6, N5.X r7, V5.b r8) {
            r2 = this;
            r2.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f14759b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f14762e = r0
            E6.a r0 = new E6.a
            r0.<init>()
            N5.w r1 = new N5.w
            r1.<init>(r0)
            r2.f14763f = r1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f14767k = r0
            r2.f14758a = r3
            J4.n r3 = r4.f34056g
            O5.b r0 = new O5.b
            C4.f r1 = r4.f34053d
            r0.<init>(r2, r3, r1)
            r2.f14760c = r0
            O5.d r0 = new O5.d
            r0.<init>(r3, r7)
            r2.f14757H = r0
            r2.f14769y = r8
            Q5.i r3 = new Q5.i
            r3.<init>(r5)
            r2.f14768x = r3
            r2.f14766j = r4
            r2.f14764g = r6
            r2.f14765h = r7
            return
    }

    @Override // N5.r
    public final void a(java.lang.String r4) {
            r3 = this;
            java.lang.Boolean r0 = r3.l
            if (r0 != 0) goto L12
            android.content.Context r0 = r3.f14758a
            androidx.work.a r1 = r3.f14766j
            boolean r0 = androidx.work.impl.utils.l.a(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.l = r0
        L12:
            java.lang.Boolean r0 = r3.l
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L22
            M5.r r3 = M5.r.a()
            r3.getClass()
            return
        L22:
            boolean r0 = r3.f14761d
            if (r0 != 0) goto L2e
            N5.p r0 = r3.f14764g
            r0.a(r3)
            r0 = 1
            r3.f14761d = r0
        L2e:
            M5.r r0 = M5.r.a()
            r0.getClass()
            O5.b r0 = r3.f14760c
            if (r0 == 0) goto L48
            java.util.HashMap r1 = r0.f14756d
            java.lang.Object r1 = r1.remove(r4)
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            if (r1 == 0) goto L48
            J4.n r0 = r0.f14754b
            r0.a(r1)
        L48:
            N5.w r0 = r3.f14763f
            r0.getClass()
            java.lang.String r1 = "workSpecId"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.Object r1 = r0.f13123b
            monitor-enter(r1)
            java.lang.Object r0 = r0.f13122a     // Catch: java.lang.Throwable -> L7c
            E6.a r0 = (E6.a) r0     // Catch: java.lang.Throwable -> L7c
            java.util.List r4 = r0.b(r4)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r1)
            java.util.Iterator r4 = r4.iterator()
        L62:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r4.next()
            N5.v r0 = (N5.C1670v) r0
            O5.d r1 = r3.f14757H
            r1.a(r0)
            r1 = -512(0xfffffffffffffe00, float:NaN)
            N5.X r2 = r3.f14765h
            r2.b(r0, r1)
            goto L62
        L7b:
            return
        L7c:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
    }

    @Override // N5.r
    public final void b(U5.z... r14) {
            r13 = this;
            java.lang.Boolean r0 = r13.l
            if (r0 != 0) goto L12
            android.content.Context r0 = r13.f14758a
            androidx.work.a r1 = r13.f14766j
            boolean r0 = androidx.work.impl.utils.l.a(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r13.l = r0
        L12:
            java.lang.Boolean r0 = r13.l
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L22
            M5.r r13 = M5.r.a()
            r13.getClass()
            return
        L22:
            boolean r0 = r13.f14761d
            if (r0 != 0) goto L2e
            N5.p r0 = r13.f14764g
            r0.a(r13)
            r0 = 1
            r13.f14761d = r0
        L2e:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            int r2 = r14.length
            r3 = 0
            r4 = r3
        L3b:
            if (r4 >= r2) goto L13d
            r5 = r14[r4]
            U5.r r6 = Gj.f.j(r5)
            N5.w r7 = r13.f14763f
            boolean r6 = r7.a(r6)
            if (r6 == 0) goto L4d
            goto L137
        L4d:
            java.lang.Object r6 = r13.f14762e
            monitor-enter(r6)
            U5.r r7 = Gj.f.j(r5)     // Catch: java.lang.Throwable -> L76
            java.util.HashMap r8 = r13.f14767k     // Catch: java.lang.Throwable -> L76
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> L76
            O5.c$a r8 = (O5.c.a) r8     // Catch: java.lang.Throwable -> L76
            if (r8 != 0) goto L79
            O5.c$a r8 = new O5.c$a     // Catch: java.lang.Throwable -> L76
            int r9 = r5.f22179k     // Catch: java.lang.Throwable -> L76
            androidx.work.a r10 = r13.f14766j     // Catch: java.lang.Throwable -> L76
            C4.f r10 = r10.f34053d     // Catch: java.lang.Throwable -> L76
            r10.getClass()     // Catch: java.lang.Throwable -> L76
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L76
            r8.<init>(r9, r10)     // Catch: java.lang.Throwable -> L76
            java.util.HashMap r9 = r13.f14767k     // Catch: java.lang.Throwable -> L76
            r9.put(r7, r8)     // Catch: java.lang.Throwable -> L76
            goto L79
        L76:
            r13 = move-exception
            goto L13b
        L79:
            long r9 = r8.f14771b     // Catch: java.lang.Throwable -> L76
            int r7 = r5.f22179k     // Catch: java.lang.Throwable -> L76
            int r8 = r8.f14770a     // Catch: java.lang.Throwable -> L76
            int r7 = r7 - r8
            int r7 = r7 + (-5)
            int r7 = java.lang.Math.max(r7, r3)     // Catch: java.lang.Throwable -> L76
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L76
            r11 = 30000(0x7530, double:1.4822E-319)
            long r7 = r7 * r11
            long r7 = r7 + r9
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L76
            long r9 = r5.a()
            long r6 = java.lang.Math.max(r9, r7)
            androidx.work.a r8 = r13.f14766j
            C4.f r8 = r8.f34053d
            r8.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            M5.C$b r10 = r5.f22170b
            M5.C$b r11 = M5.C.b.ENQUEUED
            if (r10 != r11) goto L137
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 >= 0) goto Ld7
            O5.b r8 = r13.f14760c
            if (r8 == 0) goto L137
            java.util.HashMap r9 = r8.f14756d
            java.lang.String r10 = r5.f22169a
            java.lang.Object r10 = r9.remove(r10)
            java.lang.Runnable r10 = (java.lang.Runnable) r10
            J4.n r11 = r8.f14754b
            if (r10 == 0) goto Lbe
            r11.a(r10)
        Lbe:
            O5.a r10 = new O5.a
            r12 = 0
            r10.<init>(r8, r12, r5)
            java.lang.String r5 = r5.f22169a
            r9.put(r5, r10)
            C4.f r5 = r8.f14755c
            r5.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r8
            r11.b(r10, r6)
            goto L137
        Ld7:
            M5.e r6 = M5.C1645e.f12254j
            M5.e r7 = r5.f22178j
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto L10c
            M5.e r6 = r5.f22178j
            boolean r7 = r6.f12258d
            if (r7 == 0) goto Lf2
            M5.r r6 = M5.r.a()
            r5.toString()
            r6.getClass()
            goto L137
        Lf2:
            boolean r6 = r6.a()
            if (r6 == 0) goto L103
            M5.r r6 = M5.r.a()
            r5.toString()
            r6.getClass()
            goto L137
        L103:
            r0.add(r5)
            java.lang.String r5 = r5.f22169a
            r1.add(r5)
            goto L137
        L10c:
            N5.w r6 = r13.f14763f
            U5.r r7 = Gj.f.j(r5)
            boolean r6 = r6.a(r7)
            if (r6 != 0) goto L137
            M5.r r6 = M5.r.a()
            r6.getClass()
            N5.w r6 = r13.f14763f
            r6.getClass()
            U5.r r5 = Gj.f.j(r5)
            N5.v r5 = r6.d(r5)
            O5.d r6 = r13.f14757H
            r6.b(r5)
            N5.X r6 = r13.f14765h
            r7 = 0
            r6.a(r5, r7)
        L137:
            int r4 = r4 + 1
            goto L3b
        L13b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L76
            throw r13
        L13d:
            java.lang.Object r14 = r13.f14762e
            monitor-enter(r14)
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Throwable -> L180
            if (r2 != 0) goto L182
            java.lang.String r2 = ","
            android.text.TextUtils.join(r2, r1)     // Catch: java.lang.Throwable -> L180
            M5.r r1 = M5.r.a()     // Catch: java.lang.Throwable -> L180
            r1.getClass()     // Catch: java.lang.Throwable -> L180
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L180
        L156:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L180
            if (r1 == 0) goto L182
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L180
            U5.z r1 = (U5.z) r1     // Catch: java.lang.Throwable -> L180
            U5.r r2 = Gj.f.j(r1)     // Catch: java.lang.Throwable -> L180
            java.util.HashMap r3 = r13.f14759b     // Catch: java.lang.Throwable -> L180
            boolean r3 = r3.containsKey(r2)     // Catch: java.lang.Throwable -> L180
            if (r3 != 0) goto L156
            Q5.i r3 = r13.f14768x     // Catch: java.lang.Throwable -> L180
            V5.b r4 = r13.f14769y     // Catch: java.lang.Throwable -> L180
            Nj.C r4 = r4.a()     // Catch: java.lang.Throwable -> L180
            Nj.J0 r1 = Q5.k.a(r3, r1, r4, r13)     // Catch: java.lang.Throwable -> L180
            java.util.HashMap r3 = r13.f14759b     // Catch: java.lang.Throwable -> L180
            r3.put(r2, r1)     // Catch: java.lang.Throwable -> L180
            goto L156
        L180:
            r13 = move-exception
            goto L184
        L182:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L180
            return
        L184:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L180
            throw r13
    }

    @Override // Q5.g
    public final void c(U5.z r4, Q5.b r5) {
            r3 = this;
            U5.r r4 = Gj.f.j(r4)
            boolean r0 = r5 instanceof Q5.b.a
            N5.X r1 = r3.f14765h
            O5.d r2 = r3.f14757H
            N5.w r3 = r3.f14763f
            if (r0 == 0) goto L2a
            boolean r5 = r3.a(r4)
            if (r5 != 0) goto L44
            M5.r r5 = M5.r.a()
            r4.toString()
            r5.getClass()
            N5.v r3 = r3.d(r4)
            r2.b(r3)
            r4 = 0
            r1.a(r3, r4)
            return
        L2a:
            M5.r r0 = M5.r.a()
            r4.toString()
            r0.getClass()
            N5.v r3 = r3.c(r4)
            if (r3 == 0) goto L44
            r2.a(r3)
            Q5.b$b r5 = (Q5.b.C0167b) r5
            int r4 = r5.f15659a
            r1.b(r3, r4)
        L44:
            return
    }

    @Override // N5.InterfaceC1651b
    public final void d(U5.r r3, boolean r4) {
            r2 = this;
            N5.w r0 = r2.f14763f
            N5.v r0 = r0.c(r3)
            if (r0 == 0) goto Ld
            O5.d r1 = r2.f14757H
            r1.a(r0)
        Ld:
            java.lang.Object r0 = r2.f14762e
            monitor-enter(r0)
            java.util.HashMap r1 = r2.f14759b     // Catch: java.lang.Throwable -> L39
            java.lang.Object r1 = r1.remove(r3)     // Catch: java.lang.Throwable -> L39
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1     // Catch: java.lang.Throwable -> L39
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L29
            M5.r r0 = M5.r.a()
            java.util.Objects.toString(r3)
            r0.getClass()
            r0 = 0
            r1.a(r0)
        L29:
            if (r4 != 0) goto L38
            java.lang.Object r4 = r2.f14762e
            monitor-enter(r4)
            java.util.HashMap r2 = r2.f14767k     // Catch: java.lang.Throwable -> L35
            r2.remove(r3)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            return
        L35:
            r2 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            throw r2
        L38:
            return
        L39:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L39
            throw r2
    }

    @Override // N5.r
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }
}
