package Cj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final <T> java.util.Collection<T> a(java.util.Collection<? extends T> r1, java.util.Collection<? extends T> r2) {
            java.lang.String r0 = "collection"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc
            return r1
        Lc:
            if (r1 != 0) goto Lf
            return r2
        Lf:
            boolean r0 = r1 instanceof java.util.LinkedHashSet
            if (r0 == 0) goto L1a
            r0 = r1
            java.util.LinkedHashSet r0 = (java.util.LinkedHashSet) r0
            r0.addAll(r2)
            return r1
        L1a:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>(r1)
            r0.addAll(r2)
            return r0
    }

    public static final Dj.d b(java.util.ArrayList r4) {
            Dj.d r0 = new Dj.d
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r4.next()
            r2 = r1
            nj.l r2 = (p288nj.l) r2
            if (r2 == 0) goto L9
            nj.l$b r3 = nj.l.b.f66134b
            if (r2 == r3) goto L9
            r0.add(r1)
            goto L9
        L20:
            return r0
    }
}
