package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends H3.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f14472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14473k;
    public int l;

    @Override // H3.f
    public final void g() {
            r1 = this;
            super.g()
            r0 = 0
            r1.f14473k = r0
            return
    }

    public final boolean q(H3.f r5) {
            r4 = this;
            r0 = 1073741824(0x40000000, float:2.0)
            boolean r0 = r5.e(r0)
            r1 = 1
            r0 = r0 ^ r1
            F3.m.n(r0)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            boolean r0 = r5.e(r0)
            r0 = r0 ^ r1
            F3.m.n(r0)
            r0 = 4
            boolean r0 = r5.e(r0)
            r0 = r0 ^ r1
            F3.m.n(r0)
            boolean r0 = r4.r()
            if (r0 != 0) goto L25
            goto L44
        L25:
            int r0 = r4.f14473k
            int r2 = r4.l
            if (r0 < r2) goto L2c
            goto L42
        L2c:
            java.nio.ByteBuffer r0 = r5.f6068d
            if (r0 == 0) goto L44
            java.nio.ByteBuffer r2 = r4.f6068d
            if (r2 == 0) goto L44
            int r2 = r2.position()
            int r0 = r0.remaining()
            int r0 = r0 + r2
            r2 = 3072000(0x2ee000, float:4.304789E-39)
            if (r0 <= r2) goto L44
        L42:
            r4 = 0
            return r4
        L44:
            int r0 = r4.f14473k
            int r2 = r0 + 1
            r4.f14473k = r2
            if (r0 != 0) goto L58
            long r2 = r5.f6070f
            r4.f6070f = r2
            boolean r0 = r5.e(r1)
            if (r0 == 0) goto L58
            r4.f6053a = r1
        L58:
            java.nio.ByteBuffer r0 = r5.f6068d
            if (r0 == 0) goto L68
            int r2 = r0.remaining()
            r4.o(r2)
            java.nio.ByteBuffer r2 = r4.f6068d
            r2.put(r0)
        L68:
            long r2 = r5.f6070f
            r4.f14472j = r2
            return r1
    }

    public final boolean r() {
            r0 = this;
            int r0 = r0.f14473k
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
