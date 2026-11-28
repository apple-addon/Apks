package p252m1;

/* JADX INFO: renamed from: m1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5457m implements p252m1.InterfaceC5453k {
    public C5457m() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p252m1.InterfaceC5453k
    public final long a(long r3, long r5) {
            r2 = this;
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = java.lang.Float.floatToRawIntBits(r2)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r5 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r0
            long r2 = r2 | r4
            int r4 = p252m1.I0.f64836a
            return r2
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r0 != r1) goto L3
            goto L17
        L3:
            boolean r0 = r1 instanceof p252m1.C5457m
            if (r0 != 0) goto L8
            goto L15
        L8:
            m1.m r1 = (p252m1.C5457m) r1
            r1.getClass()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = java.lang.Float.compare(r0, r0)
            if (r0 == 0) goto L17
        L15:
            r0 = 0
            return r0
        L17:
            r0 = 1
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "FixedScale(value=1.0)"
            return r0
    }
}
