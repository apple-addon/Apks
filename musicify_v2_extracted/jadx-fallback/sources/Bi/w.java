package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Set<p087dj.f> f1548a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<p087dj.f> f1549b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.b, p087dj.b> f1550c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.b, p087dj.b> f1551d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.LinkedHashSet f1552e = null;

    static {
            Bi.v[] r0 = Bi.v.values()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            int r2 = r0.length
            r3 = 0
            r4 = r3
        Ld:
            if (r4 >= r2) goto L1b
            r5 = r0[r4]
            dj.f r5 = r5.g()
            r1.add(r5)
            int r4 = r4 + 1
            goto Ld
        L1b:
            java.util.Set r0 = p042bi.v.R0(r1)
            Bi.w.f1548a = r0
            Bi.u[] r0 = Bi.u.values()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            int r2 = r0.length
            r4 = r3
        L2d:
            if (r4 >= r2) goto L3b
            r5 = r0[r4]
            dj.f r5 = r5.a()
            r1.add(r5)
            int r4 = r4 + 1
            goto L2d
        L3b:
            java.util.Set r0 = p042bi.v.R0(r1)
            Bi.w.f1549b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Bi.w.f1550c = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Bi.w.f1551d = r0
            Bi.u r0 = Bi.u.UBYTEARRAY
            java.lang.String r1 = "ubyteArrayOf"
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            Bi.u r0 = Bi.u.USHORTARRAY
            java.lang.String r1 = "ushortArrayOf"
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            Bi.u r0 = Bi.u.UINTARRAY
            java.lang.String r1 = "uintArrayOf"
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r0, r1)
            Bi.u r0 = Bi.u.ULONGARRAY
            java.lang.String r1 = "ulongArrayOf"
            dj.f r1 = p087dj.f.o(r1)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r4, r5, r6}
            p042bi.H.r(r0)
            Bi.v[] r0 = Bi.v.values()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            int r2 = r0.length
            r4 = r3
        L95:
            if (r4 >= r2) goto La7
            r5 = r0[r4]
            dj.b r5 = r5.a()
            dj.f r5 = r5.f()
            r1.add(r5)
            int r4 = r4 + 1
            goto L95
        La7:
            Bi.w.f1552e = r1
            Bi.v[] r0 = Bi.v.values()
            int r1 = r0.length
        Lae:
            if (r3 >= r1) goto Lcf
            r2 = r0[r3]
            java.util.HashMap<dj.b, dj.b> r4 = Bi.w.f1550c
            dj.b r5 = r2.a()
            dj.b r6 = r2.e()
            r4.put(r5, r6)
            java.util.HashMap<dj.b, dj.b> r4 = Bi.w.f1551d
            dj.b r5 = r2.e()
            dj.b r2 = r2.a()
            r4.put(r5, r2)
            int r3 = r3 + 1
            goto Lae
        Lcf:
            return
    }

    public static final boolean a(p426uj.AbstractC6333z r2) {
            boolean r0 = p426uj.m0.m(r2)
            if (r0 == 0) goto L7
            goto L36
        L7:
            uj.Y r2 = r2.n0()
            Ei.h r2 = r2.d()
            if (r2 != 0) goto L12
            goto L36
        L12:
            Ei.k r0 = r2.d()
            boolean r1 = r0 instanceof Ei.I
            if (r1 == 0) goto L36
            Ei.I r0 = (Ei.I) r0
            dj.c r0 = r0.c()
            dj.c r1 = Bi.s.l
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L36
            java.util.Set<dj.f> r0 = Bi.w.f1548a
            dj.f r2 = r2.getName()
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L36
            r2 = 1
            return r2
        L36:
            r2 = 0
            return r2
    }
}
