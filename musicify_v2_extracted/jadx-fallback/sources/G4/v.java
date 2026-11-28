package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f4990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4991e;

    public v(int r2) {
            r1 = this;
            r1.<init>()
            r1.f4987a = r2
            r2 = 131(0x83, float:1.84E-43)
            byte[] r2 = new byte[r2]
            r1.f4990d = r2
            r1 = 2
            r0 = 1
            r2[r1] = r0
            return
    }

    public final void a(byte[] r5, int r6, int r7) {
            r4 = this;
            boolean r0 = r4.f4988b
            if (r0 != 0) goto L5
            return
        L5:
            int r7 = r7 - r6
            byte[] r0 = r4.f4990d
            int r1 = r0.length
            int r2 = r4.f4991e
            int r3 = r2 + r7
            if (r1 >= r3) goto L18
            int r2 = r2 + r7
            int r2 = r2 * 2
            byte[] r0 = java.util.Arrays.copyOf(r0, r2)
            r4.f4990d = r0
        L18:
            byte[] r0 = r4.f4990d
            int r1 = r4.f4991e
            java.lang.System.arraycopy(r5, r6, r0, r1, r7)
            int r5 = r4.f4991e
            int r5 = r5 + r7
            r4.f4991e = r5
            return
    }

    public final boolean b(int r3) {
            r2 = this;
            boolean r0 = r2.f4988b
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r2.f4991e
            int r0 = r0 - r3
            r2.f4991e = r0
            r2.f4988b = r1
            r3 = 1
            r2.f4989c = r3
            return r3
    }

    public final void c() {
            r1 = this;
            r0 = 0
            r1.f4988b = r0
            r1.f4989c = r0
            return
    }

    public final void d(int r4) {
            r3 = this;
            boolean r0 = r3.f4988b
            r1 = 1
            r0 = r0 ^ r1
            F3.m.y(r0)
            int r0 = r3.f4987a
            r2 = 0
            if (r4 != r0) goto Ld
            goto Le
        Ld:
            r1 = r2
        Le:
            r3.f4988b = r1
            if (r1 == 0) goto L17
            r4 = 3
            r3.f4991e = r4
            r3.f4989c = r2
        L17:
            return
    }
}
