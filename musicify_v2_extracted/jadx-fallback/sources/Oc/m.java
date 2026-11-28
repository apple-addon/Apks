package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Oc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.util.List<Oc.l>> f14959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile java.util.Map<java.lang.String, java.lang.String> f14960c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final java.util.Map<java.lang.String, java.util.List<Oc.l>> f14961a = null;

        static {
                java.lang.String r0 = "http.agent"
                java.lang.String r0 = java.lang.System.getProperty(r0)
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 == 0) goto Ld
                goto L3d
            Ld:
                int r1 = r0.length()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                int r3 = r0.length()
                r2.<init>(r3)
                r3 = 0
            L1b:
                if (r3 >= r1) goto L39
                char r4 = r0.charAt(r3)
                r5 = 31
                if (r4 > r5) goto L29
                r5 = 9
                if (r4 != r5) goto L31
            L29:
                r5 = 127(0x7f, float:1.78E-43)
                if (r4 >= r5) goto L31
                r2.append(r4)
                goto L36
            L31:
                r4 = 63
                r2.append(r4)
            L36:
                int r3 = r3 + 1
                goto L1b
            L39:
                java.lang.String r0 = r2.toString()
            L3d:
                java.util.HashMap r1 = new java.util.HashMap
                r2 = 2
                r1.<init>(r2)
                boolean r2 = android.text.TextUtils.isEmpty(r0)
                if (r2 != 0) goto L57
                Oc.m$b r2 = new Oc.m$b
                r2.<init>(r0)
                java.util.List r0 = java.util.Collections.singletonList(r2)
                java.lang.String r2 = "User-Agent"
                r1.put(r2, r0)
            L57:
                java.util.Map r0 = java.util.Collections.unmodifiableMap(r1)
                Oc.m.a.f14961a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f14962a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f14962a = r1
                return
        }

        @Override // Oc.l
        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.f14962a
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof Oc.m.b
                if (r0 == 0) goto Lf
                Oc.m$b r2 = (Oc.m.b) r2
                java.lang.String r1 = r1.f14962a
                java.lang.String r2 = r2.f14962a
                boolean r1 = r1.equals(r2)
                return r1
            Lf:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f14962a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "StringHeaderFactory{value='"
                r0.<init>(r1)
                java.lang.String r2 = r2.f14962a
                java.lang.String r1 = "'}"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    public m(java.util.Map<java.lang.String, java.util.List<Oc.l>> r1) {
            r0 = this;
            r0.<init>()
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            r0.f14959b = r1
            return
    }

    public final java.util.HashMap a() {
            r8 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Map<java.lang.String, java.util.List<Oc.l>> r8 = r8.f14959b
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        Lf:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L62
            java.lang.Object r1 = r8.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r4 = r2.size()
            r5 = 0
        L2b:
            if (r5 >= r4) goto L50
            java.lang.Object r6 = r2.get(r5)
            Oc.l r6 = (Oc.l) r6
            java.lang.String r6 = r6.a()
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L4d
            r3.append(r6)
            int r6 = r2.size()
            int r6 = r6 + (-1)
            if (r5 == r6) goto L4d
            r6 = 44
            r3.append(r6)
        L4d:
            int r5 = r5 + 1
            goto L2b
        L50:
            java.lang.String r2 = r3.toString()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Lf
            java.lang.Object r1 = r1.getKey()
            r0.put(r1, r2)
            goto Lf
        L62:
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> b() {
            r1 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.f14960c
            if (r0 != 0) goto L1a
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.f14960c     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L16
            java.util.HashMap r0 = r1.a()     // Catch: java.lang.Throwable -> L14
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)     // Catch: java.lang.Throwable -> L14
            r1.f14960c = r0     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r0 = move-exception
            goto L18
        L16:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
            goto L1a
        L18:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
            throw r0
        L1a:
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.f14960c
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Oc.m
            if (r0 == 0) goto Lf
            Oc.m r2 = (Oc.m) r2
            java.util.Map<java.lang.String, java.util.List<Oc.l>> r1 = r1.f14959b
            java.util.Map<java.lang.String, java.util.List<Oc.l>> r2 = r2.f14959b
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.List<Oc.l>> r0 = r0.f14959b
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LazyHeaders{headers="
            r0.<init>(r1)
            java.util.Map<java.lang.String, java.util.List<Oc.l>> r2 = r2.f14959b
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
