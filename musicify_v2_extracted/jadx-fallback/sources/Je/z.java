package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends Je.A implements java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9381b;

    public z(byte[] r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f9381b = r1
            return
    }

    @Override // Je.A
    public final int a() {
            r4 = this;
            byte[] r4 = r4.f9381b
            int r0 = r4.length
            r1 = 4
            if (r0 < r1) goto L24
            r0 = 0
            r0 = r4[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 1
            r1 = r4[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 2
            r2 = r4[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 3
            r4 = r4[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r1 = r2 << 16
            r0 = r0 | r1
            int r4 = r4 << 24
            r4 = r4 | r0
            return r4
        L24:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "HashCode#asInt() requires >= 4 bytes (it only has %s bytes)."
            java.lang.String r0 = Je.C1509l.a(r1, r0)
            r4.<init>(r0)
            throw r4
    }

    @Override // Je.A
    public final int b() {
            r0 = this;
            byte[] r0 = r0.f9381b
            int r0 = r0.length
            int r0 = r0 * 8
            return r0
    }

    @Override // Je.A
    public final boolean c(Je.A r7) {
            r6 = this;
            byte[] r0 = r7.d()
            int r0 = r0.length
            byte[] r6 = r6.f9381b
            int r1 = r6.length
            r2 = 0
            if (r1 != r0) goto L23
            r0 = 1
            r3 = r0
            r1 = r2
        Le:
            int r4 = r6.length
            if (r1 >= r4) goto L22
            r4 = r6[r1]
            byte[] r5 = r7.d()
            r5 = r5[r1]
            if (r4 != r5) goto L1d
            r4 = r0
            goto L1e
        L1d:
            r4 = r2
        L1e:
            r3 = r3 & r4
            int r1 = r1 + 1
            goto Le
        L22:
            return r3
        L23:
            return r2
    }

    @Override // Je.A
    public final byte[] d() {
            r0 = this;
            byte[] r0 = r0.f9381b
            return r0
    }
}
