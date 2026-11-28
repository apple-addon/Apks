package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements java.lang.Comparable<D1.p> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D1.p f2515b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D1.p f2516c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D1.p f2517d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final D1.p f2518e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final D1.p f2519f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.List<D1.p> f2520g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2521a;

    static {
            D1.p r0 = new D1.p
            r1 = 100
            r0.<init>(r1)
            D1.p r1 = new D1.p
            r2 = 200(0xc8, float:2.8E-43)
            r1.<init>(r2)
            D1.p r2 = new D1.p
            r3 = 300(0x12c, float:4.2E-43)
            r2.<init>(r3)
            D1.p r3 = new D1.p
            r4 = 400(0x190, float:5.6E-43)
            r3.<init>(r4)
            D1.p r4 = new D1.p
            r5 = 500(0x1f4, float:7.0E-43)
            r4.<init>(r5)
            D1.p r5 = new D1.p
            r6 = 600(0x258, float:8.41E-43)
            r5.<init>(r6)
            D1.p.f2515b = r5
            D1.p r6 = new D1.p
            r7 = 700(0x2bc, float:9.81E-43)
            r6.<init>(r7)
            D1.p r7 = new D1.p
            r8 = 800(0x320, float:1.121E-42)
            r7.<init>(r8)
            D1.p r8 = new D1.p
            r9 = 900(0x384, float:1.261E-42)
            r8.<init>(r9)
            D1.p.f2516c = r2
            D1.p.f2517d = r3
            D1.p.f2518e = r4
            D1.p.f2519f = r6
            D1.p[] r0 = new D1.p[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            java.util.List r0 = p042bi.o.t(r0)
            D1.p.f2520g = r0
            return
    }

    public p(int r3) {
            r2 = this;
            r2.<init>()
            r2.f2521a = r3
            r2 = 0
            r0 = 1
            if (r0 > r3) goto Le
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r3 >= r1) goto Le
            r2 = r0
        Le:
            if (r2 != 0) goto L21
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Font weight can be in range [1, 1000]. Current value: "
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            F1.a.a(r2)
        L21:
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(D1.p r1) {
            r0 = this;
            D1.p r1 = (D1.p) r1
            int r0 = r0.f2521a
            int r1 = r1.f2521a
            int r0 = kotlin.jvm.internal.l.h(r0, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof D1.p
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D1.p r4 = (D1.p) r4
            int r4 = r4.f2521a
            int r3 = r3.f2521a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f2521a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FontWeight(weight="
            r0.<init>(r1)
            int r2 = r2.f2521a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
