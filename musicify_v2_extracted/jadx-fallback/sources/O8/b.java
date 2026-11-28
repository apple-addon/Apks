package O8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.r f14797a = null;

    static {
            O.d r0 = new O.d
            r1 = 1
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            O8.b.f14797a = r0
            return
    }

    public static java.io.Serializable a(gk.l r4) {
            boolean r0 = r4 instanceof gk.w
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r4 instanceof gk.B
            if (r0 == 0) goto L6f
            gk.B r4 = (gk.B) r4
            boolean r0 = r4.f()
            if (r0 == 0) goto L17
            java.lang.String r4 = r4.d()
            return r4
        L17:
            java.lang.Boolean r0 = gk.m.f(r4)
            if (r0 == 0) goto L26
            boolean r4 = gk.m.e(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L26:
            java.lang.Integer r0 = gk.m.i(r4)
            if (r0 == 0) goto L35
            int r4 = gk.m.h(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L35:
            java.lang.Long r0 = gk.m.n(r4)
            if (r0 == 0) goto L44
            long r0 = gk.m.m(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            return r4
        L44:
            java.lang.String r0 = r4.d()
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            boolean r2 = Gj.v.n(r0)     // Catch: java.lang.NumberFormatException -> L5b
            if (r2 == 0) goto L5b
            double r2 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.NumberFormatException -> L5b
            java.lang.Double r1 = java.lang.Double.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L5b
        L5b:
            if (r1 == 0) goto L6a
            java.lang.String r4 = r4.d()
            double r0 = java.lang.Double.parseDouble(r4)
            java.lang.Double r4 = java.lang.Double.valueOf(r0)
            return r4
        L6a:
            java.lang.String r4 = r4.toString()
            return r4
        L6f:
            boolean r0 = r4 instanceof gk.C5006d
            if (r0 == 0) goto L99
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L84:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L98
            java.lang.Object r1 = r4.next()
            gk.l r1 = (gk.l) r1
            java.io.Serializable r1 = a(r1)
            r0.add(r1)
            goto L84
        L98:
            return r0
        L99:
            boolean r0 = r4 instanceof gk.y
            if (r0 == 0) goto Ld1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            gk.y r4 = (gk.y) r4
            java.util.Map<java.lang.String, gk.l> r4 = r4.f58943a
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        Lb0:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Ld0
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            gk.l r1 = (gk.l) r1
            java.io.Serializable r1 = a(r1)
            r0.put(r2, r1)
            goto Lb0
        Ld0:
            return r0
        Ld1:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }

    public static gk.l b(java.lang.Object r5) {
            if (r5 != 0) goto L5
            gk.w r5 = gk.w.INSTANCE
            return r5
        L5:
            boolean r0 = r5 instanceof N8.c
            gk.r r1 = O8.b.f14797a
            if (r0 == 0) goto L16
            N8.c$c r0 = N8.c.Companion
            bk.c r0 = r0.serializer()
            gk.l r5 = r1.c(r0, r5)
            return r5
        L16:
            boolean r0 = r5 instanceof N8.c.d
            if (r0 == 0) goto L25
            N8.c$d$b r0 = N8.c.d.Companion
            bk.c r0 = r0.serializer()
            gk.l r5 = r1.c(r0, r5)
            return r5
        L25:
            boolean r0 = r5 instanceof java.util.Map
            if (r0 == 0) goto L61
            gk.z r0 = new gk.z
            r0.<init>()
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L38:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            if (r2 == 0) goto L38
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L38
            gk.l r1 = b(r1)
            r0.b(r1, r2)
            goto L38
        L5c:
            gk.y r5 = r0.a()
            return r5
        L61:
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L87
            gk.e r0 = new gk.e
            r0.<init>()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L70:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L82
            java.lang.Object r1 = r5.next()
            gk.l r1 = b(r1)
            r0.a(r1)
            goto L70
        L82:
            gk.d r5 = r0.b()
            return r5
        L87:
            boolean r0 = r5 instanceof java.lang.Object[]
            if (r0 == 0) goto La7
            gk.e r0 = new gk.e
            r0.<init>()
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            int r1 = r5.length
            r2 = 0
        L94:
            if (r2 >= r1) goto La2
            r3 = r5[r2]
            gk.l r3 = b(r3)
            r0.a(r3)
            int r2 = r2 + 1
            goto L94
        La2:
            gk.d r5 = r0.b()
            return r5
        La7:
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto Ld1
            r0 = r5
            java.lang.Double r0 = (java.lang.Double) r0
            java.lang.Number r5 = (java.lang.Number) r5
            double r1 = r5.doubleValue()
            long r1 = (long) r1
            double r1 = (double) r1
            double r3 = r0.doubleValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lcc
            double r0 = r5.doubleValue()
            long r0 = (long) r0
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            gk.B r5 = gk.m.b(r5)
            return r5
        Lcc:
            gk.B r5 = gk.m.b(r5)
            return r5
        Ld1:
            boolean r0 = r5 instanceof java.lang.Number
            if (r0 == 0) goto Ldc
            java.lang.Number r5 = (java.lang.Number) r5
            gk.B r5 = gk.m.b(r5)
            return r5
        Ldc:
            boolean r0 = r5 instanceof java.lang.Boolean
            if (r0 == 0) goto Le7
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            gk.B r5 = gk.m.a(r5)
            return r5
        Le7:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto Lf2
            java.lang.String r5 = (java.lang.String) r5
            gk.B r5 = gk.m.c(r5)
            return r5
        Lf2:
            java.lang.String r5 = r5.toString()
            gk.B r5 = gk.m.c(r5)
            return r5
    }

    public static final java.util.HashMap<java.lang.String, java.lang.Object> c(java.lang.String r3) {
            java.lang.String r0 = "jsonString"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L49
            gk.l r3 = r0.e(r3)     // Catch: java.lang.Exception -> L49
            boolean r0 = r3 instanceof gk.y     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L43
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Exception -> L49
            r0.<init>()     // Catch: java.lang.Exception -> L49
            gk.y r3 = (gk.y) r3     // Catch: java.lang.Exception -> L49
            java.util.Map<java.lang.String, gk.l> r3 = r3.f58943a     // Catch: java.lang.Exception -> L49
            java.util.Set r3 = r3.entrySet()     // Catch: java.lang.Exception -> L49
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Exception -> L49
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Exception -> L49
        L22:
            boolean r1 = r3.hasNext()     // Catch: java.lang.Exception -> L49
            if (r1 == 0) goto L42
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Exception -> L49
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Exception -> L49
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Exception -> L49
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L49
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Exception -> L49
            gk.l r1 = (gk.l) r1     // Catch: java.lang.Exception -> L49
            java.io.Serializable r1 = a(r1)     // Catch: java.lang.Exception -> L49
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L49
            goto L22
        L42:
            return r0
        L43:
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Exception -> L49
            r3.<init>()     // Catch: java.lang.Exception -> L49
            return r3
        L49:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            return r3
    }

    public static final java.lang.String d(java.util.HashMap r2) {
            java.lang.String r0 = "obj"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.l r2 = b(r2)
            gk.r r0 = O8.b.f14797a
            r0.getClass()
            gk.l$a r1 = gk.l.Companion
            bk.c r1 = r1.serializer()
            java.lang.String r2 = r0.d(r1, r2)
            return r2
    }
}
