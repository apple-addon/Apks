package Lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.e<Lc.g.a, java.lang.Object> f11666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.g.b f11667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f11668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f11669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11671f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Lc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.g.b f11672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Class<?> f11674c;

        public a(Lc.g.b r1) {
                r0 = this;
                r0.<init>()
                r0.f11672a = r1
                return
        }

        @Override // Lc.i
        public final void a() {
                r1 = this;
                Lc.g$b r0 = r1.f11672a
                r0.A(r1)
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof Lc.g.a
                r1 = 0
                if (r0 == 0) goto L15
                Lc.g$a r4 = (Lc.g.a) r4
                int r0 = r3.f11673b
                int r2 = r4.f11673b
                if (r0 != r2) goto L15
                java.lang.Class<?> r3 = r3.f11674c
                java.lang.Class<?> r4 = r4.f11674c
                if (r3 != r4) goto L15
                r3 = 1
                return r3
            L15:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f11673b
                int r0 = r0 * 31
                java.lang.Class<?> r1 = r1.f11674c
                if (r1 == 0) goto Ld
                int r1 = r1.hashCode()
                goto Le
            Ld:
                r1 = 0
            Le:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Key{size="
                r0.<init>(r1)
                int r1 = r2.f11673b
                r0.append(r1)
                java.lang.String r1 = "array="
                r0.append(r1)
                java.lang.Class<?> r2 = r2.f11674c
                r0.append(r2)
                r2 = 125(0x7d, float:1.75E-43)
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends I.Q0 {
        public final Lc.i C() {
                r1 = this;
                Lc.g$a r0 = new Lc.g$a
                r0.<init>(r1)
                return r0
        }
    }

    public g(int r3) {
            r2 = this;
            r2.<init>()
            Lc.e r0 = new Lc.e
            r0.<init>()
            r2.f11666a = r0
            Lc.g$b r0 = new Lc.g$b
            r1 = 1
            r0.<init>(r1)
            r2.f11667b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f11668c = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f11669d = r0
            r2.f11670e = r3
            return
    }

    public final synchronized void a() {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            r1.c(r0)     // Catch: java.lang.Throwable -> L7
            monitor-exit(r1)
            return
        L7:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    public final void b(int r3, java.lang.Class<?> r4) {
            r2 = this;
            java.util.NavigableMap r4 = r2.g(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r4.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L30
            int r2 = r0.intValue()
            r1 = 1
            if (r2 != r1) goto L1f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r4.remove(r2)
            return
        L1f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            int r3 = r0.intValue()
            int r3 = r3 - r1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.put(r2, r3)
            return
        L30:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Tried to decrement empty size, size: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ", this: "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r4.<init>(r2)
            throw r4
    }

    public final void c(int r6) {
            r5 = this;
        L0:
            int r0 = r5.f11671f
            if (r0 <= r6) goto L3d
            Lc.e<Lc.g$a, java.lang.Object> r0 = r5.f11666a
            java.lang.Object r0 = r0.c()
            P0.o.g(r0)
            java.lang.Class r1 = r0.getClass()
            Lc.a r1 = r5.e(r1)
            int r2 = r5.f11671f
            int r3 = r1.b(r0)
            int r4 = r1.a()
            int r4 = r4 * r3
            int r2 = r2 - r4
            r5.f11671f = r2
            int r2 = r1.b(r0)
            java.lang.Class r3 = r0.getClass()
            r5.b(r2, r3)
            java.lang.String r2 = r1.getTag()
            r3 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L0
            r1.b(r0)
            goto L0
        L3d:
            return
    }

    public final synchronized <T> T d(int r4, java.lang.Class<T> r5) {
            r3 = this;
            monitor-enter(r3)
            java.util.NavigableMap r0 = r3.g(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch: java.lang.Throwable -> L41
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L43
            int r1 = r3.f11671f     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L24
            int r2 = r3.f11670e     // Catch: java.lang.Throwable -> L41
            int r2 = r2 / r1
            r1 = 2
            if (r2 < r1) goto L1c
            goto L24
        L1c:
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L41
            int r2 = r4 * 8
            if (r1 > r2) goto L43
        L24:
            Lc.g$b r4 = r3.f11667b     // Catch: java.lang.Throwable -> L41
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = r4.f6668a     // Catch: java.lang.Throwable -> L41
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L41
            Lc.i r1 = (Lc.i) r1     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L3a
            Lc.i r1 = r4.C()     // Catch: java.lang.Throwable -> L41
        L3a:
            Lc.g$a r1 = (Lc.g.a) r1     // Catch: java.lang.Throwable -> L41
            r1.f11673b = r0     // Catch: java.lang.Throwable -> L41
            r1.f11674c = r5     // Catch: java.lang.Throwable -> L41
            goto L5b
        L41:
            r4 = move-exception
            goto L61
        L43:
            Lc.g$b r0 = r3.f11667b     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = r0.f6668a     // Catch: java.lang.Throwable -> L41
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L41
            java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L41
            Lc.i r1 = (Lc.i) r1     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L55
            Lc.i r1 = r0.C()     // Catch: java.lang.Throwable -> L41
        L55:
            Lc.g$a r1 = (Lc.g.a) r1     // Catch: java.lang.Throwable -> L41
            r1.f11673b = r4     // Catch: java.lang.Throwable -> L41
            r1.f11674c = r5     // Catch: java.lang.Throwable -> L41
        L5b:
            java.lang.Object r4 = r3.f(r1, r5)     // Catch: java.lang.Throwable -> L41
            monitor-exit(r3)
            return r4
        L61:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L41
            throw r4
    }

    public final <T> Lc.a<T> e(java.lang.Class<T> r2) {
            r1 = this;
            java.util.HashMap r1 = r1.f11669d
            java.lang.Object r0 = r1.get(r2)
            Lc.a r0 = (Lc.a) r0
            if (r0 != 0) goto L39
            java.lang.Class<int[]> r0 = int[].class
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L18
            Lc.f r0 = new Lc.f
            r0.<init>()
            goto L25
        L18:
            java.lang.Class<byte[]> r0 = byte[].class
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L29
            Lc.d r0 = new Lc.d
            r0.<init>()
        L25:
            r1.put(r2, r0)
            return r0
        L29:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r0 = "No array pool found for: "
            java.lang.String r2 = r0.concat(r2)
            r1.<init>(r2)
            throw r1
        L39:
            return r0
    }

    public final <T> T f(Lc.g.a r6, java.lang.Class<T> r7) {
            r5 = this;
            Lc.a r0 = r5.e(r7)
            Lc.e<Lc.g$a, java.lang.Object> r1 = r5.f11666a
            java.lang.Object r1 = r1.a(r6)
            if (r1 == 0) goto L21
            int r2 = r5.f11671f
            int r3 = r0.b(r1)
            int r4 = r0.a()
            int r4 = r4 * r3
            int r2 = r2 - r4
            r5.f11671f = r2
            int r2 = r0.b(r1)
            r5.b(r2, r7)
        L21:
            if (r1 != 0) goto L32
            java.lang.String r5 = r0.getTag()
            r7 = 2
            android.util.Log.isLoggable(r5, r7)
            int r5 = r6.f11673b
            java.lang.Object r5 = r0.newArray(r5)
            return r5
        L32:
            return r1
    }

    public final java.util.NavigableMap<java.lang.Integer, java.lang.Integer> g(java.lang.Class<?> r2) {
            r1 = this;
            java.util.HashMap r1 = r1.f11668c
            java.lang.Object r0 = r1.get(r2)
            java.util.NavigableMap r0 = (java.util.NavigableMap) r0
            if (r0 != 0) goto L12
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.put(r2, r0)
        L12:
            return r0
    }

    public final synchronized <T> void h(T r6) {
            r5 = this;
            monitor-enter(r5)
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Throwable -> L67
            Lc.a r1 = r5.e(r0)     // Catch: java.lang.Throwable -> L67
            int r2 = r1.b(r6)     // Catch: java.lang.Throwable -> L67
            int r1 = r1.a()     // Catch: java.lang.Throwable -> L67
            int r1 = r1 * r2
            int r3 = r5.f11670e     // Catch: java.lang.Throwable -> L67
            int r3 = r3 / 2
            if (r1 > r3) goto L69
            Lc.g$b r3 = r5.f11667b     // Catch: java.lang.Throwable -> L67
            java.lang.Object r4 = r3.f6668a     // Catch: java.lang.Throwable -> L67
            java.util.ArrayDeque r4 = (java.util.ArrayDeque) r4     // Catch: java.lang.Throwable -> L67
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L67
            Lc.i r4 = (Lc.i) r4     // Catch: java.lang.Throwable -> L67
            if (r4 != 0) goto L2a
            Lc.i r4 = r3.C()     // Catch: java.lang.Throwable -> L67
        L2a:
            Lc.g$a r4 = (Lc.g.a) r4     // Catch: java.lang.Throwable -> L67
            r4.f11673b = r2     // Catch: java.lang.Throwable -> L67
            r4.f11674c = r0     // Catch: java.lang.Throwable -> L67
            Lc.e<Lc.g$a, java.lang.Object> r2 = r5.f11666a     // Catch: java.lang.Throwable -> L67
            r2.b(r4, r6)     // Catch: java.lang.Throwable -> L67
            java.util.NavigableMap r6 = r5.g(r0)     // Catch: java.lang.Throwable -> L67
            int r0 = r4.f11673b     // Catch: java.lang.Throwable -> L67
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r6.get(r0)     // Catch: java.lang.Throwable -> L67
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L67
            int r2 = r4.f11673b     // Catch: java.lang.Throwable -> L67
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L67
            r3 = 1
            if (r0 != 0) goto L4f
            goto L54
        L4f:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L67
            int r3 = r3 + r0
        L54:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L67
            r6.put(r2, r0)     // Catch: java.lang.Throwable -> L67
            int r6 = r5.f11671f     // Catch: java.lang.Throwable -> L67
            int r6 = r6 + r1
            r5.f11671f = r6     // Catch: java.lang.Throwable -> L67
            int r6 = r5.f11670e     // Catch: java.lang.Throwable -> L67
            r5.c(r6)     // Catch: java.lang.Throwable -> L67
            monitor-exit(r5)
            return
        L67:
            r6 = move-exception
            goto L6b
        L69:
            monitor-exit(r5)
            return
        L6b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L67
            throw r6
    }
}
