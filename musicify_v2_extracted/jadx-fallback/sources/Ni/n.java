package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashMap f13522a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Map<p087dj.c, p087dj.c> f13523b = null;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            Ni.n.f13522a = r0
            dj.b r1 = p087dj.i.w
            java.lang.String r2 = "java.util.ArrayList"
            java.lang.String r3 = "java.util.LinkedList"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            java.util.ArrayList r2 = a(r2)
            b(r1, r2)
            dj.b r1 = p087dj.i.f56937x
            java.lang.String r2 = "java.util.LinkedHashSet"
            java.lang.String r3 = "java.util.HashSet"
            java.lang.String r4 = "java.util.TreeSet"
            java.lang.String[] r2 = new java.lang.String[]{r3, r4, r2}
            java.util.ArrayList r2 = a(r2)
            b(r1, r2)
            dj.b r1 = p087dj.i.f56938y
            java.lang.String r2 = "java.util.TreeMap"
            java.lang.String r3 = "java.util.LinkedHashMap"
            java.lang.String r4 = "java.util.HashMap"
            java.lang.String r5 = "java.util.concurrent.ConcurrentHashMap"
            java.lang.String r6 = "java.util.concurrent.ConcurrentSkipListMap"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3, r5, r6}
            java.util.ArrayList r2 = a(r2)
            b(r1, r2)
            dj.c r1 = new dj.c
            java.lang.String r2 = "java.util.function.Function"
            r1.<init>(r2)
            dj.b r2 = new dj.b
            dj.c r3 = r1.b()
            dj.d r1 = r1.f56897a
            dj.f r1 = r1.f()
            r2.<init>(r3, r1)
            java.lang.String r1 = "java.util.function.UnaryOperator"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.util.ArrayList r1 = a(r1)
            b(r2, r1)
            dj.c r1 = new dj.c
            java.lang.String r2 = "java.util.function.BiFunction"
            r1.<init>(r2)
            dj.b r2 = new dj.b
            dj.c r3 = r1.b()
            dj.d r1 = r1.f56897a
            dj.f r1 = r1.f()
            r2.<init>(r3, r1)
            java.lang.String r1 = "java.util.function.BinaryOperator"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.util.ArrayList r1 = a(r1)
            b(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L99:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lc2
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            dj.b r3 = (p087dj.b) r3
            java.lang.Object r2 = r2.getValue()
            dj.b r2 = (p087dj.b) r2
            dj.c r3 = r3.a()
            dj.c r2 = r2.a()
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            r1.add(r4)
            goto L99
        Lc2:
            java.util.Map r0 = p042bi.H.y(r1)
            Ni.n.f13523b = r0
            return
    }

    public static java.util.ArrayList a(java.lang.String... r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.length
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L26
            r3 = r6[r2]
            dj.c r4 = new dj.c
            r4.<init>(r3)
            dj.b r3 = new dj.b
            dj.c r5 = r4.b()
            dj.d r4 = r4.f56897a
            dj.f r4 = r4.f()
            r3.<init>(r5, r4)
            r0.add(r3)
            int r2 = r2 + 1
            goto L8
        L26:
            return r0
    }

    public static void b(p087dj.b r2, java.util.ArrayList r3) {
            java.util.Iterator r3 = r3.iterator()
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r3.next()
            r1 = r0
            dj.b r1 = (p087dj.b) r1
            java.util.LinkedHashMap r1 = Ni.n.f13522a
            r1.put(r0, r2)
            goto L4
        L17:
            return
    }
}
