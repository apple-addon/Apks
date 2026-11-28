package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86234c;

    public A(int r3, long r4, long r6) {
            r2 = this;
            r2.<init>()
            r2.f86232a = r4
            r2.f86233b = r6
            r2.f86234c = r3
            O1.r[] r2 = O1.p.f14408b
            r2 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r4 = r4 & r2
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L1c
            java.lang.String r4 = "width cannot be TextUnit.Unspecified"
            F1.a.a(r4)
        L1c:
            long r2 = r2 & r6
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L26
            java.lang.String r2 = "height cannot be TextUnit.Unspecified"
            F1.a.a(r2)
        L26:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L26
        L3:
            boolean r0 = r5 instanceof p507z1.A
            if (r0 != 0) goto L8
            goto L28
        L8:
            z1.A r5 = (p507z1.A) r5
            long r0 = r5.f86232a
            long r2 = r4.f86232a
            boolean r0 = O1.p.a(r2, r0)
            if (r0 != 0) goto L15
            goto L28
        L15:
            long r0 = r4.f86233b
            long r2 = r5.f86233b
            boolean r0 = O1.p.a(r0, r2)
            if (r0 != 0) goto L20
            goto L28
        L20:
            int r4 = r4.f86234c
            int r5 = r5.f86234c
            if (r4 != r5) goto L28
        L26:
            r4 = 1
            return r4
        L28:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            O1.r[] r0 = O1.p.f14408b
            long r0 = r4.f86232a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f86233b
            int r0 = F9.h.b(r0, r1, r2)
            int r4 = r4.f86234c
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Placeholder(width="
            r0.<init>(r1)
            long r1 = r3.f86232a
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", height="
            r0.append(r1)
            long r1 = r3.f86233b
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", placeholderVerticalAlign="
            r0.append(r1)
            r1 = 1
            int r3 = r3.f86234c
            if (r3 != r1) goto L2b
            java.lang.String r3 = "AboveBaseline"
            goto L51
        L2b:
            r1 = 2
            if (r3 != r1) goto L31
            java.lang.String r3 = "Top"
            goto L51
        L31:
            r1 = 3
            if (r3 != r1) goto L37
            java.lang.String r3 = "Bottom"
            goto L51
        L37:
            r1 = 4
            if (r3 != r1) goto L3d
            java.lang.String r3 = "Center"
            goto L51
        L3d:
            r1 = 5
            if (r3 != r1) goto L43
            java.lang.String r3 = "TextTop"
            goto L51
        L43:
            r1 = 6
            if (r3 != r1) goto L49
            java.lang.String r3 = "TextBottom"
            goto L51
        L49:
            r1 = 7
            if (r3 != r1) goto L4f
            java.lang.String r3 = "TextCenter"
            goto L51
        L4f:
            java.lang.String r3 = "Invalid"
        L51:
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
