package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p326pg.b, Hg.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p326pg.e f68575h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f68576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f68577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f68578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashSet f68579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p326pg.n f68580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> f68581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p063ch.a f68582g;

    static {
            pg.e r0 = new pg.e
            r0.<init>()
            p326pg.i.f68575h = r0
            return
    }

    public i(p345qg.p r7, java.util.ArrayList r8, java.util.ArrayList r9, p063ch.a r10) {
            r6 = this;
            r6.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.f68576a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.f68577b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.f68578c = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r6.f68579d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r6.f68581f = r0
            pg.n r0 = new pg.n
            r0.<init>(r7)
            r6.f68580e = r0
            r6.f68582g = r10
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.Class<pg.n> r10 = p326pg.n.class
            java.lang.Class<Mg.d> r1 = Mg.d.class
            java.lang.Class<Mg.c> r2 = Mg.c.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r2}
            pg.a r10 = p326pg.a.c(r0, r10, r1)
            r7.add(r10)
            java.lang.Class<Hg.a> r10 = Hg.a.class
            r0 = 0
            java.lang.Class[] r1 = new java.lang.Class[r0]
            pg.a r10 = p326pg.a.c(r6, r10, r1)
            r7.add(r10)
            java.util.Iterator r9 = r9.iterator()
        L55:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L67
            java.lang.Object r10 = r9.next()
            pg.a r10 = (p326pg.a) r10
            if (r10 == 0) goto L55
            r7.add(r10)
            goto L55
        L67:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        L70:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L7e
            java.lang.Object r10 = r8.next()
            r9.add(r10)
            goto L70
        L7e:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            monitor-enter(r6)
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> La9
        L88:
            boolean r10 = r9.hasNext()     // Catch: java.lang.Throwable -> La9
            if (r10 == 0) goto Lb0
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> La9
            Pg.b r10 = (Pg.b) r10     // Catch: java.lang.Throwable -> La9
            java.lang.Object r10 = r10.get()     // Catch: java.lang.Throwable -> La9 p326pg.o -> Lac
            com.google.firebase.components.ComponentRegistrar r10 = (com.google.firebase.components.ComponentRegistrar) r10     // Catch: java.lang.Throwable -> La9 p326pg.o -> Lac
            if (r10 == 0) goto L88
            ch.a r1 = r6.f68582g     // Catch: java.lang.Throwable -> La9 p326pg.o -> Lac
            java.util.List r10 = r1.a(r10)     // Catch: java.lang.Throwable -> La9 p326pg.o -> Lac
            r7.addAll(r10)     // Catch: java.lang.Throwable -> La9 p326pg.o -> Lac
            r9.remove()     // Catch: java.lang.Throwable -> La9 p326pg.o -> Lac
            goto L88
        La9:
            r7 = move-exception
            goto L16b
        Lac:
            r9.remove()     // Catch: java.lang.Throwable -> La9
            goto L88
        Lb0:
            java.util.Iterator r9 = r7.iterator()     // Catch: java.lang.Throwable -> La9
        Lb4:
            boolean r10 = r9.hasNext()     // Catch: java.lang.Throwable -> La9
            if (r10 == 0) goto Lf4
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> La9
            pg.a r10 = (p326pg.a) r10     // Catch: java.lang.Throwable -> La9
            java.util.Set<pg.u<? super T>> r10 = r10.f68556b     // Catch: java.lang.Throwable -> La9
            java.lang.Object[] r10 = r10.toArray()     // Catch: java.lang.Throwable -> La9
            int r1 = r10.length     // Catch: java.lang.Throwable -> La9
            r2 = r0
        Lc8:
            if (r2 >= r1) goto Lb4
            r3 = r10[r2]     // Catch: java.lang.Throwable -> La9
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Throwable -> La9
            java.lang.String r5 = "kotlinx.coroutines.CoroutineDispatcher"
            boolean r4 = r4.contains(r5)     // Catch: java.lang.Throwable -> La9
            if (r4 == 0) goto Lf1
            java.util.HashSet r4 = r6.f68579d     // Catch: java.lang.Throwable -> La9
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> La9
            boolean r4 = r4.contains(r5)     // Catch: java.lang.Throwable -> La9
            if (r4 == 0) goto Le8
            r9.remove()     // Catch: java.lang.Throwable -> La9
            goto Lb4
        Le8:
            java.util.HashSet r4 = r6.f68579d     // Catch: java.lang.Throwable -> La9
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> La9
            r4.add(r3)     // Catch: java.lang.Throwable -> La9
        Lf1:
            int r2 = r2 + 1
            goto Lc8
        Lf4:
            java.util.HashMap r9 = r6.f68576a     // Catch: java.lang.Throwable -> La9
            boolean r9 = r9.isEmpty()     // Catch: java.lang.Throwable -> La9
            if (r9 == 0) goto L100
            p326pg.j.a(r7)     // Catch: java.lang.Throwable -> La9
            goto L111
        L100:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La9
            java.util.HashMap r10 = r6.f68576a     // Catch: java.lang.Throwable -> La9
            java.util.Set r10 = r10.keySet()     // Catch: java.lang.Throwable -> La9
            r9.<init>(r10)     // Catch: java.lang.Throwable -> La9
            r9.addAll(r7)     // Catch: java.lang.Throwable -> La9
            p326pg.j.a(r9)     // Catch: java.lang.Throwable -> La9
        L111:
            java.util.Iterator r9 = r7.iterator()     // Catch: java.lang.Throwable -> La9
        L115:
            boolean r10 = r9.hasNext()     // Catch: java.lang.Throwable -> La9
            if (r10 == 0) goto L131
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> La9
            pg.a r10 = (p326pg.a) r10     // Catch: java.lang.Throwable -> La9
            pg.p r0 = new pg.p     // Catch: java.lang.Throwable -> La9
            pg.f r1 = new pg.f     // Catch: java.lang.Throwable -> La9
            r1.<init>(r6, r10)     // Catch: java.lang.Throwable -> La9
            r0.<init>(r1)     // Catch: java.lang.Throwable -> La9
            java.util.HashMap r1 = r6.f68576a     // Catch: java.lang.Throwable -> La9
            r1.put(r10, r0)     // Catch: java.lang.Throwable -> La9
            goto L115
        L131:
            java.util.ArrayList r7 = r6.j(r7)     // Catch: java.lang.Throwable -> La9
            r8.addAll(r7)     // Catch: java.lang.Throwable -> La9
            java.util.ArrayList r7 = r6.k()     // Catch: java.lang.Throwable -> La9
            r8.addAll(r7)     // Catch: java.lang.Throwable -> La9
            r6.i()     // Catch: java.lang.Throwable -> La9
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            java.util.Iterator r7 = r8.iterator()
        L147:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L157
            java.lang.Object r8 = r7.next()
            java.lang.Runnable r8 = (java.lang.Runnable) r8
            r8.run()
            goto L147
        L157:
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r7 = r6.f68581f
            java.lang.Object r7 = r7.get()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L16a
            java.util.HashMap r8 = r6.f68576a
            boolean r7 = r7.booleanValue()
            r6.h(r8, r7)
        L16a:
            return
        L16b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La9
            throw r7
    }

    @Override // p326pg.b
    public final synchronized <T> Pg.b<java.util.Set<T>> b(p326pg.u<T> r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.HashMap r0 = r1.f68578c     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L11
            pg.q r2 = (p326pg.q) r2     // Catch: java.lang.Throwable -> L11
            if (r2 == 0) goto Ld
            monitor-exit(r1)
            return r2
        Ld:
            pg.e r2 = p326pg.i.f68575h     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)
            return r2
        L11:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    @Override // p326pg.b
    public final synchronized <T> Pg.b<T> d(p326pg.u<T> r2) {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "Null interface requested."
            p423ue.a.d(r2, r0)     // Catch: java.lang.Throwable -> L10
            java.util.HashMap r0 = r1.f68577b     // Catch: java.lang.Throwable -> L10
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L10
            Pg.b r2 = (Pg.b) r2     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r2
        L10:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // p326pg.b
    public final <T> Pg.a<T> g(p326pg.u<T> r2) {
            r1 = this;
            Pg.b r1 = r1.d(r2)
            if (r1 != 0) goto L10
            pg.t r1 = new pg.t
            J3.y r2 = p326pg.t.f68599c
            pg.s r0 = p326pg.t.f68600d
            r1.<init>(r2, r0)
            return r1
        L10:
            boolean r2 = r1 instanceof p326pg.t
            if (r2 == 0) goto L17
            pg.t r1 = (p326pg.t) r1
            return r1
        L17:
            pg.t r2 = new pg.t
            r0 = 0
            r2.<init>(r0, r1)
            return r2
    }

    public final void h(java.util.HashMap r7, boolean r8) {
            r6 = this;
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L8:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            pg.a r1 = (p326pg.a) r1
            java.lang.Object r0 = r0.getValue()
            Pg.b r0 = (Pg.b) r0
            int r1 = r1.f68558d
            r2 = 1
            if (r1 != r2) goto L26
            goto L2b
        L26:
            r2 = 2
            if (r1 != r2) goto L8
            if (r8 == 0) goto L8
        L2b:
            r0.get()
            goto L8
        L2f:
            pg.n r6 = r6.f68580e
            monitor-enter(r6)
            java.util.ArrayDeque r7 = r6.f68592b     // Catch: java.lang.Throwable -> L98
            r8 = 0
            if (r7 == 0) goto L3a
            r6.f68592b = r8     // Catch: java.lang.Throwable -> L98
            goto L3b
        L3a:
            r7 = r8
        L3b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto L97
            java.util.Iterator r7 = r7.iterator()
        L42:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r7.next()
            Mg.a r0 = (Mg.a) r0
            r0.getClass()
            monitor-enter(r6)
            java.util.ArrayDeque r1 = r6.f68592b     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L5d
            r1.add(r0)     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5b
            goto L42
        L5b:
            r7 = move-exception
            goto L95
        L5d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5b
            monitor-enter(r6)
            java.util.HashMap r1 = r6.f68591a     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r1 = r1.get(r8)     // Catch: java.lang.Throwable -> L6c
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L6c
            if (r1 != 0) goto L6e
            java.util.Set r1 = java.util.Collections.EMPTY_SET     // Catch: java.lang.Throwable -> L6c
            goto L72
        L6c:
            r7 = move-exception
            goto L93
        L6e:
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L6c
        L72:
            monitor-exit(r6)
            java.util.Iterator r1 = r1.iterator()
        L77:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L42
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            java.util.concurrent.Executor r3 = (java.util.concurrent.Executor) r3
            K3.o r4 = new K3.o
            r5 = 1
            r4.<init>(r2, r5, r0)
            r3.execute(r4)
            goto L77
        L93:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6c
            throw r7
        L95:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L5b
            throw r7
        L97:
            return
        L98:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L98
            throw r7
    }

    public final void i() {
            r9 = this;
            java.util.HashMap r0 = r9.f68576a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L95
            java.lang.Object r1 = r0.next()
            pg.a r1 = (p326pg.a) r1
            java.util.Set<pg.k> r2 = r1.f68557c
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La
            java.lang.Object r3 = r2.next()
            pg.k r3 = (p326pg.k) r3
            int r4 = r3.f68589b
            r5 = 1
            r6 = 2
            if (r4 != r6) goto L30
            r4 = r5
            goto L31
        L30:
            r4 = 0
        L31:
            pg.u<?> r7 = r3.f68588a
            if (r4 == 0) goto L5d
            java.util.HashMap r4 = r9.f68578c
            boolean r8 = r4.containsKey(r7)
            if (r8 != 0) goto L5d
            java.util.Set r3 = java.util.Collections.EMPTY_SET
            java.util.Set r3 = (java.util.Set) r3
            pg.q r5 = new pg.q
            r5.<init>()
            r6 = 0
            r5.f68598b = r6
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
            java.util.Set r6 = java.util.Collections.newSetFromMap(r6)
            r5.f68597a = r6
            java.util.Set<Pg.b<T>> r6 = r5.f68597a
            r6.addAll(r3)
            r4.put(r7, r5)
            goto L1c
        L5d:
            java.util.HashMap r4 = r9.f68577b
            boolean r8 = r4.containsKey(r7)
            if (r8 != 0) goto L1c
            int r3 = r3.f68589b
            if (r3 == r5) goto L79
            if (r3 != r6) goto L6c
            goto L1c
        L6c:
            pg.t r3 = new pg.t
            J3.y r5 = p326pg.t.f68599c
            pg.s r6 = p326pg.t.f68600d
            r3.<init>(r5, r6)
            r4.put(r7, r3)
            goto L1c
        L79:
            pg.r r9 = new pg.r
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsatisfied dependency for component "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L95:
            return
    }

    public final java.util.ArrayList j(java.util.ArrayList r7) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L9:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L51
            java.lang.Object r1 = r7.next()
            pg.a r1 = (p326pg.a) r1
            int r2 = r1.f68559e
            if (r2 != 0) goto L9
            java.util.HashMap r2 = r6.f68576a
            java.lang.Object r2 = r2.get(r1)
            Pg.b r2 = (Pg.b) r2
            java.util.Set<pg.u<? super T>> r1 = r1.f68556b
            java.util.Iterator r1 = r1.iterator()
        L27:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L9
            java.lang.Object r3 = r1.next()
            pg.u r3 = (p326pg.u) r3
            java.util.HashMap r4 = r6.f68577b
            boolean r5 = r4.containsKey(r3)
            if (r5 != 0) goto L3f
            r4.put(r3, r2)
            goto L27
        L3f:
            java.lang.Object r3 = r4.get(r3)
            Pg.b r3 = (Pg.b) r3
            pg.t r3 = (p326pg.t) r3
            K3.l r4 = new K3.l
            r5 = 1
            r4.<init>(r3, r5, r2)
            r0.add(r4)
            goto L27
        L51:
            return r0
    }

    public final java.util.ArrayList k() {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.HashMap r2 = r7.f68576a
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5b
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            pg.a r4 = (p326pg.a) r4
            int r5 = r4.f68559e
            if (r5 != 0) goto L2b
            goto L14
        L2b:
            java.lang.Object r3 = r3.getValue()
            Pg.b r3 = (Pg.b) r3
            java.util.Set<pg.u<? super T>> r4 = r4.f68556b
            java.util.Iterator r4 = r4.iterator()
        L37:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L14
            java.lang.Object r5 = r4.next()
            pg.u r5 = (p326pg.u) r5
            boolean r6 = r1.containsKey(r5)
            if (r6 != 0) goto L51
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            r1.put(r5, r6)
        L51:
            java.lang.Object r5 = r1.get(r5)
            java.util.Set r5 = (java.util.Set) r5
            r5.add(r3)
            goto L37
        L5b:
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L63:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lce
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.util.HashMap r4 = r7.f68578c
            boolean r3 = r4.containsKey(r3)
            if (r3 != 0) goto La5
            java.lang.Object r3 = r2.getKey()
            pg.u r3 = (p326pg.u) r3
            java.lang.Object r2 = r2.getValue()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Set r2 = (java.util.Set) r2
            pg.q r5 = new pg.q
            r5.<init>()
            r6 = 0
            r5.f68598b = r6
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
            java.util.Set r6 = java.util.Collections.newSetFromMap(r6)
            r5.f68597a = r6
            java.util.Set<Pg.b<T>> r6 = r5.f68597a
            r6.addAll(r2)
            r4.put(r3, r5)
            goto L63
        La5:
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r3 = r4.get(r3)
            pg.q r3 = (p326pg.q) r3
            java.lang.Object r2 = r2.getValue()
            java.util.Set r2 = (java.util.Set) r2
            java.util.Iterator r2 = r2.iterator()
        Lb9:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r2.next()
            Pg.b r4 = (Pg.b) r4
            pg.g r5 = new pg.g
            r5.<init>(r3, r4)
            r0.add(r5)
            goto Lb9
        Lce:
            return r0
    }
}
