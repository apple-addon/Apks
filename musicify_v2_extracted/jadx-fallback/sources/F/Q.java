package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object[] f3529a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F.H f3530b = null;

    static {
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            F.Q.f3529a = r1
            F.H r1 = new F.H
            r1.<init>(r0)
            F.Q.f3530b = r1
            return
    }

    public static final void a(int r2, java.util.List r3) {
            int r3 = r3.size()
            if (r2 < 0) goto L9
            if (r2 >= r3) goto L9
            return
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " is out of bounds. The list has "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = " elements."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            E.a.m(r2)
            r2 = 0
            throw r2
    }

    public static final void b(int r2, int r3, java.util.List r4) {
            int r4 = r4.size()
            r0 = 0
            if (r2 > r3) goto L42
            if (r2 < 0) goto L2b
            if (r3 > r4) goto Lc
            return
        Lc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r2.<init>(r1)
            r2.append(r3)
            java.lang.String r3 = ") is more than than the list size ("
            r2.append(r3)
            r2.append(r4)
            r3 = 41
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            E.a.m(r2)
            throw r0
        L2b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "fromIndex ("
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ") is less than 0."
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            E.a.m(r2)
            throw r0
        L42:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "Indices are out of order. fromIndex ("
            r4.<init>(r1)
            r4.append(r2)
            java.lang.String r2 = ") is greater than toIndex ("
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = ")."
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            E.a.l(r2)
            throw r0
    }
}
