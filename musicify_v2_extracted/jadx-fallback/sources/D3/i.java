package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2644e;

    public i(byte[] r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f2640a = r1
            r0.f2642c = r2
            r0.f2643d = r2
            r0.f2641b = r3
            r1 = 0
            r0.f2644e = r1
            r0.a()
            return
    }

    public final void a() {
            r2 = this;
            int r0 = r2.f2643d
            if (r0 < 0) goto L10
            int r1 = r2.f2641b
            if (r0 < r1) goto Le
            if (r0 != r1) goto L10
            int r2 = r2.f2644e
            if (r2 != 0) goto L10
        Le:
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            F3.m.y(r2)
            return
    }

    public final boolean b(int r5) {
            r4 = this;
            int r0 = r4.f2643d
            int r1 = r5 / 8
            int r2 = r0 + r1
            int r3 = r4.f2644e
            int r3 = r3 + r5
            int r1 = r1 * 8
            int r3 = r3 - r1
            r5 = 7
            if (r3 <= r5) goto L13
            int r2 = r2 + 1
            int r3 = r3 + (-8)
        L13:
            r5 = 1
        L14:
            int r0 = r0 + r5
            if (r0 > r2) goto L26
            int r1 = r4.f2641b
            if (r2 > r1) goto L26
            boolean r1 = r4.h(r0)
            if (r1 == 0) goto L14
            int r2 = r2 + 1
            int r0 = r0 + 2
            goto L14
        L26:
            int r4 = r4.f2641b
            if (r2 < r4) goto L31
            if (r2 != r4) goto L2f
            if (r3 != 0) goto L2f
            goto L31
        L2f:
            r4 = 0
            return r4
        L31:
            return r5
    }

    public final boolean c() {
            r7 = this;
            int r0 = r7.f2643d
            int r1 = r7.f2644e
            r2 = 0
            r3 = r2
        L6:
            int r4 = r7.f2643d
            int r5 = r7.f2641b
            if (r4 >= r5) goto L15
            boolean r4 = r7.d()
            if (r4 != 0) goto L15
            int r3 = r3 + 1
            goto L6
        L15:
            int r4 = r7.f2643d
            int r5 = r7.f2641b
            r6 = 1
            if (r4 != r5) goto L1e
            r4 = r6
            goto L1f
        L1e:
            r4 = r2
        L1f:
            r7.f2643d = r0
            r7.f2644e = r1
            if (r4 != 0) goto L2f
            int r3 = r3 * 2
            int r3 = r3 + r6
            boolean r7 = r7.b(r3)
            if (r7 == 0) goto L2f
            return r6
        L2f:
            return r2
    }

    public final boolean d() {
            r3 = this;
            byte[] r0 = r3.f2640a
            int r1 = r3.f2643d
            r0 = r0[r1]
            r1 = 128(0x80, float:1.8E-43)
            int r2 = r3.f2644e
            int r1 = r1 >> r2
            r0 = r0 & r1
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            r3.i()
            return r0
    }

    public final int e(int r10) {
            r9 = this;
            int r0 = r9.f2644e
            int r0 = r0 + r10
            r9.f2644e = r0
            r0 = 0
            r1 = r0
        L7:
            int r2 = r9.f2644e
            r3 = 2
            r4 = 1
            r5 = 8
            if (r2 <= r5) goto L2c
            int r2 = r2 + (-8)
            r9.f2644e = r2
            byte[] r5 = r9.f2640a
            int r6 = r9.f2643d
            r5 = r5[r6]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r2 = r5 << r2
            r1 = r1 | r2
            int r2 = r6 + 1
            boolean r2 = r9.h(r2)
            if (r2 == 0) goto L27
            goto L28
        L27:
            r3 = r4
        L28:
            int r6 = r6 + r3
            r9.f2643d = r6
            goto L7
        L2c:
            byte[] r6 = r9.f2640a
            int r7 = r9.f2643d
            r6 = r6[r7]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r8 = 8 - r2
            int r6 = r6 >> r8
            r1 = r1 | r6
            int r10 = 32 - r10
            r6 = -1
            int r10 = r6 >>> r10
            r10 = r10 & r1
            if (r2 != r5) goto L4f
            r9.f2644e = r0
            int r0 = r7 + 1
            boolean r0 = r9.h(r0)
            if (r0 == 0) goto L4b
            goto L4c
        L4b:
            r3 = r4
        L4c:
            int r7 = r7 + r3
            r9.f2643d = r7
        L4f:
            r9.a()
            return r10
    }

    public final int f() {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r4.d()
            if (r2 != 0) goto Lb
            int r1 = r1 + 1
            goto L2
        Lb:
            r2 = 1
            int r3 = r2 << r1
            int r3 = r3 - r2
            if (r1 <= 0) goto L15
            int r0 = r4.e(r1)
        L15:
            int r3 = r3 + r0
            return r3
    }

    public final int g() {
            r2 = this;
            int r2 = r2.f()
            int r0 = r2 % 2
            r1 = 1
            if (r0 != 0) goto Lb
            r0 = -1
            goto Lc
        Lb:
            r0 = r1
        Lc:
            int r2 = r2 + r1
            int r2 = r2 / 2
            int r2 = r2 * r0
            return r2
    }

    public final boolean h(int r4) {
            r3 = this;
            int r0 = r3.f2642c
            int r1 = r4 + (-2)
            if (r0 > r1) goto L1c
            int r0 = r3.f2641b
            if (r4 >= r0) goto L1c
            byte[] r3 = r3.f2640a
            r0 = r3[r4]
            r2 = 3
            if (r0 != r2) goto L1c
            r0 = r3[r1]
            if (r0 != 0) goto L1c
            r0 = 1
            int r4 = r4 - r0
            r3 = r3[r4]
            if (r3 != 0) goto L1c
            return r0
        L1c:
            r3 = 0
            return r3
    }

    public final void i() {
            r3 = this;
            int r0 = r3.f2644e
            r1 = 1
            int r0 = r0 + r1
            r3.f2644e = r0
            r2 = 8
            if (r0 != r2) goto L1b
            r0 = 0
            r3.f2644e = r0
            int r0 = r3.f2643d
            int r2 = r0 + 1
            boolean r2 = r3.h(r2)
            if (r2 == 0) goto L18
            r1 = 2
        L18:
            int r0 = r0 + r1
            r3.f2643d = r0
        L1b:
            r3.a()
            return
    }

    public final void j(int r5) {
            r4 = this;
            int r0 = r4.f2643d
            int r1 = r5 / 8
            int r2 = r0 + r1
            r4.f2643d = r2
            int r3 = r4.f2644e
            int r1 = r1 * 8
            int r5 = r5 - r1
            int r5 = r5 + r3
            r4.f2644e = r5
            r1 = 7
            if (r5 <= r1) goto L1b
            int r2 = r2 + 1
            r4.f2643d = r2
            int r5 = r5 + (-8)
            r4.f2644e = r5
        L1b:
            int r0 = r0 + 1
            int r5 = r4.f2643d
            if (r0 > r5) goto L30
            boolean r5 = r4.h(r0)
            if (r5 == 0) goto L1b
            int r5 = r4.f2643d
            int r5 = r5 + 1
            r4.f2643d = r5
            int r0 = r0 + 2
            goto L1b
        L30:
            r4.a()
            return
    }
}
