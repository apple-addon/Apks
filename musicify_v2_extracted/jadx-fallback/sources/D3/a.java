package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2541a;

    public a(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f2541a = r1
            return
    }

    public static D3.a a(C3.K r6) {
            r0 = 2
            r6.O(r0)
            int r0 = r6.A()
            int r1 = r0 >> 1
            r0 = r0 & 1
            r2 = 5
            int r0 = r0 << r2
            int r6 = r6.A()
            int r6 = r6 >> 3
            r6 = r6 & 31
            r6 = r6 | r0
            r0 = 4
            r3 = 10
            if (r1 == r0) goto L34
            if (r1 == r2) goto L34
            r0 = 7
            if (r1 == r0) goto L34
            r0 = 8
            if (r1 != r0) goto L26
            goto L34
        L26:
            r0 = 9
            if (r1 != r0) goto L2d
            java.lang.String r0 = "dvav"
            goto L36
        L2d:
            if (r1 != r3) goto L32
            java.lang.String r0 = "dav1"
            goto L36
        L32:
            r6 = 0
            return r6
        L34:
            java.lang.String r0 = "dvhe"
        L36:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r2 = "."
            java.lang.String r4 = ".0"
            if (r1 >= r3) goto L42
            r5 = r4
            goto L43
        L42:
            r5 = r2
        L43:
            r0.append(r5)
            r0.append(r1)
            if (r6 >= r3) goto L4c
            r2 = r4
        L4c:
            java.lang.String r6 = C3.c0.a(r6, r2, r0)
            D3.a r0 = new D3.a
            r0.<init>(r6)
            return r0
    }
}
