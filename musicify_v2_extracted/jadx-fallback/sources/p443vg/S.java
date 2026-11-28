package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p443vg.B f77786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bg.e f77787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Cg.b f77788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p481xg.f f77789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p481xg.o f77790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p443vg.K f77791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p462wg.i f77792g;

    public S(p443vg.B r1, Bg.e r2, Cg.b r3, p481xg.f r4, p481xg.o r5, p443vg.K r6, p462wg.i r7) {
            r0 = this;
            r0.<init>()
            r0.f77786a = r1
            r0.f77787b = r2
            r0.f77788c = r3
            r0.f77789d = r4
            r0.f77790e = r5
            r0.f77791f = r6
            r0.f77792g = r7
            return
    }

    public static p501yg.l a(p501yg.l r9, p481xg.f r10, p481xg.o r11, java.util.Map r12) {
            yg.l$a r0 = r9.g()
            xg.d r10 = r10.f83866b
            java.lang.String r10 = r10.b()
            if (r10 == 0) goto L14
            yg.v r1 = new yg.v
            r1.<init>(r10)
            r0.f85542e = r1
            goto L1a
        L14:
            java.lang.String r10 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r10, r1)
        L1a:
            boolean r10 = r12.isEmpty()
            xg.o$a r1 = r11.f83901d
            if (r10 == 0) goto L3c
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r10 = r1.f83905a
            java.lang.Object r10 = r10.getReference()
            xg.e r10 = (p481xg.e) r10
            monitor-enter(r10)
            java.util.HashMap r12 = new java.util.HashMap     // Catch: java.lang.Throwable -> L38
            java.util.HashMap r1 = r10.f83861a     // Catch: java.lang.Throwable -> L38
            r12.<init>(r1)     // Catch: java.lang.Throwable -> L38
            java.util.Map r12 = java.util.Collections.unmodifiableMap(r12)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r10)
            goto L96
        L38:
            r0 = move-exception
            r9 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L38
            throw r9
        L3c:
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r10 = r1.f83905a
            java.lang.Object r10 = r10.getReference()
            xg.e r10 = (p481xg.e) r10
            monitor-enter(r10)
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L112
            java.util.HashMap r2 = r10.f83861a     // Catch: java.lang.Throwable -> L112
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L112
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)     // Catch: java.lang.Throwable -> L112
            monitor-exit(r10)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>(r1)
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L5e:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 1024(0x400, float:1.435E-42)
            java.lang.String r2 = p481xg.e.a(r3, r2)
            int r4 = r10.size()
            r5 = 64
            if (r4 < r5) goto L84
            boolean r4 = r10.containsKey(r2)
            if (r4 == 0) goto L5e
        L84:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = p481xg.e.a(r3, r1)
            r10.put(r2, r1)
            goto L5e
        L92:
            java.util.Map r12 = java.util.Collections.unmodifiableMap(r10)
        L96:
            java.util.List r3 = d(r12)
            xg.o$a r10 = r11.f83902e
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r10 = r10.f83905a
            java.lang.Object r10 = r10.getReference()
            r11 = r10
            xg.e r11 = (p481xg.e) r11
            monitor-enter(r11)
            java.util.HashMap r10 = new java.util.HashMap     // Catch: java.lang.Throwable -> L10e
            java.util.HashMap r12 = r11.f83861a     // Catch: java.lang.Throwable -> L10e
            r10.<init>(r12)     // Catch: java.lang.Throwable -> L10e
            java.util.Map r10 = java.util.Collections.unmodifiableMap(r10)     // Catch: java.lang.Throwable -> L10e
            monitor-exit(r11)
            java.util.List r4 = d(r10)
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto Lc2
            boolean r10 = r4.isEmpty()
            if (r10 != 0) goto Le5
        Lc2:
            yg.F$e$d$a r9 = r9.f85534c
            yg.m$a r9 = r9.h()
            r9.f85553b = r3
            r9.f85554c = r4
            byte r10 = r9.f85559h
            r11 = 1
            if (r10 != r11) goto Lea
            yg.F$e$d$a$b r2 = r9.f85552a
            if (r2 != 0) goto Ld6
            goto Lea
        Ld6:
            yg.m r1 = new yg.m
            java.lang.Boolean r5 = r9.f85555d
            yg.F$e$d$a$c r6 = r9.f85556e
            java.util.List<yg.F$e$d$a$c> r7 = r9.f85557f
            int r8 = r9.f85558g
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.f85540c = r1
        Le5:
            yg.l r9 = r0.a()
            return r9
        Lea:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            yg.F$e$d$a$b r12 = r9.f85552a
            if (r12 != 0) goto Lf8
            java.lang.String r12 = " execution"
            r10.append(r12)
        Lf8:
            byte r9 = r9.f85559h
            r9 = r9 & r11
            if (r9 != 0) goto L102
            java.lang.String r9 = " uiOrientation"
            r10.append(r9)
        L102:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r11 = "Missing required properties:"
            java.lang.String r10 = A3.f.d(r11, r10)
            r9.<init>(r10)
            throw r9
        L10e:
            r0 = move-exception
            r9 = r0
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L10e
            throw r9
        L112:
            r0 = move-exception
            r9 = r0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L112
            throw r9
    }

    public static yg.F.e.d b(p501yg.l r7, p481xg.o r8) {
            xg.m r8 = r8.f83903f
            monitor-enter(r8)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L97
            java.util.ArrayList r1 = r8.f83892a     // Catch: java.lang.Throwable -> L97
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L97
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)     // Catch: java.lang.Throwable -> L97
            monitor-exit(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r1 = 0
        L15:
            int r2 = r0.size()
            if (r1 >= r2) goto L80
            java.lang.Object r2 = r0.get(r1)
            xg.l r2 = (p481xg.l) r2
            yg.w$a r3 = new yg.w$a
            r3.<init>()
            java.lang.String r4 = r2.f()
            if (r4 == 0) goto L78
            java.lang.String r5 = r2.d()
            if (r5 == 0) goto L70
            yg.x r6 = new yg.x
            r6.<init>(r5, r4)
            r3.f85618a = r6
            java.lang.String r4 = r2.b()
            if (r4 == 0) goto L68
            r3.f85619b = r4
            java.lang.String r4 = r2.c()
            if (r4 == 0) goto L60
            r3.f85620c = r4
            long r4 = r2.e()
            r3.f85621d = r4
            byte r2 = r3.f85622e
            r2 = r2 | 1
            byte r2 = (byte) r2
            r3.f85622e = r2
            yg.w r2 = r3.a()
            r8.add(r2)
            int r1 = r1 + 1
            goto L15
        L60:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "Null parameterValue"
            r7.<init>(r8)
            throw r7
        L68:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "Null parameterKey"
            r7.<init>(r8)
            throw r7
        L70:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "Null rolloutId"
            r7.<init>(r8)
            throw r7
        L78:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "Null variantId"
            r7.<init>(r8)
            throw r7
        L80:
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L87
            return r7
        L87:
            yg.l$a r7 = r7.g()
            yg.y r0 = new yg.y
            r0.<init>(r8)
            r7.f85543f = r0
            yg.l r7 = r7.a()
            return r7
        L97:
            r7 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L97
            throw r7
    }

    public static p443vg.S c(android.content.Context r8, p443vg.K r9, Bg.g r10, p443vg.C6346a r11, p481xg.f r12, p481xg.o r13, Eg.a r14, Dg.h r15, Re.C3 r16, p443vg.C6357l r17, p462wg.i r18) {
            vg.B r0 = new vg.B
            r1 = r8
            r2 = r9
            r3 = r11
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            Bg.e r2 = new Bg.e
            r11 = r17
            r2.<init>(r10, r15, r11)
            zg.a r10 = Cg.b.f2147b
            Hd.y.b(r8)
            Hd.y r8 = Hd.y.a()
            Fd.a r10 = new Fd.a
            java.lang.String r11 = Cg.b.f2148c
            java.lang.String r14 = Cg.b.f2149d
            r10.<init>(r11, r14)
            Hd.v r8 = r8.c(r10)
            Ed.c r10 = new Ed.c
            java.lang.String r11 = "json"
            r10.<init>(r11)
            Cg.a r11 = Cg.b.f2150e
            java.lang.String r14 = "FIREBASE_CRASHLYTICS_REPORT"
            Hd.x r8 = r8.a(r14, r10, r11)
            Cg.e r10 = new Cg.e
            Dg.d r11 = r15.b()
            r14 = r16
            r10.<init>(r8, r11, r14)
            Cg.b r3 = new Cg.b
            r3.<init>(r10)
            r1 = r0
            vg.S r0 = new vg.S
            r6 = r9
            r4 = r12
            r5 = r13
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static java.util.List<yg.F.c> d(java.util.Map<java.lang.String, java.lang.String> r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r4.size()
            r0.ensureCapacity(r1)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L14:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L41
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L39
            yg.e r3 = new yg.e
            r3.<init>(r2, r1)
            r0.add(r3)
            goto L14
        L39:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "Null value"
            r4.<init>(r0)
            throw r4
        L41:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "Null key"
            r4.<init>(r0)
            throw r4
        L49:
            vg.Q r4 = new vg.Q
            r4.<init>()
            java.util.Collections.sort(r0, r4)
            java.util.List r4 = java.util.Collections.unmodifiableList(r0)
            return r4
    }

    public final void e(java.lang.Throwable r23, java.lang.Thread r24, java.lang.String r25, p481xg.c r26, boolean r27) {
            r22 = this;
            r0 = r22
            r1 = r25
            r2 = r26
            java.lang.String r3 = "crash"
            boolean r3 = r1.equals(r3)
            vg.B r4 = r0.f77786a
            android.content.Context r5 = r4.f77747a
            android.content.res.Resources r6 = r5.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            int r14 = r6.orientation
            java.util.Stack r6 = new java.util.Stack
            r6.<init>()
            r7 = r23
        L21:
            if (r7 == 0) goto L2b
            r6.push(r7)
            java.lang.Throwable r7 = r7.getCause()
            goto L21
        L2b:
            r7 = 0
            r8 = r7
        L2d:
            boolean r9 = r6.isEmpty()
            Eg.a r10 = r4.f77750d
            if (r9 != 0) goto L56
            java.lang.Object r9 = r6.pop()
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            Eg.d r11 = new Eg.d
            java.lang.String r12 = r9.getLocalizedMessage()
            java.lang.Class r13 = r9.getClass()
            java.lang.String r13 = r13.getName()
            java.lang.StackTraceElement[] r9 = r9.getStackTrace()
            java.lang.StackTraceElement[] r9 = r10.b(r9)
            r11.<init>(r12, r13, r9, r8)
            r8 = r11
            goto L2d
        L56:
            yg.l$a r6 = new yg.l$a
            r6.<init>()
            r6.f85539b = r1
            long r11 = r2.f83859b
            r6.f85538a = r11
            byte r1 = r6.f85544g
            r9 = 1
            r1 = r1 | r9
            byte r1 = (byte) r1
            r6.f85544g = r1
            sg.g r1 = p385sg.g.f75698a
            yg.F$e$d$a$c r12 = r1.c(r5)
            int r1 = r12.a()
            if (r1 <= 0) goto L83
            int r1 = r12.a()
            r7 = 100
            if (r1 == r7) goto L7e
            r1 = r9
            goto L7f
        L7e:
            r1 = 0
        L7f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
        L83:
            java.util.ArrayList r13 = p385sg.g.b(r5)
            byte r1 = (byte) r9
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.StackTraceElement[] r15 = r8.f3393c
            java.lang.String r11 = r24.getName()
            r25 = r7
            java.lang.String r7 = "Null name"
            if (r11 == 0) goto L1ce
            r16 = r12
            byte r12 = (byte) r9
            r9 = 4
            java.util.List r15 = p443vg.B.d(r15, r9)
            java.lang.String r9 = "Null frames"
            if (r15 == 0) goto L1c8
            r18 = r13
            java.lang.String r13 = " importance"
            r19 = r14
            java.lang.String r14 = "Missing required properties:"
            r20 = r3
            r3 = 1
            if (r12 != r3) goto L1b4
            yg.r r3 = new yg.r
            r2 = 4
            r3.<init>(r2, r11, r15)
            r5.add(r3)
            if (r27 == 0) goto L134
            java.util.Map r2 = java.lang.Thread.getAllStackTraces()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        Lc9:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L134
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r11 = r3.getKey()
            java.lang.Thread r11 = (java.lang.Thread) r11
            r15 = r24
            boolean r17 = r11.equals(r15)
            if (r17 != 0) goto L12b
            java.lang.Object r3 = r3.getValue()
            java.lang.StackTraceElement[] r3 = (java.lang.StackTraceElement[]) r3
            java.lang.StackTraceElement[] r3 = r10.b(r3)
            java.lang.String r11 = r11.getName()
            if (r11 == 0) goto L125
            r17 = r2
            r2 = 0
            java.util.List r3 = p443vg.B.d(r3, r2)
            if (r3 == 0) goto L11f
            r2 = 1
            if (r12 != r2) goto L10b
            yg.r r2 = new yg.r
            r21 = r10
            r10 = 0
            r2.<init>(r10, r11, r3)
            r5.add(r2)
            goto L12f
        L10b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r12 != 0) goto L115
            r0.append(r13)
        L115:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = A3.f.d(r14, r0)
            r1.<init>(r0)
            throw r1
        L11f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r9)
            throw r0
        L125:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r7)
            throw r0
        L12b:
            r17 = r2
            r21 = r10
        L12f:
            r2 = r17
            r10 = r21
            goto Lc9
        L134:
            java.util.List r9 = java.util.Collections.unmodifiableList(r5)
            r10 = 0
            yg.p r10 = p443vg.B.c(r8, r10)
            yg.q r12 = p443vg.B.e()
            java.util.List r13 = r4.a()
            if (r13 == 0) goto L1ac
            yg.n r8 = new yg.n
            r11 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r2 = 1
            if (r1 != r2) goto L196
            yg.m r7 = new yg.m
            r10 = 0
            r9 = 0
            r11 = r25
            r12 = r16
            r13 = r18
            r14 = r19
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            r6.f85540c = r7
            yg.u r1 = r4.b(r14)
            r6.f85541d = r1
            yg.l r1 = r6.a()
            xg.f r2 = r0.f77789d
            xg.o r3 = r0.f77790e
            r4 = r26
            java.util.Map<java.lang.String, java.lang.String> r5 = r4.f83860c
            yg.l r1 = a(r1, r2, r3, r5)
            yg.F$e$d r1 = b(r1, r3)
            if (r27 != 0) goto L18c
            wg.i r2 = r0.f77792g
            wg.b r2 = r2.f82339b
            vg.P r3 = new vg.P
            r5 = r20
            r3.<init>(r0, r1, r4, r5)
            r2.a(r3)
            return
        L18c:
            r5 = r20
            Bg.e r0 = r0.f77787b
            java.lang.String r2 = r4.f83858a
            r0.d(r1, r2, r5)
            return
        L196:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r1 != 0) goto L1a2
            java.lang.String r1 = " uiOrientation"
            r0.append(r1)
        L1a2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = A3.f.d(r14, r0)
            r1.<init>(r0)
            throw r1
        L1ac:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null binaries"
            r0.<init>(r1)
            throw r0
        L1b4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r12 != 0) goto L1be
            r0.append(r13)
        L1be:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = A3.f.d(r14, r0)
            r1.<init>(r0)
            throw r1
        L1c8:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r9)
            throw r0
        L1ce:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r7)
            throw r0
    }

    public final Ve.F f(java.lang.String r11, java.util.concurrent.Executor r12) {
            r10 = this;
            Bg.e r0 = r10.f77787b
            java.util.ArrayList r0 = r0.b()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r0.next()
            java.io.File r2 = (java.io.File) r2
            zg.a r3 = Bg.e.f1426g     // Catch: java.io.IOException -> L35
            java.lang.String r4 = Bg.e.e(r2)     // Catch: java.io.IOException -> L35
            r3.getClass()     // Catch: java.io.IOException -> L35
            yg.b r3 = p521zg.a.i(r4)     // Catch: java.io.IOException -> L35
            java.lang.String r4 = r2.getName()     // Catch: java.io.IOException -> L35
            vg.b r5 = new vg.b     // Catch: java.io.IOException -> L35
            r5.<init>(r3, r4, r2)     // Catch: java.io.IOException -> L35
            r1.add(r5)     // Catch: java.io.IOException -> L35
            goto Lf
        L35:
            java.util.Objects.toString(r2)
            r2.delete()
            goto Lf
        L3c:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L45:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L120
            java.lang.Object r2 = r1.next()
            vg.C r2 = (p443vg.C) r2
            if (r11 == 0) goto L5d
            java.lang.String r3 = r2.c()
            boolean r3 = r11.equals(r3)
            if (r3 == 0) goto L45
        L5d:
            Cg.b r3 = r10.f77788c
            yg.F r4 = r2.a()
            java.lang.String r4 = r4.f()
            r5 = 1
            if (r4 == 0) goto L74
            yg.F r4 = r2.a()
            java.lang.String r4 = r4.e()
            if (r4 != 0) goto La4
        L74:
            vg.K r4 = r10.f77791f
            vg.J r4 = r4.b(r5)
            yg.F r6 = r2.a()
            yg.b$a r6 = r6.m()
            java.lang.String r7 = r4.f77771a
            r6.f85448e = r7
            yg.b r6 = r6.a()
            yg.b$a r6 = r6.m()
            java.lang.String r4 = r4.f77772b
            r6.f85449f = r4
            yg.b r4 = r6.a()
            java.lang.String r6 = r2.c()
            java.io.File r2 = r2.b()
            vg.b r7 = new vg.b
            r7.<init>(r4, r6, r2)
            r2 = r7
        La4:
            r4 = 0
            if (r11 == 0) goto La9
            r6 = r5
            goto Laa
        La9:
            r6 = r4
        Laa:
            Cg.e r3 = r3.f2151a
            java.util.concurrent.ArrayBlockingQueue r7 = r3.f2164f
            monitor-enter(r7)
            Ve.l r8 = new Ve.l     // Catch: java.lang.Throwable -> Lf1
            r8.<init>()     // Catch: java.lang.Throwable -> Lf1
            if (r6 == 0) goto L109
            Re.C3 r6 = r3.f2167i     // Catch: java.lang.Throwable -> Lf1
            java.lang.Object r6 = r6.f17210a     // Catch: java.lang.Throwable -> Lf1
            java.util.concurrent.atomic.AtomicInteger r6 = (java.util.concurrent.atomic.AtomicInteger) r6     // Catch: java.lang.Throwable -> Lf1
            r6.getAndIncrement()     // Catch: java.lang.Throwable -> Lf1
            java.util.concurrent.ArrayBlockingQueue r6 = r3.f2164f     // Catch: java.lang.Throwable -> Lf1
            int r6 = r6.size()     // Catch: java.lang.Throwable -> Lf1
            int r9 = r3.f2163e     // Catch: java.lang.Throwable -> Lf1
            if (r6 >= r9) goto Lca
            goto Lcb
        Lca:
            r5 = r4
        Lcb:
            r4 = 3
            if (r5 == 0) goto Lf3
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r5, r4)     // Catch: java.lang.Throwable -> Lf1
            java.util.concurrent.ArrayBlockingQueue r5 = r3.f2164f     // Catch: java.lang.Throwable -> Lf1
            r5.size()     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r5, r4)     // Catch: java.lang.Throwable -> Lf1
            java.util.concurrent.ThreadPoolExecutor r5 = r3.f2165g     // Catch: java.lang.Throwable -> Lf1
            Cg.e$a r6 = new Cg.e$a     // Catch: java.lang.Throwable -> Lf1
            r6.<init>(r3, r2, r8)     // Catch: java.lang.Throwable -> Lf1
            r5.execute(r6)     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r3 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r3, r4)     // Catch: java.lang.Throwable -> Lf1
            r8.d(r2)     // Catch: java.lang.Throwable -> Lf1
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lf1
            goto L10d
        Lf1:
            r10 = move-exception
            goto L11e
        Lf3:
            r3.a()     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r5 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r5, r4)     // Catch: java.lang.Throwable -> Lf1
            Re.C3 r3 = r3.f2167i     // Catch: java.lang.Throwable -> Lf1
            java.lang.Object r3 = r3.f17211b     // Catch: java.lang.Throwable -> Lf1
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3     // Catch: java.lang.Throwable -> Lf1
            r3.getAndIncrement()     // Catch: java.lang.Throwable -> Lf1
            r8.d(r2)     // Catch: java.lang.Throwable -> Lf1
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lf1
            goto L10d
        L109:
            r3.b(r2, r8)     // Catch: java.lang.Throwable -> Lf1
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lf1
        L10d:
            Ve.F r2 = r8.f24187a
            C2.e r3 = new C2.e
            r4 = 7
            r3.<init>(r10, r4)
            Ve.k r2 = r2.h(r12, r3)
            r0.add(r2)
            goto L45
        L11e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lf1
            throw r10
        L120:
            Ve.F r10 = Ve.n.f(r0)
            return r10
    }
}
