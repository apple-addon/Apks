package Ni;

/* JADX INFO: renamed from: Ni.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1682h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f13514a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.LinkedHashMap f13515b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Set<p087dj.c> f13516c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.Set<p087dj.f> f13517d = null;

    static {
            dj.d r0 = Bi.s.a.f1532j
            java.lang.String r1 = "name"
            dj.f r1 = p087dj.f.o(r1)
            dj.d r1 = r0.a(r1)
            dj.c r1 = r1.g()
            dj.f r2 = Bi.s.f1480d
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r2)
            java.lang.String r1 = "ordinal"
            dj.f r2 = p087dj.f.o(r1)
            dj.d r0 = r0.a(r2)
            dj.c r0 = r0.g()
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            dj.c r0 = Bi.s.a.f1495C
            java.lang.String r1 = "size"
            dj.f r2 = p087dj.f.o(r1)
            dj.c r0 = r0.a(r2)
            dj.f r2 = p087dj.f.o(r1)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r0, r2)
            dj.c r0 = Bi.s.a.f1499G
            dj.f r2 = p087dj.f.o(r1)
            dj.c r2 = r0.a(r2)
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r2, r1)
            dj.d r1 = Bi.s.a.f1527e
            java.lang.String r2 = "length"
            dj.f r7 = p087dj.f.o(r2)
            dj.d r1 = r1.a(r7)
            dj.c r1 = r1.g()
            dj.f r2 = p087dj.f.o(r2)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r1, r2)
            java.lang.String r1 = "keys"
            dj.f r1 = p087dj.f.o(r1)
            dj.c r1 = r0.a(r1)
            java.lang.String r2 = "keySet"
            dj.f r2 = p087dj.f.o(r2)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r1, r2)
            java.lang.String r1 = "values"
            dj.f r2 = p087dj.f.o(r1)
            dj.c r2 = r0.a(r2)
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r2, r1)
            java.lang.String r1 = "entries"
            dj.f r1 = p087dj.f.o(r1)
            dj.c r0 = r0.a(r1)
            java.lang.String r1 = "entrySet"
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r3, r4, r5, r6, r7, r8, r9, r10}
            java.util.Map r0 = p042bi.H.s(r0)
            Ni.C1682h.f13514a = r0
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        Lcb:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lf0
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Object r5 = r3.getKey()
            dj.c r5 = (p087dj.c) r5
            dj.d r5 = r5.f56897a
            dj.f r5 = r5.f()
            java.lang.Object r3 = r3.getValue()
            r4.<init>(r5, r3)
            r1.add(r4)
            goto Lcb
        Lf0:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        Lf9:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L125
            java.lang.Object r3 = r1.next()
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.getSecond()
            dj.f r4 = (p087dj.f) r4
            java.lang.Object r5 = r0.get(r4)
            if (r5 != 0) goto L119
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0.put(r4, r5)
        L119:
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r3 = r3.getFirst()
            dj.f r3 = (p087dj.f) r3
            r5.add(r3)
            goto Lf9
        L125:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r3 = r0.size()
            int r3 = p042bi.G.n(r3)
            r1.<init>(r3)
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L13c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L15a
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.U(r3)
            r1.put(r4, r3)
            goto L13c
        L15a:
            Ni.C1682h.f13515b = r1
            java.lang.Object r0 = Ni.C1682h.f13514a
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L16b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L19e
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r4 = Di.c.f2901a
            java.lang.Object r4 = r3.getKey()
            dj.c r4 = (p087dj.c) r4
            dj.c r4 = r4.b()
            dj.d r4 = r4.f56897a
            dj.b r4 = Di.c.f(r4)
            kotlin.jvm.internal.l.d(r4)
            dj.c r4 = r4.a()
            java.lang.Object r3 = r3.getValue()
            dj.f r3 = (p087dj.f) r3
            dj.c r3 = r4.a(r3)
            r1.add(r3)
            goto L16b
        L19e:
            java.lang.Object r0 = Ni.C1682h.f13514a
            java.util.Set r0 = r0.keySet()
            Ni.C1682h.f13516c = r0
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L1b5:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1cb
            java.lang.Object r2 = r0.next()
            dj.c r2 = (p087dj.c) r2
            dj.d r2 = r2.f56897a
            dj.f r2 = r2.f()
            r1.add(r2)
            goto L1b5
        L1cb:
            java.util.Set r0 = p042bi.v.R0(r1)
            Ni.C1682h.f13517d = r0
            return
    }
}
