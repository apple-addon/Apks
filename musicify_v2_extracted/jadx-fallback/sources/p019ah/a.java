package p019ah;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p019ah.a f29075a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Map<ah.c.a, p019ah.a.C0335a> f29076b = null;

    /* JADX INFO: renamed from: ah.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0335a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zj.c f29077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p443vg.C6357l f29078b;

        public C0335a(Zj.c r1) {
                r0 = this;
                r0.<init>()
                r0.f29077a = r1
                r1 = 0
                r0.f29078b = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L21
            L3:
                boolean r0 = r3 instanceof p019ah.a.C0335a
                if (r0 != 0) goto L8
                goto L1f
            L8:
                ah.a$a r3 = (p019ah.a.C0335a) r3
                Zj.c r0 = r3.f29077a
                Zj.c r1 = r2.f29077a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L1f
            L15:
                vg.l r2 = r2.f29078b
                vg.l r3 = r3.f29078b
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L21
            L1f:
                r2 = 0
                return r2
            L21:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r1 = this;
                Zj.c r0 = r1.f29077a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                vg.l r1 = r1.f29078b
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Dependency(mutex="
                r0.<init>(r1)
                Zj.c r1 = r2.f29077a
                r0.append(r1)
                java.lang.String r1 = ", subscriber="
                r0.append(r1)
                vg.l r2 = r2.f29078b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            ah.a r0 = new ah.a
            r0.<init>()
            p019ah.a.f29075a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = java.util.Collections.synchronizedMap(r0)
            p019ah.a.f29076b = r0
            return
    }

    public static p019ah.a.C0335a a(ah.c.a r3) {
            java.util.Map<ah.c$a, ah.a$a> r0 = p019ah.a.f29076b
            java.lang.String r1 = "dependencies"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r0.get(r3)
            if (r0 == 0) goto L10
            ah.a$a r0 = (p019ah.a.C0335a) r0
            return r0
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot get dependency "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ". Dependencies should be added at class load time."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final java.lang.Object b(p150gi.c r10) {
            r9 = this;
            boolean r0 = r10 instanceof p019ah.b
            if (r0 == 0) goto L13
            r0 = r10
            ah.b r0 = (p019ah.b) r0
            int r1 = r0.f29087j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29087j = r1
            goto L18
        L13:
            ah.b r0 = new ah.b
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r9 = r0.f29085g
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f29087j
            r2 = 1
            if (r1 == 0) goto L3f
            if (r1 != r2) goto L37
            java.lang.Object r1 = r0.f29084f
            java.util.Map r3 = r0.f29083e
            java.util.Map r3 = (java.util.Map) r3
            Zj.a r4 = r0.f29082d
            ah.c$a r5 = r0.f29081c
            java.util.Iterator r6 = r0.f29080b
            java.util.Map r7 = r0.f29079a
            java.util.Map r7 = (java.util.Map) r7
            p020ai.r.b(r9)
            goto L9a
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            p020ai.r.b(r9)
            java.util.Map<ah.c$a, ah.a$a> r9 = p019ah.a.f29076b
            java.lang.String r1 = "dependencies"
            kotlin.jvm.internal.l.f(r9, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r3 = r9.size()
            int r3 = p042bi.G.n(r3)
            r1.<init>(r3)
            java.util.Set r9 = r9.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r6 = r9
            r3 = r1
        L62:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto Lce
            java.lang.Object r9 = r6.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r1 = r9.getKey()
            java.lang.Object r4 = r9.getKey()
            r5 = r4
            ah.c$a r5 = (ah.c.a) r5
            java.lang.Object r9 = r9.getValue()
            ah.a$a r9 = (p019ah.a.C0335a) r9
            Zj.c r4 = r9.f29077a
            r9 = r3
            java.util.Map r9 = (java.util.Map) r9
            r0.f29079a = r9
            r0.f29080b = r6
            r0.f29081c = r5
            r0.f29082d = r4
            r0.f29083e = r9
            r0.f29084f = r1
            r0.f29087j = r2
            java.lang.Object r9 = r4.a(r0)
            if (r9 != r10) goto L99
            return r10
        L99:
            r7 = r3
        L9a:
            r9 = 0
            java.lang.String r8 = "subscriberName"
            kotlin.jvm.internal.l.g(r5, r8)     // Catch: java.lang.Throwable -> Lc9
            ah.a$a r8 = a(r5)     // Catch: java.lang.Throwable -> Lc9
            vg.l r8 = r8.f29078b     // Catch: java.lang.Throwable -> Lc9
            if (r8 == 0) goto Lb0
            r4.b(r9)
            r3.put(r1, r8)
            r3 = r7
            goto L62
        Lb0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lc9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r1 = "Subscriber "
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lc9
            r0.append(r5)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r1 = " has not been registered."
            r0.append(r1)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lc9
            r10.<init>(r0)     // Catch: java.lang.Throwable -> Lc9
            throw r10     // Catch: java.lang.Throwable -> Lc9
        Lc9:
            r10 = move-exception
            r4.b(r9)
            throw r10
        Lce:
            return r3
    }
}
