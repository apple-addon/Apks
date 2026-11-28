package Y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final Y2.f a(Y2.c.b<? extends java.lang.Object>... r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.length
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L1c
            r4 = r6[r3]
            r4.getClass()
            kotlin.Pair r4 = new kotlin.Pair
            r5 = 0
            r4.<init>(r5, r5)
            r0.add(r4)
            int r3 = r3 + 1
            goto L9
        L1c:
            kotlin.Pair[] r6 = new kotlin.Pair[r2]
            java.lang.Object[] r6 = r0.toArray(r6)
            kotlin.Pair[] r6 = (kotlin.Pair[]) r6
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            kotlin.Pair[] r6 = (kotlin.Pair[]) r6
            java.util.LinkedHashMap r6 = p042bi.H.t(r6)
            Y2.f r0 = new Y2.f
            r0.<init>(r6)
            return r0
    }
}
