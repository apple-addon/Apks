package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements p326pg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<p326pg.u<?>> f68605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set<p326pg.u<?>> f68606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set<p326pg.u<?>> f68607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Set<p326pg.u<?>> f68608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Set<p326pg.u<?>> f68609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Set<java.lang.Class<?>> f68610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p326pg.b f68611g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Mg.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Set<java.lang.Class<?>> f68612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Mg.c f68613b;

        public a(java.util.Set<java.lang.Class<?>> r1, Mg.c r2) {
                r0 = this;
                r0.<init>()
                r0.f68612a = r1
                r0.f68613b = r2
                return
        }
    }

    public v(p326pg.a<?> r12, p326pg.b r13) {
            r11 = this;
            r11.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.Set<pg.k> r5 = r12.f68557c
            java.util.Iterator r5 = r5.iterator()
        L22:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L56
            java.lang.Object r6 = r5.next()
            pg.k r6 = (p326pg.k) r6
            int r7 = r6.f68590c
            if (r7 != 0) goto L34
            r8 = 1
            goto L35
        L34:
            r8 = 0
        L35:
            r9 = 2
            int r10 = r6.f68589b
            pg.u<?> r6 = r6.f68588a
            if (r8 == 0) goto L46
            if (r10 != r9) goto L42
            r3.add(r6)
            goto L22
        L42:
            r0.add(r6)
            goto L22
        L46:
            if (r7 != r9) goto L4c
            r2.add(r6)
            goto L22
        L4c:
            if (r10 != r9) goto L52
            r4.add(r6)
            goto L22
        L52:
            r1.add(r6)
            goto L22
        L56:
            java.util.Set<java.lang.Class<?>> r12 = r12.f68561g
            boolean r5 = r12.isEmpty()
            if (r5 != 0) goto L67
            java.lang.Class<Mg.c> r5 = Mg.c.class
            pg.u r5 = p326pg.u.a(r5)
            r0.add(r5)
        L67:
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            r11.f68605a = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r1)
            r11.f68606b = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r2)
            r11.f68607c = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r3)
            r11.f68608d = r0
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r4)
            r11.f68609e = r0
            r11.f68610f = r12
            r11.f68611g = r13
            return
    }

    @Override // p326pg.b
    public final <T> T a(java.lang.Class<T> r3) {
            r2 = this;
            pg.u r0 = p326pg.u.a(r3)
            java.util.Set<pg.u<?>> r1 = r2.f68605a
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L25
            pg.b r0 = r2.f68611g
            java.lang.Object r0 = r0.a(r3)
            java.lang.Class<Mg.c> r1 = Mg.c.class
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L1b
            return r0
        L1b:
            pg.v$a r3 = new pg.v$a
            java.util.Set<java.lang.Class<?>> r2 = r2.f68610f
            Mg.c r0 = (Mg.c) r0
            r3.<init>(r2, r0)
            return r3
        L25:
            pg.m r2 = new pg.m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to request an undeclared dependency "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // p326pg.b
    public final <T> Pg.b<java.util.Set<T>> b(p326pg.u<T> r3) {
            r2 = this;
            java.util.Set<pg.u<?>> r0 = r2.f68609e
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lf
            pg.b r2 = r2.f68611g
            Pg.b r2 = r2.b(r3)
            return r2
        Lf:
            pg.m r2 = new pg.m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to request an undeclared dependency Provider<Set<"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ">>."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // p326pg.b
    public final <T> java.util.Set<T> c(p326pg.u<T> r3) {
            r2 = this;
            java.util.Set<pg.u<?>> r0 = r2.f68608d
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lf
            pg.b r2 = r2.f68611g
            java.util.Set r2 = r2.c(r3)
            return r2
        Lf:
            pg.m r2 = new pg.m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to request an undeclared dependency Set<"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ">."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // p326pg.b
    public final <T> Pg.b<T> d(p326pg.u<T> r3) {
            r2 = this;
            java.util.Set<pg.u<?>> r0 = r2.f68606b
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lf
            pg.b r2 = r2.f68611g
            Pg.b r2 = r2.d(r3)
            return r2
        Lf:
            pg.m r2 = new pg.m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to request an undeclared dependency Provider<"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ">."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // p326pg.b
    public final <T> T e(p326pg.u<T> r3) {
            r2 = this;
            java.util.Set<pg.u<?>> r0 = r2.f68605a
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lf
            pg.b r2 = r2.f68611g
            java.lang.Object r2 = r2.e(r3)
            return r2
        Lf:
            pg.m r2 = new pg.m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to request an undeclared dependency "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // p326pg.b
    public final <T> Pg.b<T> f(java.lang.Class<T> r1) {
            r0 = this;
            pg.u r1 = p326pg.u.a(r1)
            Pg.b r0 = r0.d(r1)
            return r0
    }

    @Override // p326pg.b
    public final <T> Pg.a<T> g(p326pg.u<T> r3) {
            r2 = this;
            java.util.Set<pg.u<?>> r0 = r2.f68607c
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lf
            pg.b r2 = r2.f68611g
            Pg.a r2 = r2.g(r3)
            return r2
        Lf:
            pg.m r2 = new pg.m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Attempting to request an undeclared dependency Deferred<"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ">."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public final <T> Pg.a<T> h(java.lang.Class<T> r1) {
            r0 = this;
            pg.u r1 = p326pg.u.a(r1)
            Pg.a r0 = r0.g(r1)
            return r0
    }
}
