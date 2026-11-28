package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 implements p466x0.InterfaceC6735g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.d.a f82537a;

    public I0(O0.d.a r1) {
            r0 = this;
            r0.<init>()
            r0.f82537a = r1
            return
    }

    @Override // p466x0.InterfaceC6735g0
    public final int a(O1.k r1, long r2, int r4, O1.n r5) {
            r0 = this;
            r1 = 32
            long r1 = r2 >> r1
            int r1 = (int) r1
            if (r4 < r1) goto L1e
            int r1 = r1 - r4
            float r0 = (float) r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            O1.n r1 = O1.n.Ltr
            r2 = 0
            if (r5 != r1) goto L12
            goto L15
        L12:
            r1 = -1
            float r1 = (float) r1
            float r2 = r2 * r1
        L15:
            r1 = 1
            float r1 = (float) r1
            float r1 = r1 + r2
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
        L1e:
            O0.d$a r0 = r0.f82537a
            int r0 = r0.a(r4, r1, r5)
            int r1 = r1 - r4
            r2 = 0
            int r0 = p425ui.j.h(r0, r2, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p466x0.I0
            if (r1 != 0) goto L9
            goto L15
        L9:
            x0.I0 r3 = (p466x0.I0) r3
            O0.d$a r3 = r3.f82537a
            O0.d$a r2 = r2.f82537a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L17
        L15:
            r2 = 0
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            O0.d$a r1 = r1.f82537a
            float r1 = r1.f14354a
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 * 31
            r0 = 0
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Horizontal(alignment="
            r0.<init>(r1)
            O0.d$a r2 = r2.f82537a
            r0.append(r2)
            java.lang.String r2 = ", margin=0)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
