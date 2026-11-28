package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J extends Je.I {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f9338c;

    public J(byte[] r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f9338c = r1
            return
    }

    @Override // Je.K
    public byte d(int r1) {
            r0 = this;
            byte[] r0 = r0.f9338c
            r0 = r0[r1]
            return r0
    }

    @Override // Je.K
    public byte e(int r1) {
            r0 = this;
            byte[] r0 = r0.f9338c
            r0 = r0[r1]
            return r0
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r6 != r5) goto L3
            goto L5d
        L3:
            boolean r0 = r6 instanceof Je.K
            if (r0 != 0) goto L8
            goto L56
        L8:
            int r0 = r5.f()
            r1 = r6
            Je.K r1 = (Je.K) r1
            int r1 = r1.f()
            if (r0 == r1) goto L16
            goto L56
        L16:
            int r0 = r5.f()
            if (r0 != 0) goto L1d
            goto L5d
        L1d:
            boolean r0 = r6 instanceof Je.J
            if (r0 == 0) goto L8c
            Je.J r6 = (Je.J) r6
            int r0 = r5.f9340a
            int r1 = r6.f9340a
            if (r0 == 0) goto L2d
            if (r1 == 0) goto L2d
            if (r0 != r1) goto L56
        L2d:
            int r0 = r5.f()
            int r1 = r6.f()
            if (r0 > r1) goto L71
            int r1 = r6.f()
            if (r0 > r1) goto L5f
            int r1 = r5.y()
            int r1 = r1 + r0
            int r0 = r5.y()
            int r2 = r6.y()
        L4a:
            if (r0 >= r1) goto L5d
            byte[] r3 = r5.f9338c
            r3 = r3[r0]
            byte[] r4 = r6.f9338c
            r4 = r4[r2]
            if (r3 == r4) goto L58
        L56:
            r5 = 0
            return r5
        L58:
            int r0 = r0 + 1
            int r2 = r2 + 1
            goto L4a
        L5d:
            r5 = 1
            return r5
        L5f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            int r6 = r6.f()
            java.lang.String r1 = "Ran off end of other: 0, "
            java.lang.String r2 = ", "
            java.lang.String r6 = J3.r.d(r0, r6, r1, r2)
            r5.<init>(r6)
            throw r5
        L71:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            int r5 = r5.f()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Length too large: "
            r1.<init>(r2)
            r1.append(r0)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r6.<init>(r5)
            throw r6
        L8c:
            boolean r5 = r6.equals(r5)
            return r5
    }

    @Override // Je.K
    public int f() {
            r0 = this;
            byte[] r0 = r0.f9338c
            int r0 = r0.length
            return r0
    }

    @Override // Je.K
    public void g(int r2, byte[] r3) {
            r1 = this;
            byte[] r1 = r1.f9338c
            r0 = 0
            java.lang.System.arraycopy(r1, r0, r3, r0, r2)
            return
    }

    @Override // Je.K
    public final int n(int r4, int r5) {
            r3 = this;
            int r0 = r3.y()
            byte[] r1 = Je.M.f9343a
            r1 = r0
        L7:
            int r2 = r0 + r5
            if (r1 >= r2) goto L15
            int r4 = r4 * 31
            byte[] r2 = r3.f9338c
            r2 = r2[r1]
            int r4 = r4 + r2
            int r1 = r1 + 1
            goto L7
        L15:
            return r4
    }

    @Override // Je.K
    public final Je.J q() {
            r3 = this;
            r0 = 47
            int r1 = r3.f()
            r2 = 0
            int r0 = Je.K.r(r2, r0, r1)
            if (r0 != 0) goto L10
            Je.J r3 = Je.K.f9339b
            return r3
        L10:
            Je.H r1 = new Je.H
            int r2 = r3.y()
            byte[] r3 = r3.f9338c
            r1.<init>(r3, r2, r0)
            return r1
    }

    public int y() {
            r0 = this;
            r0 = 0
            return r0
    }
}
