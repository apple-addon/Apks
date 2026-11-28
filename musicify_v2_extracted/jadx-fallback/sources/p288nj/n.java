package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final java.util.HashSet a(java.lang.Iterable r2) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r2.next()
            nj.l r1 = (p288nj.l) r1
            java.util.Set r1 = r1.e()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            if (r1 != 0) goto L1f
            r2 = 0
            return r2
        L1f:
            p042bi.s.D(r1, r0)
            goto L9
        L23:
            return r0
    }
}
