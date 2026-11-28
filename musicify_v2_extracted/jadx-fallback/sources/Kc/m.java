package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f10849h = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kc.s f10850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F2.a f10851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Mc.d f10852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kc.m.b f10853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Kc.y f10854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Kc.m.a f10855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Kc.c f10856g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kc.m.c f10857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.a.c f10858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10859c;

        /* JADX INFO: renamed from: Kc.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0095a implements fd.a.b<Kc.j<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Kc.m.a f10860a;

            public C0095a(Kc.m.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f10860a = r1
                    return
            }

            @Override // fd.a.b
            public final Kc.j<?> a() {
                    r2 = this;
                    Kc.j r0 = new Kc.j
                    Kc.m$a r2 = r2.f10860a
                    Kc.m$c r1 = r2.f10857a
                    fd.a$c r2 = r2.f10858b
                    r0.<init>(r1, r2)
                    return r0
            }
        }

        public a(Kc.m.c r3) {
                r2 = this;
                r2.<init>()
                Kc.m$a$a r0 = new Kc.m$a$a
                r0.<init>(r2)
                r1 = 150(0x96, float:2.1E-43)
                fd.a$c r0 = p124fd.a.a(r1, r0)
                r2.f10858b = r0
                r2.f10857a = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Nc.a f10861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nc.a f10862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Nc.a f10863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Nc.a f10864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Kc.m f10865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Kc.m f10866f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final fd.a.c f10867g;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements fd.a.b<Kc.n<?>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Kc.m.b f10868a;

            public a(Kc.m.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f10868a = r1
                    return
            }

            @Override // fd.a.b
            public final Kc.n<?> a() {
                    r8 = this;
                    Kc.n r0 = new Kc.n
                    Kc.m$b r8 = r8.f10868a
                    Nc.a r1 = r8.f10861a
                    Kc.m r5 = r8.f10865e
                    Kc.m r6 = r8.f10866f
                    Nc.a r2 = r8.f10862b
                    Nc.a r3 = r8.f10863c
                    Nc.a r4 = r8.f10864d
                    fd.a$c r7 = r8.f10867g
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                    return r0
            }
        }

        public b(Nc.a r3, Nc.a r4, Nc.a r5, Nc.a r6, Kc.m r7, Kc.m r8) {
                r2 = this;
                r2.<init>()
                Kc.m$b$a r0 = new Kc.m$b$a
                r0.<init>(r2)
                r1 = 150(0x96, float:2.1E-43)
                fd.a$c r0 = p124fd.a.a(r1, r0)
                r2.f10867g = r0
                r2.f10861a = r3
                r2.f10862b = r4
                r2.f10863c = r5
                r2.f10864d = r6
                r2.f10865e = r7
                r2.f10866f = r8
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D5.j f10869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile Mc.a f10870b;

        public c(D5.j r1) {
                r0 = this;
                r0.<init>()
                r0.f10869a = r1
                return
        }

        public final Mc.a a() {
                r4 = this;
                Mc.a r0 = r4.f10870b
                if (r0 != 0) goto L4b
                monitor-enter(r4)
                Mc.a r0 = r4.f10870b     // Catch: java.lang.Throwable -> L3a
                if (r0 != 0) goto L3c
                D5.j r0 = r4.f10869a     // Catch: java.lang.Throwable -> L3a
                java.lang.Object r0 = r0.f2670a     // Catch: java.lang.Throwable -> L3a
                Ei.C r0 = (Ei.C) r0     // Catch: java.lang.Throwable -> L3a
                java.lang.Object r0 = r0.f3398b     // Catch: java.lang.Throwable -> L3a
                android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L3a
                java.io.File r0 = r0.getCacheDir()     // Catch: java.lang.Throwable -> L3a
                r1 = 0
                if (r0 != 0) goto L1c
                r3 = r1
                goto L23
            L1c:
                java.lang.String r2 = "image_manager_disk_cache"
                java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L3a
                r3.<init>(r0, r2)     // Catch: java.lang.Throwable -> L3a
            L23:
                if (r3 != 0) goto L26
                goto L37
            L26:
                boolean r0 = r3.isDirectory()     // Catch: java.lang.Throwable -> L3a
                if (r0 != 0) goto L32
                boolean r0 = r3.mkdirs()     // Catch: java.lang.Throwable -> L3a
                if (r0 == 0) goto L37
            L32:
                Mc.c r1 = new Mc.c     // Catch: java.lang.Throwable -> L3a
                r1.<init>(r3)     // Catch: java.lang.Throwable -> L3a
            L37:
                r4.f10870b = r1     // Catch: java.lang.Throwable -> L3a
                goto L3c
            L3a:
                r0 = move-exception
                goto L49
            L3c:
                Mc.a r0 = r4.f10870b     // Catch: java.lang.Throwable -> L3a
                if (r0 != 0) goto L47
                com.apple.android.music.library3.N0 r0 = new com.apple.android.music.library3.N0     // Catch: java.lang.Throwable -> L3a
                r0.<init>()     // Catch: java.lang.Throwable -> L3a
                r4.f10870b = r0     // Catch: java.lang.Throwable -> L3a
            L47:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3a
                goto L4b
            L49:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3a
                throw r0
            L4b:
                Mc.a r4 = r4.f10870b
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kc.n<?> f10871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p015ad.i f10872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Kc.m f10873c;

        public d(Kc.m r1, p015ad.i r2, Kc.n r3) {
                r0 = this;
                r0.<init>()
                r0.f10873c = r1
                r0.f10872b = r2
                r0.f10871a = r3
                return
        }
    }

    static {
            java.lang.String r0 = "Engine"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            Kc.m.f10849h = r0
            return
    }

    public m(Mc.d r9, D5.j r10, Nc.a r11, Nc.a r12, Nc.a r13, Nc.a r14) {
            r8 = this;
            r8.<init>()
            r8.f10852c = r9
            Kc.m$c r0 = new Kc.m$c
            r0.<init>(r10)
            Kc.c r10 = new Kc.c
            r10.<init>()
            r8.f10856g = r10
            monitor-enter(r8)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L44
            r10.f10765d = r8     // Catch: java.lang.Throwable -> L48
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L48
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L44
            F2.a r10 = new F2.a
            r1 = 2
            r10.<init>(r1)
            r8.f10851b = r10
            Kc.s r10 = new Kc.s
            r10.<init>()
            r8.f10850a = r10
            Kc.m$b r1 = new Kc.m$b
            r7 = r8
            r6 = r8
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r6.f10853d = r1
            Kc.m$a r8 = new Kc.m$a
            r8.<init>(r0)
            r6.f10855f = r8
            Kc.y r8 = new Kc.y
            r8.<init>()
            r6.f10854e = r8
            r9.f12425d = r6
            return
        L44:
            r0 = move-exception
            r6 = r8
        L46:
            r8 = r0
            goto L51
        L48:
            r0 = move-exception
            r6 = r8
        L4a:
            r8 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L4f
            throw r8     // Catch: java.lang.Throwable -> L4d
        L4d:
            r0 = move-exception
            goto L46
        L4f:
            r0 = move-exception
            goto L4a
        L51:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4d
            throw r8
    }

    public static void e(Kc.v r1) {
            boolean r0 = r1 instanceof Kc.p
            if (r0 == 0) goto La
            Kc.p r1 = (Kc.p) r1
            r1.d()
            return
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot release anything but an EngineResource"
            r1.<init>(r0)
            throw r1
    }

    public final Kc.m.d a(com.bumptech.glide.e r25, java.lang.Object r26, Ic.f r27, int r28, int r29, java.lang.Class r30, java.lang.Class r31, com.bumptech.glide.g r32, Kc.l r33, p103ed.b r34, boolean r35, boolean r36, Ic.i r37, boolean r38, boolean r39, boolean r40, p015ad.i r41, java.util.concurrent.Executor r42) {
            r24 = this;
            r2 = r24
            boolean r0 = Kc.m.f10849h
            if (r0 == 0) goto Ld
            int r0 = p103ed.h.f57232a
            long r0 = android.os.SystemClock.elapsedRealtimeNanos()
            goto Lf
        Ld:
            r0 = 0
        Lf:
            F2.a r3 = r2.f10851b
            r3.getClass()
            Kc.o r4 = new Kc.o
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r10 = r30
            r11 = r31
            r9 = r34
            r12 = r37
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            monitor-enter(r24)
            r3 = r38
            Kc.p r5 = r2.b(r4, r3, r0)     // Catch: java.lang.Throwable -> L60
            if (r5 != 0) goto L62
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r36
            r15 = r37
            r17 = r39
            r18 = r40
            r19 = r41
            r20 = r42
            r22 = r0
            r16 = r3
            r21 = r4
            r3 = r25
            r4 = r26
            Kc.m$d r0 = r2.f(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L60
            return r0
        L60:
            r0 = move-exception
            goto L6e
        L62:
            r0 = r5
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L60
            Ic.a r1 = Ic.a.MEMORY_CACHE
            r2 = 0
            r3 = r41
            r3.i(r0, r1, r2)
            r0 = 0
            return r0
        L6e:
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L60
            throw r0
    }

    public final Kc.p<?> b(Kc.o r7, boolean r8, long r9) {
            r6 = this;
            r9 = 0
            if (r8 != 0) goto L5
            goto L8a
        L5:
            Kc.c r8 = r6.f10856g
            monitor-enter(r8)
            java.util.HashMap r10 = r8.f10763b     // Catch: java.lang.Throwable -> L21
            java.lang.Object r10 = r10.get(r7)     // Catch: java.lang.Throwable -> L21
            Kc.c$a r10 = (Kc.c.a) r10     // Catch: java.lang.Throwable -> L21
            if (r10 != 0) goto L15
            monitor-exit(r8)
            r0 = r9
            goto L26
        L15:
            java.lang.Object r0 = r10.get()     // Catch: java.lang.Throwable -> L21
            Kc.p r0 = (Kc.p) r0     // Catch: java.lang.Throwable -> L21
            if (r0 != 0) goto L25
            r8.b(r10)     // Catch: java.lang.Throwable -> L21
            goto L25
        L21:
            r0 = move-exception
            r6 = r0
            goto L8f
        L25:
            monitor-exit(r8)
        L26:
            if (r0 == 0) goto L2b
            r0.a()
        L2b:
            if (r0 == 0) goto L3a
            boolean r6 = Kc.m.f10849h
            if (r6 == 0) goto L39
            int r6 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            java.util.Objects.toString(r7)
        L39:
            return r0
        L3a:
            Mc.d r10 = r6.f10852c
            monitor-enter(r10)
            java.util.LinkedHashMap r8 = r10.f57233a     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r8 = r8.remove(r7)     // Catch: java.lang.Throwable -> L8b
            ed.i$a r8 = (ed.i.a) r8     // Catch: java.lang.Throwable -> L8b
            if (r8 != 0) goto L4a
            monitor-exit(r10)
            r8 = r9
            goto L55
        L4a:
            long r0 = r10.f57235c     // Catch: java.lang.Throwable -> L8b
            int r2 = r8.f57237b     // Catch: java.lang.Throwable -> L8b
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L8b
            long r0 = r0 - r2
            r10.f57235c = r0     // Catch: java.lang.Throwable -> L8b
            Y r8 = r8.f57236a     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r10)
        L55:
            r1 = r8
            Kc.v r1 = (Kc.v) r1
            if (r1 != 0) goto L5e
            r5 = r6
            r4 = r7
            r1 = r9
            goto L71
        L5e:
            boolean r8 = r1 instanceof Kc.p
            if (r8 == 0) goto L67
            Kc.p r1 = (Kc.p) r1
            r5 = r6
            r4 = r7
            goto L71
        L67:
            Kc.p r0 = new Kc.p
            r2 = 1
            r3 = 1
            r5 = r6
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r0
        L71:
            if (r1 == 0) goto L7b
            r1.a()
            Kc.c r6 = r5.f10856g
            r6.a(r4, r1)
        L7b:
            if (r1 == 0) goto L8a
            boolean r6 = Kc.m.f10849h
            if (r6 == 0) goto L89
            int r6 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            java.util.Objects.toString(r4)
        L89:
            return r1
        L8a:
            return r9
        L8b:
            r0 = move-exception
            r6 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L8b
            throw r6
        L8f:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L21
            throw r6
    }

    public final synchronized void c(Kc.n r2, Kc.o r3, Kc.p r4) {
            r1 = this;
            monitor-enter(r1)
            if (r4 == 0) goto Lf
            boolean r0 = r4.f10913a     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto Lf
            Kc.c r0 = r1.f10856g     // Catch: java.lang.Throwable -> Ld
            r0.a(r3, r4)     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L2f
        Lf:
            Kc.s r4 = r1.f10850a     // Catch: java.lang.Throwable -> Ld
            r4.getClass()     // Catch: java.lang.Throwable -> Ld
            boolean r0 = r2.f10875H     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L1d
            java.lang.Object r4 = r4.f10929b     // Catch: java.lang.Throwable -> Ld
        L1a:
            java.util.HashMap r4 = (java.util.HashMap) r4     // Catch: java.lang.Throwable -> Ld
            goto L20
        L1d:
            java.lang.Object r4 = r4.f10928a     // Catch: java.lang.Throwable -> Ld
            goto L1a
        L20:
            java.lang.Object r0 = r4.get(r3)     // Catch: java.lang.Throwable -> Ld
            boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> Ld
            if (r2 == 0) goto L2d
            r4.remove(r3)     // Catch: java.lang.Throwable -> Ld
        L2d:
            monitor-exit(r1)
            return
        L2f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    public final void d(Kc.o r4, Kc.p r5) {
            r3 = this;
            Kc.c r0 = r3.f10856g
            monitor-enter(r0)
            java.util.HashMap r1 = r0.f10763b     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r1.remove(r4)     // Catch: java.lang.Throwable -> L28
            Kc.c$a r1 = (Kc.c.a) r1     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L13
            r2 = 0
            r1.f10768c = r2     // Catch: java.lang.Throwable -> L28
            r1.clear()     // Catch: java.lang.Throwable -> L28
        L13:
            monitor-exit(r0)
            boolean r0 = r5.f10913a
            if (r0 == 0) goto L21
            Mc.d r3 = r3.f10852c
            java.lang.Object r3 = r3.d(r4, r5)
            Kc.v r3 = (Kc.v) r3
            return
        L21:
            Kc.y r3 = r3.f10854e
            r4 = 0
            r3.a(r5, r4)
            return
        L28:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r3
    }

    public final Kc.m.d f(com.bumptech.glide.e r17, java.lang.Object r18, Ic.f r19, int r20, int r21, java.lang.Class r22, java.lang.Class r23, com.bumptech.glide.g r24, Kc.l r25, p103ed.b r26, boolean r27, boolean r28, Ic.i r29, boolean r30, boolean r31, boolean r32, p015ad.i r33, java.util.concurrent.Executor r34, Kc.o r35, long r36) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r24
            r7 = r25
            r8 = r29
            r9 = r32
            r10 = r33
            r11 = r34
            r12 = r35
            Kc.s r13 = r0.f10850a
            if (r9 == 0) goto L23
            java.lang.Object r13 = r13.f10929b
        L20:
            java.util.HashMap r13 = (java.util.HashMap) r13
            goto L26
        L23:
            java.lang.Object r13 = r13.f10928a
            goto L20
        L26:
            java.lang.Object r13 = r13.get(r12)
            Kc.n r13 = (Kc.n) r13
            if (r13 == 0) goto L43
            r13.a(r10, r11)
            boolean r1 = Kc.m.f10849h
            if (r1 == 0) goto L3d
            int r1 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            java.util.Objects.toString(r12)
        L3d:
            Kc.m$d r1 = new Kc.m$d
            r1.<init>(r0, r10, r13)
            return r1
        L43:
            Kc.m$b r13 = r0.f10853d
            fd.a$c r13 = r13.f10867g
            java.lang.Object r13 = r13.a()
            Kc.n r13 = (Kc.n) r13
            monitor-enter(r13)
            r13.l = r12     // Catch: java.lang.Throwable -> L103
            r14 = r30
            r13.f10895x = r14     // Catch: java.lang.Throwable -> L103
            r14 = r31
            r13.f10896y = r14     // Catch: java.lang.Throwable -> L103
            r13.f10875H = r9     // Catch: java.lang.Throwable -> L103
            monitor-exit(r13)
            Kc.m$a r14 = r0.f10855f
            fd.a$c r15 = r14.f10858b
            java.lang.Object r15 = r15.a()
            Kc.j r15 = (Kc.j) r15
            int r10 = r14.f10859c
            int r11 = r10 + 1
            r14.f10859c = r11
            Kc.i<R> r11 = r15.f10811a
            r11.f10785c = r1
            r11.f10786d = r2
            r11.f10795n = r3
            r11.f10787e = r4
            r11.f10788f = r5
            r11.f10797p = r7
            r14 = r22
            r11.f10789g = r14
            Kc.m$c r14 = r15.f10817d
            r11.f10790h = r14
            r14 = r23
            r11.f10793k = r14
            r11.f10796o = r6
            r11.f10791i = r8
            r14 = r26
            r11.f10792j = r14
            r14 = r27
            r11.f10798q = r14
            r14 = r28
            r11.f10799r = r14
            r15.f10825h = r1
            r15.f10826j = r3
            r15.f10827k = r6
            r15.l = r12
            r15.f10828x = r4
            r15.f10829y = r5
            r15.f10800H = r7
            r15.f10806V = r9
            r15.f10801L = r8
            r15.f10802M = r13
            r15.f10803Q = r10
            Kc.j$e r1 = Kc.j.e.INITIALIZE
            r15.f10805U = r1
            r15.f10807W = r2
            Kc.s r1 = r0.f10850a
            r1.getClass()
            boolean r2 = r13.f10875H
            if (r2 == 0) goto Lbf
            java.lang.Object r1 = r1.f10929b
        Lbc:
            java.util.HashMap r1 = (java.util.HashMap) r1
            goto Lc2
        Lbf:
            java.lang.Object r1 = r1.f10928a
            goto Lbc
        Lc2:
            r1.put(r12, r13)
            r10 = r33
            r11 = r34
            r13.a(r10, r11)
            monitor-enter(r13)
            r13.f10882W = r15     // Catch: java.lang.Throwable -> L100
            Kc.j$f r1 = Kc.j.f.INITIALIZE     // Catch: java.lang.Throwable -> L100
            Kc.j$f r1 = r15.r(r1)     // Catch: java.lang.Throwable -> L100
            Kc.j$f r2 = Kc.j.f.RESOURCE_CACHE     // Catch: java.lang.Throwable -> L100
            if (r1 == r2) goto Le8
            Kc.j$f r2 = Kc.j.f.DATA_CACHE     // Catch: java.lang.Throwable -> L100
            if (r1 != r2) goto Lde
            goto Le8
        Lde:
            boolean r1 = r13.f10896y     // Catch: java.lang.Throwable -> L100
            if (r1 == 0) goto Le5
            Nc.a r1 = r13.f10893j     // Catch: java.lang.Throwable -> L100
            goto Lea
        Le5:
            Nc.a r1 = r13.f10892h     // Catch: java.lang.Throwable -> L100
            goto Lea
        Le8:
            Nc.a r1 = r13.f10891g     // Catch: java.lang.Throwable -> L100
        Lea:
            r1.execute(r15)     // Catch: java.lang.Throwable -> L100
            monitor-exit(r13)
            boolean r1 = Kc.m.f10849h
            if (r1 == 0) goto Lfa
            int r1 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            java.util.Objects.toString(r12)
        Lfa:
            Kc.m$d r1 = new Kc.m$d
            r1.<init>(r0, r10, r13)
            return r1
        L100:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L100
            throw r0
        L103:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L103
            throw r0
    }
}
