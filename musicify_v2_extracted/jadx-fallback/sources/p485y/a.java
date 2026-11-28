package p485y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p485y.a f84174b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashSet<java.lang.Integer> f84175a;

    static {
            r0 = 7
            r1 = 8
            int[] r1 = new int[r1]
            r1 = {x001a: FILL_ARRAY_DATA , data: [0, 1, 2, 3, 4, 5, 6, 7} // fill-array
            y.a r2 = new y.a
            r2.<init>(r1)
            p485y.a.f84174b = r2
            int[] r0 = new int[r0]
            r0 = {x002e: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6, 7} // fill-array
            y.a r1 = new y.a
            r1.<init>(r0)
            return
    }

    public a(int[] r5) {
            r4 = this;
            r4.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r4.f84175a = r0
            int r0 = r5.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L1c
            r2 = r5[r1]
            java.util.HashSet<java.lang.Integer> r3 = r4.f84175a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.add(r2)
            int r1 = r1 + 1
            goto Lc
        L1c:
            return
    }
}
