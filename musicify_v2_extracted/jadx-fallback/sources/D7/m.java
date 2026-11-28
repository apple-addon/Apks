package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f2709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f2710b;

        public a(K r1) {
                r0 = this;
                r0.<init>()
                r0.f2709a = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f2710b = r1
                return
        }
    }

    public static java.util.LinkedHashMap a(java.util.LinkedHashMap r4, p308oi.p r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4f
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            D7.s r2 = (D7.s) r2
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L3f
            java.lang.Object r3 = p042bi.v.m0(r0)
            D7.m$a r3 = (D7.m.a) r3
            if (r3 == 0) goto L30
            K r3 = r3.f2709a
            goto L31
        L30:
            r3 = 0
        L31:
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L3f
            D7.m$a r3 = new D7.m$a
            r3.<init>(r1)
            r0.add(r3)
        L3f:
            java.lang.Object r1 = p042bi.v.m0(r0)
            D7.m$a r1 = (D7.m.a) r1
            if (r1 == 0) goto Ld
            java.util.ArrayList r1 = r1.f2710b
            if (r1 == 0) goto Ld
            r1.add(r2)
            goto Ld
        L4f:
            r4 = 10
            int r4 = p042bi.p.A(r0, r4)
            int r4 = p042bi.G.n(r4)
            r1 = 16
            if (r4 >= r1) goto L5e
            r4 = r1
        L5e:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r4)
            java.util.Iterator r4 = r0.iterator()
        L67:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r4.next()
            D7.m$a r0 = (D7.m.a) r0
            java.util.ArrayList r2 = r0.f2710b
            java.lang.Object r2 = p042bi.v.b0(r2)
            java.util.ArrayList r3 = r0.f2710b
            K r0 = r0.f2709a
            java.lang.Object r0 = r5.invoke(r0, r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r0)
            java.lang.Object r0 = r3.getFirst()
            java.lang.Object r2 = r3.getSecond()
            r1.put(r0, r2)
            goto L67
        L92:
            return r1
    }
}
