package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e0 implements p426uj.d0 {
    public e0() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L30
        L3:
            boolean r0 = r3 instanceof p426uj.d0
            if (r0 != 0) goto L8
            goto L2e
        L8:
            uj.d0 r3 = (p426uj.d0) r3
            boolean r0 = r2.b()
            boolean r1 = r3.b()
            if (r0 == r1) goto L15
            goto L2e
        L15:
            uj.p0 r0 = r2.c()
            uj.p0 r1 = r3.c()
            if (r0 == r1) goto L20
            goto L2e
        L20:
            uj.z r2 = r2.getType()
            uj.z r3 = r3.getType()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L30
        L2e:
            r2 = 0
            return r2
        L30:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            uj.p0 r0 = r2.c()
            int r0 = r0.hashCode()
            uj.z r1 = r2.getType()
            boolean r1 = p426uj.m0.m(r1)
            if (r1 == 0) goto L17
            int r0 = r0 * 31
            int r0 = r0 + 19
            return r0
        L17:
            int r0 = r0 * 31
            boolean r1 = r2.b()
            if (r1 == 0) goto L22
            r2 = 17
            goto L2a
        L22:
            uj.z r2 = r2.getType()
            int r2 = r2.hashCode()
        L2a:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            boolean r0 = r2.b()
            if (r0 == 0) goto L9
            java.lang.String r2 = "*"
            return r2
        L9:
            uj.p0 r0 = r2.c()
            uj.p0 r1 = p426uj.p0.INVARIANT
            if (r0 != r1) goto L1a
            uj.z r2 = r2.getType()
            java.lang.String r2 = r2.toString()
            return r2
        L1a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            uj.p0 r1 = r2.c()
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            uj.z r2 = r2.getType()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
