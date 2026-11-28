package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object[] f59265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f59266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59267c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final hk.C.a f59268a = null;

        static {
                hk.C$a r0 = new hk.C$a
                r0.<init>()
                hk.C.a.f59268a = r0
                return
        }
    }

    public final java.lang.String a() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "$"
            r0.<init>(r1)
            int r1 = r6.f59267c
            int r1 = r1 + 1
            r2 = 0
        Lc:
            if (r2 >= r1) goto L64
            java.lang.Object[] r3 = r6.f59265a
            r3 = r3[r2]
            boolean r4 = r3 instanceof p088dk.e
            if (r4 == 0) goto L50
            dk.e r3 = (p088dk.e) r3
            dk.i r4 = r3.getKind()
            dk.j$b r5 = dk.j.b.f56977a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L3d
            int[] r3 = r6.f59266b
            r3 = r3[r2]
            r4 = -1
            if (r3 == r4) goto L61
            java.lang.String r3 = "["
            r0.append(r3)
            int[] r3 = r6.f59266b
            r3 = r3[r2]
            r0.append(r3)
            java.lang.String r3 = "]"
            r0.append(r3)
            goto L61
        L3d:
            int[] r4 = r6.f59266b
            r4 = r4[r2]
            if (r4 < 0) goto L61
            java.lang.String r5 = "."
            r0.append(r5)
            java.lang.String r3 = r3.e(r4)
            r0.append(r3)
            goto L61
        L50:
            hk.C$a r4 = hk.C.a.f59268a
            if (r3 == r4) goto L61
            java.lang.String r4 = "['"
            r0.append(r4)
            r0.append(r3)
            java.lang.String r3 = "']"
            r0.append(r3)
        L61:
            int r2 = r2 + 1
            goto Lc
        L64:
            java.lang.String r6 = r0.toString()
            return r6
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.a()
            return r0
    }
}
