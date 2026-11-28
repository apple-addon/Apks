package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends Je.J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9337e;

    public H(byte[] r2, int r3, int r4) {
            r1 = this;
            r1.<init>(r2)
            int r0 = r3 + r4
            int r2 = r2.length
            Je.K.r(r3, r0, r2)
            r1.f9336d = r3
            r1.f9337e = r4
            return
    }

    @Override // Je.J, Je.K
    public final byte d(int r4) {
            r3 = this;
            int r0 = r4 + 1
            int r1 = r3.f9337e
            int r0 = r1 - r0
            r0 = r0 | r4
            if (r0 >= 0) goto L23
            java.lang.ArrayIndexOutOfBoundsException r3 = new java.lang.ArrayIndexOutOfBoundsException
            if (r4 >= 0) goto L17
            java.lang.String r0 = "Index < 0: "
            java.lang.String r4 = F9.c.a(r4, r0)
            r3.<init>(r4)
            throw r3
        L17:
            java.lang.String r0 = "Index > length: "
            java.lang.String r2 = ", "
            java.lang.String r4 = J3.r.d(r4, r1, r0, r2)
            r3.<init>(r4)
            throw r3
        L23:
            int r0 = r3.f9336d
            int r0 = r0 + r4
            byte[] r3 = r3.f9338c
            r3 = r3[r0]
            return r3
    }

    @Override // Je.J, Je.K
    public final byte e(int r2) {
            r1 = this;
            byte[] r0 = r1.f9338c
            int r1 = r1.f9336d
            int r1 = r1 + r2
            r1 = r0[r1]
            return r1
    }

    @Override // Je.J, Je.K
    public final int f() {
            r0 = this;
            int r0 = r0.f9337e
            return r0
    }

    @Override // Je.J, Je.K
    public final void g(int r3, byte[] r4) {
            r2 = this;
            r0 = 0
            byte[] r1 = r2.f9338c
            int r2 = r2.f9336d
            java.lang.System.arraycopy(r1, r2, r4, r0, r3)
            return
    }

    @Override // Je.J
    public final int y() {
            r0 = this;
            int r0 = r0.f9336d
            return r0
    }
}
