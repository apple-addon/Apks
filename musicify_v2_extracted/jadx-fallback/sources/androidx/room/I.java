package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {
    public static final java.lang.String[] l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f33622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f33623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f33624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.room.C2978l f33626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashMap f33627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String[] f33628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.room.C2982p f33629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Dg.i f33630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f33631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p308oi.a<java.lang.Boolean> f33632k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.String r0 = "UPDATE"
            java.lang.String r1 = "DELETE"
            java.lang.String r2 = "INSERT"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            androidx.room.I.l = r0
            return
    }

    public I(androidx.room.w r4, java.util.LinkedHashMap r5, java.util.LinkedHashMap r6, java.lang.String[] r7, boolean r8, androidx.room.C2978l r9) {
            r3 = this;
            r3.<init>()
            r3.f33622a = r4
            r3.f33623b = r5
            r3.f33624c = r6
            r3.f33625d = r8
            r3.f33626e = r9
            java.util.concurrent.atomic.AtomicBoolean r4 = new java.util.concurrent.atomic.AtomicBoolean
            r5 = 0
            r4.<init>(r5)
            r3.f33631j = r4
            Ck.v0 r4 = new Ck.v0
            r6 = 5
            r4.<init>(r6)
            r3.f33632k = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r3.f33627f = r4
            int r4 = r7.length
            java.lang.String[] r6 = new java.lang.String[r4]
        L27:
            java.lang.String r8 = "toLowerCase(...)"
            if (r5 >= r4) goto L5d
            r9 = r7[r5]
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r9 = r9.toLowerCase(r0)
            kotlin.jvm.internal.l.f(r9, r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.util.LinkedHashMap r2 = r3.f33627f
            r2.put(r9, r1)
            java.util.LinkedHashMap r1 = r3.f33623b
            r2 = r7[r5]
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L53
            java.lang.String r0 = r1.toLowerCase(r0)
            kotlin.jvm.internal.l.f(r0, r8)
            goto L54
        L53:
            r0 = 0
        L54:
            if (r0 != 0) goto L57
            goto L58
        L57:
            r9 = r0
        L58:
            r6[r5] = r9
            int r5 = r5 + 1
            goto L27
        L5d:
            r3.f33628g = r6
            java.util.LinkedHashMap r4 = r3.f33623b
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L69:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto La3
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getValue()
            java.lang.String r6 = (java.lang.String) r6
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r7)
            kotlin.jvm.internal.l.f(r6, r8)
            java.util.LinkedHashMap r9 = r3.f33627f
            boolean r9 = r9.containsKey(r6)
            if (r9 == 0) goto L69
            java.lang.Object r5 = r5.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.toLowerCase(r7)
            kotlin.jvm.internal.l.f(r5, r8)
            java.util.LinkedHashMap r7 = r3.f33627f
            java.lang.Object r6 = p042bi.H.q(r6, r7)
            r7.put(r5, r6)
            goto L69
        La3:
            androidx.room.p r4 = new androidx.room.p
            java.lang.String[] r5 = r3.f33628g
            int r5 = r5.length
            r4.<init>(r5)
            r3.f33629h = r4
            Dg.i r4 = new Dg.i
            java.lang.String[] r5 = r3.f33628g
            int r5 = r5.length
            r4.<init>(r5)
            r3.f33630i = r4
            return
    }

    public static final java.lang.Object a(androidx.room.I r4, androidx.room.InterfaceC2984s r5, p150gi.c r6) {
            r4.getClass()
            boolean r0 = r6 instanceof androidx.room.J
            if (r0 == 0) goto L16
            r0 = r6
            androidx.room.J r0 = (androidx.room.J) r0
            int r1 = r0.f33636d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f33636d = r1
            goto L1b
        L16:
            androidx.room.J r0 = new androidx.room.J
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r4 = r0.f33634b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f33636d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r5 = r0.f33633a
            java.util.Set r5 = (java.util.Set) r5
            p020ai.r.b(r4)
            return r5
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            java.lang.Object r5 = r0.f33633a
            androidx.room.s r5 = (androidx.room.InterfaceC2984s) r5
            p020ai.r.b(r4)
            goto L57
        L41:
            p020ai.r.b(r4)
            Q9.k r4 = new Q9.k
            r1 = 2
            r4.<init>(r1)
            r0.f33633a = r5
            r0.f33636d = r3
            java.lang.String r1 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r4 = r5.c(r1, r4, r0)
            if (r4 != r6) goto L57
            goto L6e
        L57:
            java.util.Set r4 = (java.util.Set) r4
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L6f
            r0.f33633a = r4
            r0.f33636d = r2
            java.lang.String r1 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r5 = androidx.room.H.a(r5, r1, r0)
            if (r5 != r6) goto L6f
        L6e:
            return r6
        L6f:
            return r4
    }

    public static final java.lang.Object b(androidx.room.I r7, p150gi.c r8) {
            r7.getClass()
            boolean r0 = r8 instanceof androidx.room.L
            if (r0 == 0) goto L16
            r0 = r8
            androidx.room.L r0 = (androidx.room.L) r0
            int r1 = r0.f33657e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f33657e = r1
            goto L1b
        L16:
            androidx.room.L r0 = new androidx.room.L
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f33655c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33657e
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            e5.a r7 = r0.f33654b
            androidx.room.I r0 = r0.f33653a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L30
            r2 = r7
            r7 = r0
            goto L7d
        L30:
            r8 = move-exception
            goto L9a
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            p020ai.r.b(r8)
            androidx.room.w r8 = r7.f33622a
            e5.a r2 = r8.getCloseBarrier$room_runtime_release()
            boolean r4 = r2.a()
            bi.z r5 = p042bi.z.f36260a
            if (r4 == 0) goto L9e
            java.util.concurrent.atomic.AtomicBoolean r4 = r7.f33631j     // Catch: java.lang.Throwable -> L93
            r6 = 0
            boolean r4 = r4.compareAndSet(r3, r6)     // Catch: java.lang.Throwable -> L93
            if (r4 != 0) goto L58
            r2.b()
            return r5
        L58:
            oi.a<java.lang.Boolean> r4 = r7.f33632k     // Catch: java.lang.Throwable -> L93
            java.lang.Object r4 = r4.invoke()     // Catch: java.lang.Throwable -> L93
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L93
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L93
            if (r4 != 0) goto L6a
            r2.b()
            return r5
        L6a:
            androidx.room.M r4 = new androidx.room.M     // Catch: java.lang.Throwable -> L93
            r5 = 0
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L93
            r0.f33653a = r7     // Catch: java.lang.Throwable -> L93
            r0.f33654b = r2     // Catch: java.lang.Throwable -> L93
            r0.f33657e = r3     // Catch: java.lang.Throwable -> L93
            java.lang.Object r8 = r8.useConnection$room_runtime_release(r6, r4, r0)     // Catch: java.lang.Throwable -> L93
            if (r8 != r1) goto L7d
            return r1
        L7d:
            java.util.Set r8 = (java.util.Set) r8     // Catch: java.lang.Throwable -> L93
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L93
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L93
            if (r0 != 0) goto L96
            Dg.i r0 = r7.f33630i     // Catch: java.lang.Throwable -> L93
            r0.h(r8)     // Catch: java.lang.Throwable -> L93
            androidx.room.l r7 = r7.f33626e     // Catch: java.lang.Throwable -> L93
            r7.invoke(r8)     // Catch: java.lang.Throwable -> L93
            goto L96
        L93:
            r8 = move-exception
            r7 = r2
            goto L9a
        L96:
            r2.b()
            return r8
        L9a:
            r7.b()
            throw r8
        L9e:
            return r5
    }

    public static final java.lang.Object c(androidx.room.I r17, androidx.room.G r18, int r19, p150gi.c r20) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r0.getClass()
            boolean r4 = r3 instanceof androidx.room.O
            if (r4 == 0) goto L1e
            r4 = r3
            androidx.room.O r4 = (androidx.room.O) r4
            int r5 = r4.f33682k
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1e
            int r5 = r5 - r6
            r4.f33682k = r5
            goto L23
        L1e:
            androidx.room.O r4 = new androidx.room.O
            r4.<init>(r0, r3)
        L23:
            java.lang.Object r3 = r4.f33680h
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f33682k
            r7 = 2
            r8 = 1
            if (r6 == 0) goto L5d
            if (r6 == r8) goto L4e
            if (r6 != r7) goto L46
            int r0 = r4.f33679g
            int r1 = r4.f33678f
            int r2 = r4.f33677e
            java.lang.String[] r6 = r4.f33676d
            java.lang.String r9 = r4.f33675c
            androidx.room.s r10 = r4.f33674b
            androidx.room.I r11 = r4.f33673a
            p020ai.r.b(r3)
            r20 = r8
            goto Le2
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            int r0 = r4.f33677e
            androidx.room.s r1 = r4.f33674b
            androidx.room.I r2 = r4.f33673a
            p020ai.r.b(r3)
            r16 = r2
            r2 = r0
            r0 = r16
            goto L82
        L5d:
            p020ai.r.b(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "INSERT OR IGNORE INTO room_table_modification_log VALUES("
            r3.<init>(r6)
            r3.append(r2)
            java.lang.String r6 = ", 0)"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r4.f33673a = r0
            r4.f33674b = r1
            r4.f33677e = r2
            r4.f33682k = r8
            java.lang.Object r3 = androidx.room.H.a(r1, r3, r4)
            if (r3 != r5) goto L82
            goto Le1
        L82:
            java.lang.String[] r3 = r0.f33628g
            r3 = r3[r2]
            java.lang.String[] r6 = androidx.room.I.l
            r9 = 0
            r10 = 3
            r11 = r0
            r0 = r10
            r10 = r1
            r1 = r9
            r9 = r3
        L8f:
            if (r1 >= r0) goto Le7
            r3 = r6[r1]
            boolean r12 = r11.f33625d
            if (r12 == 0) goto L9a
            java.lang.String r12 = "TEMP"
            goto L9c
        L9a:
            java.lang.String r12 = ""
        L9c:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "room_table_modification_trigger_"
            r13.<init>(r14)
            r13.append(r9)
            r14 = 95
            r13.append(r14)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            java.lang.String r14 = "CREATE "
            java.lang.String r15 = " TRIGGER IF NOT EXISTS `"
            r20 = r8
            java.lang.String r8 = "` AFTER "
            java.lang.StringBuilder r8 = A6.m.b(r14, r12, r15, r13, r8)
            java.lang.String r12 = " ON `"
            java.lang.String r13 = "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = "
            G4.A.c(r8, r3, r12, r9, r13)
            java.lang.String r3 = " AND invalidated = 0; END"
            java.lang.String r3 = G8.m.b(r2, r3, r8)
            r4.f33673a = r11
            r4.f33674b = r10
            r4.f33675c = r9
            r4.f33676d = r6
            r4.f33677e = r2
            r4.f33678f = r1
            r4.f33679g = r0
            r4.f33682k = r7
            java.lang.Object r3 = androidx.room.H.a(r10, r3, r4)
            if (r3 != r5) goto Le2
        Le1:
            return r5
        Le2:
            int r1 = r1 + 1
            r8 = r20
            goto L8f
        Le7:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final java.lang.Object d(androidx.room.I r8, androidx.room.G r9, int r10, p150gi.c r11) {
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.P
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.P r0 = (androidx.room.P) r0
            int r1 = r0.f33690h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f33690h = r1
            goto L1b
        L16:
            androidx.room.P r0 = new androidx.room.P
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f33688f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33690h
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f33687e
            int r9 = r0.f33686d
            java.lang.String[] r10 = r0.f33685c
            java.lang.String r2 = r0.f33684b
            androidx.room.s r4 = r0.f33683a
            p020ai.r.b(r11)
            r11 = r10
            r10 = r4
            goto L85
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            p020ai.r.b(r11)
            java.lang.String[] r8 = r8.f33628g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.I.l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L50:
            if (r9 >= r8) goto L87
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = J3.J.c(r6, r5, r4)
            r0.f33683a = r10
            r0.f33684b = r2
            r0.f33685c = r11
            r0.f33686d = r9
            r0.f33687e = r8
            r0.f33690h = r3
            java.lang.Object r4 = androidx.room.H.a(r10, r4, r0)
            if (r4 != r1) goto L85
            return r1
        L85:
            int r9 = r9 + r3
            goto L50
        L87:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public final void e(Sa.r r4, Sa.C2144s r5) {
            r3 = this;
            java.lang.String r0 = "onRefreshScheduled"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onRefreshCompleted"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f33631j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L2e
            r4.invoke()
            androidx.room.w r4 = r3.f33622a
            Nj.G r4 = r4.getCoroutineScope()
            Nj.F r0 = new Nj.F
            java.lang.String r1 = "Room Invalidation Tracker Refresh"
            r0.<init>(r1)
            androidx.room.N r1 = new androidx.room.N
            r2 = 0
            r1.<init>(r3, r5, r2)
            r3 = 2
            Nj.C1699g.c(r4, r0, r2, r1, r3)
        L2e:
            return
    }

    public final java.lang.Object f(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.room.Q
            if (r0 == 0) goto L13
            r0 = r7
            androidx.room.Q r0 = (androidx.room.Q) r0
            int r1 = r0.f33694d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33694d = r1
            goto L18
        L13:
            androidx.room.Q r0 = new androidx.room.Q
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f33692b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33694d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            e5.a r6 = r0.f33691a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L29
            goto L55
        L29:
            r7 = move-exception
            goto L5b
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            androidx.room.w r7 = r6.f33622a
            e5.a r2 = r7.getCloseBarrier$room_runtime_release()
            boolean r4 = r2.a()
            if (r4 == 0) goto L5f
            androidx.room.S r4 = new androidx.room.S     // Catch: java.lang.Throwable -> L59
            r5 = 0
            r4.<init>(r6, r5)     // Catch: java.lang.Throwable -> L59
            r0.f33691a = r2     // Catch: java.lang.Throwable -> L59
            r0.f33694d = r3     // Catch: java.lang.Throwable -> L59
            r6 = 0
            java.lang.Object r6 = r7.useConnection$room_runtime_release(r6, r4, r0)     // Catch: java.lang.Throwable -> L59
            if (r6 != r1) goto L54
            return r1
        L54:
            r6 = r2
        L55:
            r6.b()
            goto L5f
        L59:
            r7 = move-exception
            r6 = r2
        L5b:
            r6.b()
            throw r7
        L5f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final kotlin.Pair<java.lang.String[], int[]> g(java.lang.String[] r8) {
            r7 = this;
            java.lang.String r0 = "names"
            kotlin.jvm.internal.l.g(r8, r0)
            ci.i r0 = new ci.i
            r0.<init>()
            int r1 = r8.length
            r2 = 0
            r3 = r2
        Ld:
            java.lang.String r4 = "toLowerCase(...)"
            if (r3 >= r1) goto L32
            r5 = r8[r3]
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r6 = r5.toLowerCase(r6)
            kotlin.jvm.internal.l.f(r6, r4)
            java.util.LinkedHashMap r4 = r7.f33624c
            java.lang.Object r4 = r4.get(r6)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L2c
            java.util.Collection r4 = (java.util.Collection) r4
            r0.addAll(r4)
            goto L2f
        L2c:
            r0.add(r5)
        L2f:
            int r3 = r3 + 1
            goto Ld
        L32:
            ci.i r8 = G.b.e(r0)
            java.lang.String[] r0 = new java.lang.String[r2]
            java.lang.Object[] r8 = r8.toArray(r0)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r0 = r8.length
            int[] r1 = new int[r0]
        L41:
            if (r2 >= r0) goto L6d
            r3 = r8[r2]
            java.util.LinkedHashMap r5 = r7.f33627f
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r6 = r3.toLowerCase(r6)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Object r5 = r5.get(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L61
            int r3 = r5.intValue()
            r1[r2] = r3
            int r2 = r2 + 1
            goto L41
        L61:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "There is no table with name "
            java.lang.String r8 = r8.concat(r3)
            r7.<init>(r8)
            throw r7
        L6d:
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r8, r1)
            return r7
    }
}
