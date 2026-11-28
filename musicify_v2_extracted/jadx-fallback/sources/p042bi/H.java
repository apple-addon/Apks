package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class H extends p042bi.G {
    public static final void A(java.lang.Iterable r2, java.util.LinkedHashMap r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r2.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.component1()
            java.lang.Object r0 = r0.component2()
            r3.put(r1, r0)
            goto L9
        L21:
            return
    }

    public static java.util.LinkedHashMap B(java.util.Map r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r1)
            return r0
    }

    public static java.lang.Object q(java.lang.Object r2, java.util.Map r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof p042bi.F
            if (r0 == 0) goto L10
            bi.F r3 = (p042bi.F) r3
            java.lang.Object r2 = r3.f0()
            return r2
        L10:
            java.lang.Object r0 = r3.get(r2)
            if (r0 != 0) goto L36
            boolean r3 = r3.containsKey(r2)
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Key "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " is missing in the map."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L36:
            return r0
    }

    public static <K, V> java.util.HashMap<K, V> r(kotlin.Pair<? extends K, ? extends V>... r2) {
            java.util.HashMap r0 = new java.util.HashMap
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            x(r0, r2)
            return r0
    }

    public static <K, V> java.util.Map<K, V> s(kotlin.Pair<? extends K, ? extends V>... r2) {
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            if (r0 <= 0) goto L16
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            x(r0, r2)
            return r0
        L16:
            bi.y r2 = p042bi.y.f36259a
            return r2
    }

    public static java.util.LinkedHashMap t(kotlin.Pair... r2) {
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            x(r0, r2)
            return r0
    }

    public static final java.util.Map u(java.util.LinkedHashMap r2) {
            int r0 = r2.size()
            if (r0 == 0) goto Lf
            r1 = 1
            if (r0 == r1) goto La
            return r2
        La:
            java.util.Map r2 = p042bi.G.p(r2)
            return r2
        Lf:
            bi.y r2 = p042bi.y.f36259a
            return r2
    }

    public static java.util.LinkedHashMap v(java.util.Map r1, java.util.Map r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r1)
            r0.putAll(r2)
            return r0
    }

    public static <K, V> java.util.Map<K, V> w(java.util.Map<? extends K, ? extends V> r1, kotlin.Pair<? extends K, ? extends V> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L10
            java.util.Map r1 = p042bi.G.o(r2)
            return r1
        L10:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r1)
            java.lang.Object r1 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            r0.put(r1, r2)
            return r0
    }

    public static final void x(java.util.HashMap r4, kotlin.Pair[] r5) {
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L19
            r2 = r5[r1]
            java.lang.Object r3 = r2.component1()
            java.lang.Object r2 = r2.component2()
            r4.put(r3, r2)
            int r1 = r1 + 1
            goto L7
        L19:
            return
    }

    public static <K, V> java.util.Map<K, V> y(java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L45
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r1 = r0.size()
            if (r1 == 0) goto L42
            r2 = 1
            if (r1 == r2) goto L26
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r0 = r0.size()
            int r0 = p042bi.G.n(r0)
            r1.<init>(r0)
            A(r3, r1)
            return r1
        L26:
            boolean r1 = r3 instanceof java.util.List
            if (r1 == 0) goto L34
            java.util.List r3 = (java.util.List) r3
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
        L31:
            kotlin.Pair r3 = (kotlin.Pair) r3
            goto L3d
        L34:
            java.util.Iterator r3 = r0.iterator()
            java.lang.Object r3 = r3.next()
            goto L31
        L3d:
            java.util.Map r3 = p042bi.G.o(r3)
            return r3
        L42:
            bi.y r3 = p042bi.y.f36259a
            return r3
        L45:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            A(r3, r0)
            java.util.Map r3 = u(r0)
            return r3
    }

    public static <K, V> java.util.Map<K, V> z(java.util.Map<? extends K, ? extends V> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.size()
            if (r0 == 0) goto L18
            r1 = 1
            if (r0 == r1) goto L13
            java.util.LinkedHashMap r2 = B(r2)
            return r2
        L13:
            java.util.Map r2 = p042bi.G.p(r2)
            return r2
        L18:
            bi.y r2 = p042bi.y.f36259a
            return r2
    }
}
