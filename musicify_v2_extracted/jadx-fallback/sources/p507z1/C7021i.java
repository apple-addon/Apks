package p507z1;

/* JADX INFO: renamed from: z1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7021i implements p507z1.C7015c.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f86368g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p507z1.C7021i f86369h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7024l f86370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f86374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X0.f f86375f;

    static {
            r0 = 1
            float r0 = (float) r0
            r1 = 8589934592(0x200000000, double:4.243991582E-314)
            long r3 = O1.q.p(r1, r0)
            p507z1.C7021i.f86368g = r3
            r3 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            float r0 = (float) r3
            long r4 = O1.q.p(r1, r0)
            long r8 = O1.q.p(r1, r0)
            z1.i r3 = new z1.i
            r6 = r4
            r3.<init>(r4, r6, r8)
            p507z1.C7021i.f86369h = r3
            return
    }

    public C7021i(long r3, long r5, long r7) {
            r2 = this;
            z1.l r0 = p507z1.C7024l.f86380a
            X0.i r1 = X0.i.f25382a
            r2.<init>()
            r2.f86370a = r0
            r2.f86371b = r3
            r2.f86372c = r5
            r2.f86373d = r7
            r3 = 2143289344(0x7fc00000, float:NaN)
            r2.f86374e = r3
            r2.f86375f = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L4b
        L3:
            if (r5 == 0) goto L4d
            boolean r0 = r5 instanceof p507z1.C7021i
            if (r0 != 0) goto La
            goto L4d
        La:
            z1.i r5 = (p507z1.C7021i) r5
            z1.l r0 = r5.f86370a
            z1.l r1 = r4.f86370a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L17
            goto L4d
        L17:
            long r0 = r4.f86371b
            long r2 = r5.f86371b
            boolean r0 = O1.p.a(r0, r2)
            if (r0 != 0) goto L22
            goto L4d
        L22:
            long r0 = r4.f86372c
            long r2 = r5.f86372c
            boolean r0 = O1.p.a(r0, r2)
            if (r0 != 0) goto L2d
            goto L4d
        L2d:
            long r0 = r4.f86373d
            long r2 = r5.f86373d
            boolean r0 = O1.p.a(r0, r2)
            if (r0 != 0) goto L38
            goto L4d
        L38:
            float r0 = r4.f86374e
            float r1 = r5.f86374e
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L4d
            X0.f r4 = r4.f86375f
            X0.f r5 = r5.f86375f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4b
            goto L4d
        L4b:
            r4 = 1
            return r4
        L4d:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r5 = this;
            z1.l r0 = r5.f86370a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            O1.r[] r2 = O1.p.f14408b
            long r2 = r5.f86371b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f86372c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r5.f86373d
            r4 = 961(0x3c1, float:1.347E-42)
            int r0 = F9.h.b(r0, r4, r2)
            float r2 = r5.f86374e
            int r0 = F9.g.b(r2, r0, r1)
            X0.f r5 = r5.f86375f
            int r5 = r5.hashCode()
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Bullet(shape="
            r0.<init>(r1)
            z1.l r1 = r3.f86370a
            r0.append(r1)
            java.lang.String r1 = ", size=("
            r0.append(r1)
            long r1 = r3.f86371b
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            long r1 = r3.f86372c
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = "), padding="
            r0.append(r1)
            long r1 = r3.f86373d
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", brush=null, alpha="
            r0.append(r1)
            float r1 = r3.f86374e
            r0.append(r1)
            java.lang.String r1 = ", drawStyle="
            r0.append(r1)
            X0.f r3 = r3.f86375f
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
