package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f11391d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p450w4.e f11392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11394c;

    static {
            r0 = 7
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [8, 13, 11, 2, 0, 1, 7} // fill-array
            L3.d.f11391d = r0
            return
    }

    public static void a(int r3, java.util.ArrayList r4) {
            int[] r0 = L3.d.f11391d
            r1 = 7
            r2 = 0
            int r0 = Yf.b.l1(r3, r0, r2, r1)
            r1 = -1
            if (r0 == r1) goto L1d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L16
            goto L1d
        L16:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.add(r3)
        L1d:
            return
    }

    public final p509z3.r b(p509z3.r r3) {
            r2 = this;
            boolean r0 = r2.f11393b
            if (r0 == 0) goto L4d
            w4.e r0 = r2.f11392a
            boolean r0 = r0.a(r3)
            if (r0 == 0) goto L4d
            z3.r$a r0 = r3.a()
            java.lang.String r1 = "application/x-media3-cues"
            java.lang.String r1 = p509z3.A.n(r1)
            r0.f86959n = r1
            w4.e r2 = r2.f11392a
            int r2 = r2.b(r3)
            r0.f86937L = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r1 = r3.f86915o
            r2.append(r1)
            java.lang.String r3 = r3.f86912k
            if (r3 == 0) goto L35
            java.lang.String r1 = " "
            java.lang.String r3 = r1.concat(r3)
            goto L37
        L35:
            java.lang.String r3 = ""
        L37:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.f86956j = r2
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r0.f86964s = r2
            z3.r r2 = new z3.r
            r2.<init>(r0)
            return r2
        L4d:
            return r3
    }
}
