package X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends X0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25386d;

    public j(int r3, int r4, float r5, float r6, int r7) {
            r2 = this;
            r0 = r7 & 2
            if (r0 == 0) goto L6
            r6 = 1082130432(0x40800000, float:4.0)
        L6:
            r0 = r7 & 4
            r1 = 0
            if (r0 == 0) goto Lc
            r3 = r1
        Lc:
            r7 = r7 & 8
            if (r7 == 0) goto L11
            r4 = r1
        L11:
            r2.<init>()
            r2.f25383a = r5
            r2.f25384b = r6
            r2.f25385c = r3
            r2.f25386d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L26
        L3:
            boolean r0 = r3 instanceof X0.j
            if (r0 != 0) goto L8
            goto L28
        L8:
            X0.j r3 = (X0.j) r3
            float r0 = r3.f25383a
            float r1 = r2.f25383a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r2.f25384b
            float r1 = r3.f25384b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            int r0 = r2.f25385c
            int r1 = r3.f25385c
            if (r0 != r1) goto L28
            int r2 = r2.f25386d
            int r3 = r3.f25386d
            if (r2 != r3) goto L28
        L26:
            r2 = 1
            return r2
        L28:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f25383a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f25384b
            int r0 = F9.g.b(r2, r0, r1)
            int r2 = r3.f25385c
            int r0 = I.W.a(r2, r0, r1)
            int r3 = r3.f25386d
            int r3 = I.W.a(r3, r0, r1)
            return r3
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Stroke(width="
            r0.<init>(r1)
            float r1 = r6.f25383a
            r0.append(r1)
            java.lang.String r1 = ", miter="
            r0.append(r1)
            float r1 = r6.f25384b
            r0.append(r1)
            java.lang.String r1 = ", cap="
            r0.append(r1)
            java.lang.String r1 = "Unknown"
            r2 = 2
            java.lang.String r3 = "Round"
            r4 = 1
            int r5 = r6.f25385c
            if (r5 != 0) goto L28
            java.lang.String r5 = "Butt"
            goto L32
        L28:
            if (r5 != r4) goto L2c
            r5 = r3
            goto L32
        L2c:
            if (r5 != r2) goto L31
            java.lang.String r5 = "Square"
            goto L32
        L31:
            r5 = r1
        L32:
            r0.append(r5)
            java.lang.String r5 = ", join="
            r0.append(r5)
            int r6 = r6.f25386d
            if (r6 != 0) goto L41
            java.lang.String r1 = "Miter"
            goto L49
        L41:
            if (r6 != r4) goto L45
            r1 = r3
            goto L49
        L45:
            if (r6 != r2) goto L49
            java.lang.String r1 = "Bevel"
        L49:
            r0.append(r1)
            java.lang.String r6 = ", pathEffect=null)"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
