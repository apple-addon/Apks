package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final p087dj.b a(java.lang.String r2) {
            dj.b r0 = new dj.b
            dj.c r1 = p087dj.i.f56916a
            dj.c r1 = p087dj.i.f56916a
            dj.f r2 = p087dj.f.o(r2)
            r0.<init>(r1, r2)
            return r0
    }

    public static final p087dj.b b(java.lang.String r2) {
            dj.b r0 = new dj.b
            dj.c r1 = p087dj.i.f56916a
            dj.c r1 = p087dj.i.f56918c
            dj.f r2 = p087dj.f.o(r2)
            r0.<init>(r1, r2)
            return r0
    }

    public static final java.util.LinkedHashMap c(java.util.LinkedHashMap r4) {
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r0 = 10
            int r0 = p042bi.p.A(r4, r0)
            int r0 = p042bi.G.n(r0)
            r1 = 16
            if (r0 >= r1) goto L15
            r0 = r1
        L15:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r2)
            java.lang.Object r0 = r3.getFirst()
            java.lang.Object r2 = r3.getSecond()
            r1.put(r0, r2)
            goto L1e
        L43:
            return r1
    }

    public static final p087dj.b d(p087dj.f r3) {
            dj.b r0 = new dj.b
            dj.c r1 = p087dj.i.f56916a
            dj.b r1 = p087dj.i.f56927m
            dj.c r2 = r1.f56893a
            java.lang.String r3 = r3.g()
            dj.f r1 = r1.f()
            java.lang.String r1 = r1.g()
            java.lang.String r3 = r3.concat(r1)
            dj.f r3 = p087dj.f.o(r3)
            r0.<init>(r2, r3)
            return r0
    }

    public static final p087dj.b e(java.lang.String r2) {
            dj.b r0 = new dj.b
            dj.c r1 = p087dj.i.f56916a
            dj.c r1 = p087dj.i.f56917b
            dj.f r2 = p087dj.f.o(r2)
            r0.<init>(r1, r2)
            return r0
    }

    public static final p087dj.b f(p087dj.b r3) {
            dj.b r0 = new dj.b
            dj.c r1 = p087dj.i.f56916a
            dj.c r1 = p087dj.i.f56916a
            dj.f r3 = r3.f()
            java.lang.String r3 = r3.g()
            java.lang.String r2 = "U"
            java.lang.String r3 = r2.concat(r3)
            dj.f r3 = p087dj.f.o(r3)
            r0.<init>(r1, r3)
            return r0
    }
}
