package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements V1.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V1.b f23316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V1.c f23317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f23319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f23320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f23321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f23324j;

    public a(V1.b r4, V1.c r5) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f23315a = r0
            r1 = 8
            r3.f23318d = r1
            int[] r2 = new int[r1]
            r3.f23319e = r2
            int[] r2 = new int[r1]
            r3.f23320f = r2
            float[] r1 = new float[r1]
            r3.f23321g = r1
            r1 = -1
            r3.f23322h = r1
            r3.f23323i = r1
            r3.f23324j = r0
            r3.f23316b = r4
            r3.f23317c = r5
            return
    }

    @Override // V1.b.a
    public final V1.g a(int r4) {
            r3 = this;
            int r0 = r3.f23322h
            r1 = 0
        L3:
            r2 = -1
            if (r0 == r2) goto L1e
            int r2 = r3.f23315a
            if (r1 >= r2) goto L1e
            if (r1 != r4) goto L17
            V1.c r4 = r3.f23317c
            V1.g[] r4 = r4.f23332c
            int[] r3 = r3.f23319e
            r3 = r3[r0]
            r3 = r4[r3]
            return r3
        L17:
            int[] r2 = r3.f23320f
            r0 = r2[r0]
            int r1 = r1 + 1
            goto L3
        L1e:
            r3 = 0
            return r3
    }

    @Override // V1.b.a
    public final void b() {
            r5 = this;
            int r0 = r5.f23322h
            r1 = 0
        L3:
            r2 = -1
            if (r0 == r2) goto L1a
            int r2 = r5.f23315a
            if (r1 >= r2) goto L1a
            float[] r2 = r5.f23321g
            r3 = r2[r0]
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r3 = r3 * r4
            r2[r0] = r3
            int[] r2 = r5.f23320f
            r0 = r2[r0]
            int r1 = r1 + 1
            goto L3
        L1a:
            return
    }

    @Override // V1.b.a
    public final float c(V1.g r8, boolean r9) {
            r7 = this;
            int r0 = r7.f23322h
            r1 = -1
            if (r0 != r1) goto L6
            goto L53
        L6:
            r2 = 0
            r3 = r1
        L8:
            if (r0 == r1) goto L53
            int r4 = r7.f23315a
            if (r2 >= r4) goto L53
            int[] r4 = r7.f23319e
            r4 = r4[r0]
            int r5 = r8.f23358b
            if (r4 != r5) goto L49
            int r2 = r7.f23322h
            if (r0 != r2) goto L21
            int[] r2 = r7.f23320f
            r2 = r2[r0]
            r7.f23322h = r2
            goto L27
        L21:
            int[] r2 = r7.f23320f
            r4 = r2[r0]
            r2[r3] = r4
        L27:
            if (r9 == 0) goto L2e
            V1.b r9 = r7.f23316b
            r8.e(r9)
        L2e:
            int r9 = r8.f23367x
            int r9 = r9 + (-1)
            r8.f23367x = r9
            int r8 = r7.f23315a
            int r8 = r8 + (-1)
            r7.f23315a = r8
            int[] r8 = r7.f23319e
            r8[r0] = r1
            boolean r8 = r7.f23324j
            if (r8 == 0) goto L44
            r7.f23323i = r0
        L44:
            float[] r7 = r7.f23321g
            r7 = r7[r0]
            return r7
        L49:
            int[] r3 = r7.f23320f
            r3 = r3[r0]
            int r2 = r2 + 1
            r6 = r3
            r3 = r0
            r0 = r6
            goto L8
        L53:
            r7 = 0
            return r7
    }

    @Override // V1.b.a
    public final void clear() {
            r5 = this;
            int r0 = r5.f23322h
            r1 = 0
            r2 = r1
        L4:
            r3 = -1
            if (r0 == r3) goto L23
            int r4 = r5.f23315a
            if (r2 >= r4) goto L23
            V1.c r3 = r5.f23317c
            V1.g[] r3 = r3.f23332c
            int[] r4 = r5.f23319e
            r4 = r4[r0]
            r3 = r3[r4]
            if (r3 == 0) goto L1c
            V1.b r4 = r5.f23316b
            r3.e(r4)
        L1c:
            int[] r3 = r5.f23320f
            r0 = r3[r0]
            int r2 = r2 + 1
            goto L4
        L23:
            r5.f23322h = r3
            r5.f23323i = r3
            r5.f23324j = r1
            r5.f23315a = r1
            return
    }

    @Override // V1.b.a
    public final float d(V1.b r6, boolean r7) {
            r5 = this;
            V1.g r0 = r6.f23325a
            float r0 = r5.h(r0)
            V1.g r1 = r6.f23325a
            r5.c(r1, r7)
            V1.b$a r6 = r6.f23328d
            int r1 = r6.e()
            r2 = 0
        L12:
            if (r2 >= r1) goto L23
            V1.g r3 = r6.a(r2)
            float r4 = r6.h(r3)
            float r4 = r4 * r0
            r5.f(r3, r4, r7)
            int r2 = r2 + 1
            goto L12
        L23:
            return r0
    }

    @Override // V1.b.a
    public final int e() {
            r0 = this;
            int r0 = r0.f23315a
            return r0
    }

    @Override // V1.b.a
    public final void f(V1.g r12, float r13, boolean r14) {
            r11 = this;
            r0 = -1165815185(0xffffffffba83126f, float:-0.001)
            int r1 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            r2 = 981668463(0x3a83126f, float:0.001)
            if (r1 <= 0) goto L10
            int r1 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r1 >= 0) goto L10
            goto L13a
        L10:
            int r1 = r11.f23322h
            r3 = 1
            V1.b r4 = r11.f23316b
            r5 = 0
            r6 = -1
            if (r1 != r6) goto L4b
            r11.f23322h = r5
            float[] r14 = r11.f23321g
            r14[r5] = r13
            int[] r13 = r11.f23319e
            int r14 = r12.f23358b
            r13[r5] = r14
            int[] r13 = r11.f23320f
            r13[r5] = r6
            int r13 = r12.f23367x
            int r13 = r13 + r3
            r12.f23367x = r13
            r12.a(r4)
            int r12 = r11.f23315a
            int r12 = r12 + r3
            r11.f23315a = r12
            boolean r12 = r11.f23324j
            if (r12 != 0) goto L13a
            int r12 = r11.f23323i
            int r12 = r12 + r3
            r11.f23323i = r12
            int[] r13 = r11.f23319e
            int r14 = r13.length
            if (r12 < r14) goto L13a
            r11.f23324j = r3
            int r12 = r13.length
            int r12 = r12 - r3
            r11.f23323i = r12
            return
        L4b:
            r7 = r5
            r8 = r6
        L4d:
            if (r1 == r6) goto La1
            int r9 = r11.f23315a
            if (r7 >= r9) goto La1
            int[] r9 = r11.f23319e
            r9 = r9[r1]
            int r10 = r12.f23358b
            if (r9 != r10) goto L97
            float[] r5 = r11.f23321g
            r6 = r5[r1]
            float r6 = r6 + r13
            int r13 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r0 = 0
            if (r13 <= 0) goto L6a
            int r13 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r13 >= 0) goto L6a
            r6 = r0
        L6a:
            r5[r1] = r6
            int r13 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r13 != 0) goto L13a
            int r13 = r11.f23322h
            if (r1 != r13) goto L7b
            int[] r13 = r11.f23320f
            r13 = r13[r1]
            r11.f23322h = r13
            goto L81
        L7b:
            int[] r13 = r11.f23320f
            r0 = r13[r1]
            r13[r8] = r0
        L81:
            if (r14 == 0) goto L86
            r12.e(r4)
        L86:
            boolean r13 = r11.f23324j
            if (r13 == 0) goto L8c
            r11.f23323i = r1
        L8c:
            int r13 = r12.f23367x
            int r13 = r13 - r3
            r12.f23367x = r13
            int r12 = r11.f23315a
            int r12 = r12 - r3
            r11.f23315a = r12
            return
        L97:
            if (r9 >= r10) goto L9a
            r8 = r1
        L9a:
            int[] r9 = r11.f23320f
            r1 = r9[r1]
            int r7 = r7 + 1
            goto L4d
        La1:
            int r14 = r11.f23323i
            int r0 = r14 + 1
            boolean r1 = r11.f23324j
            if (r1 == 0) goto Lb2
            int[] r0 = r11.f23319e
            r1 = r0[r14]
            if (r1 != r6) goto Lb0
            goto Lb3
        Lb0:
            int r14 = r0.length
            goto Lb3
        Lb2:
            r14 = r0
        Lb3:
            int[] r0 = r11.f23319e
            int r1 = r0.length
            if (r14 < r1) goto Lcc
            int r1 = r11.f23315a
            int r0 = r0.length
            if (r1 >= r0) goto Lcc
            r0 = r5
        Lbe:
            int[] r1 = r11.f23319e
            int r2 = r1.length
            if (r0 >= r2) goto Lcc
            r1 = r1[r0]
            if (r1 != r6) goto Lc9
            r14 = r0
            goto Lcc
        Lc9:
            int r0 = r0 + 1
            goto Lbe
        Lcc:
            int[] r0 = r11.f23319e
            int r1 = r0.length
            if (r14 < r1) goto Lfa
            int r14 = r0.length
            int r0 = r11.f23318d
            int r0 = r0 * 2
            r11.f23318d = r0
            r11.f23324j = r5
            int r1 = r14 + (-1)
            r11.f23323i = r1
            float[] r1 = r11.f23321g
            float[] r0 = java.util.Arrays.copyOf(r1, r0)
            r11.f23321g = r0
            int[] r0 = r11.f23319e
            int r1 = r11.f23318d
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            r11.f23319e = r0
            int[] r0 = r11.f23320f
            int r1 = r11.f23318d
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            r11.f23320f = r0
        Lfa:
            int[] r0 = r11.f23319e
            int r1 = r12.f23358b
            r0[r14] = r1
            float[] r0 = r11.f23321g
            r0[r14] = r13
            if (r8 == r6) goto L10f
            int[] r13 = r11.f23320f
            r0 = r13[r8]
            r13[r14] = r0
            r13[r8] = r14
            goto L117
        L10f:
            int[] r13 = r11.f23320f
            int r0 = r11.f23322h
            r13[r14] = r0
            r11.f23322h = r14
        L117:
            int r13 = r12.f23367x
            int r13 = r13 + r3
            r12.f23367x = r13
            r12.a(r4)
            int r12 = r11.f23315a
            int r12 = r12 + r3
            r11.f23315a = r12
            boolean r12 = r11.f23324j
            if (r12 != 0) goto L12d
            int r12 = r11.f23323i
            int r12 = r12 + r3
            r11.f23323i = r12
        L12d:
            int r12 = r11.f23323i
            int[] r13 = r11.f23319e
            int r14 = r13.length
            if (r12 < r14) goto L13a
            r11.f23324j = r3
            int r12 = r13.length
            int r12 = r12 - r3
            r11.f23323i = r12
        L13a:
            return
    }

    @Override // V1.b.a
    public final float g(int r4) {
            r3 = this;
            int r0 = r3.f23322h
            r1 = 0
        L3:
            r2 = -1
            if (r0 == r2) goto L18
            int r2 = r3.f23315a
            if (r1 >= r2) goto L18
            if (r1 != r4) goto L11
            float[] r3 = r3.f23321g
            r3 = r3[r0]
            return r3
        L11:
            int[] r2 = r3.f23320f
            r0 = r2[r0]
            int r1 = r1 + 1
            goto L3
        L18:
            r3 = 0
            return r3
    }

    @Override // V1.b.a
    public final float h(V1.g r5) {
            r4 = this;
            int r0 = r4.f23322h
            r1 = 0
        L3:
            r2 = -1
            if (r0 == r2) goto L1e
            int r2 = r4.f23315a
            if (r1 >= r2) goto L1e
            int[] r2 = r4.f23319e
            r2 = r2[r0]
            int r3 = r5.f23358b
            if (r2 != r3) goto L17
            float[] r4 = r4.f23321g
            r4 = r4[r0]
            return r4
        L17:
            int[] r2 = r4.f23320f
            r0 = r2[r0]
            int r1 = r1 + 1
            goto L3
        L1e:
            r4 = 0
            return r4
    }

    @Override // V1.b.a
    public final boolean i(V1.g r7) {
            r6 = this;
            int r0 = r6.f23322h
            r1 = 0
            r2 = -1
            if (r0 != r2) goto L7
            goto L1f
        L7:
            r3 = r1
        L8:
            if (r0 == r2) goto L1f
            int r4 = r6.f23315a
            if (r3 >= r4) goto L1f
            int[] r4 = r6.f23319e
            r4 = r4[r0]
            int r5 = r7.f23358b
            if (r4 != r5) goto L18
            r6 = 1
            return r6
        L18:
            int[] r4 = r6.f23320f
            r0 = r4[r0]
            int r3 = r3 + 1
            goto L8
        L1f:
            return r1
    }

    @Override // V1.b.a
    public final void j(V1.g r10, float r11) {
            r9 = this;
            r0 = 0
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto La
            r9.c(r10, r1)
            return
        La:
            int r0 = r9.f23322h
            V1.b r2 = r9.f23316b
            r3 = 0
            r4 = -1
            if (r0 != r4) goto L44
            r9.f23322h = r3
            float[] r0 = r9.f23321g
            r0[r3] = r11
            int[] r11 = r9.f23319e
            int r0 = r10.f23358b
            r11[r3] = r0
            int[] r11 = r9.f23320f
            r11[r3] = r4
            int r11 = r10.f23367x
            int r11 = r11 + r1
            r10.f23367x = r11
            r10.a(r2)
            int r10 = r9.f23315a
            int r10 = r10 + r1
            r9.f23315a = r10
            boolean r10 = r9.f23324j
            if (r10 != 0) goto L101
            int r10 = r9.f23323i
            int r10 = r10 + r1
            r9.f23323i = r10
            int[] r11 = r9.f23319e
            int r0 = r11.length
            if (r10 < r0) goto L101
            r9.f23324j = r1
            int r10 = r11.length
            int r10 = r10 - r1
            r9.f23323i = r10
            return
        L44:
            r5 = r3
            r6 = r4
        L46:
            if (r0 == r4) goto L63
            int r7 = r9.f23315a
            if (r5 >= r7) goto L63
            int[] r7 = r9.f23319e
            r7 = r7[r0]
            int r8 = r10.f23358b
            if (r7 != r8) goto L59
            float[] r9 = r9.f23321g
            r9[r0] = r11
            return
        L59:
            if (r7 >= r8) goto L5c
            r6 = r0
        L5c:
            int[] r7 = r9.f23320f
            r0 = r7[r0]
            int r5 = r5 + 1
            goto L46
        L63:
            int r0 = r9.f23323i
            int r5 = r0 + 1
            boolean r7 = r9.f23324j
            if (r7 == 0) goto L74
            int[] r5 = r9.f23319e
            r7 = r5[r0]
            if (r7 != r4) goto L72
            goto L75
        L72:
            int r0 = r5.length
            goto L75
        L74:
            r0 = r5
        L75:
            int[] r5 = r9.f23319e
            int r7 = r5.length
            if (r0 < r7) goto L8e
            int r7 = r9.f23315a
            int r5 = r5.length
            if (r7 >= r5) goto L8e
            r5 = r3
        L80:
            int[] r7 = r9.f23319e
            int r8 = r7.length
            if (r5 >= r8) goto L8e
            r7 = r7[r5]
            if (r7 != r4) goto L8b
            r0 = r5
            goto L8e
        L8b:
            int r5 = r5 + 1
            goto L80
        L8e:
            int[] r5 = r9.f23319e
            int r7 = r5.length
            if (r0 < r7) goto Lbc
            int r0 = r5.length
            int r5 = r9.f23318d
            int r5 = r5 * 2
            r9.f23318d = r5
            r9.f23324j = r3
            int r3 = r0 + (-1)
            r9.f23323i = r3
            float[] r3 = r9.f23321g
            float[] r3 = java.util.Arrays.copyOf(r3, r5)
            r9.f23321g = r3
            int[] r3 = r9.f23319e
            int r5 = r9.f23318d
            int[] r3 = java.util.Arrays.copyOf(r3, r5)
            r9.f23319e = r3
            int[] r3 = r9.f23320f
            int r5 = r9.f23318d
            int[] r3 = java.util.Arrays.copyOf(r3, r5)
            r9.f23320f = r3
        Lbc:
            int[] r3 = r9.f23319e
            int r5 = r10.f23358b
            r3[r0] = r5
            float[] r3 = r9.f23321g
            r3[r0] = r11
            if (r6 == r4) goto Ld1
            int[] r11 = r9.f23320f
            r3 = r11[r6]
            r11[r0] = r3
            r11[r6] = r0
            goto Ld9
        Ld1:
            int[] r11 = r9.f23320f
            int r3 = r9.f23322h
            r11[r0] = r3
            r9.f23322h = r0
        Ld9:
            int r11 = r10.f23367x
            int r11 = r11 + r1
            r10.f23367x = r11
            r10.a(r2)
            int r10 = r9.f23315a
            int r10 = r10 + r1
            r9.f23315a = r10
            boolean r11 = r9.f23324j
            if (r11 != 0) goto Lef
            int r11 = r9.f23323i
            int r11 = r11 + r1
            r9.f23323i = r11
        Lef:
            int[] r11 = r9.f23319e
            int r0 = r11.length
            if (r10 < r0) goto Lf6
            r9.f23324j = r1
        Lf6:
            int r10 = r9.f23323i
            int r0 = r11.length
            if (r10 < r0) goto L101
            r9.f23324j = r1
            int r10 = r11.length
            int r10 = r10 - r1
            r9.f23323i = r10
        L101:
            return
    }

    @Override // V1.b.a
    public final void k(float r5) {
            r4 = this;
            int r0 = r4.f23322h
            r1 = 0
        L3:
            r2 = -1
            if (r0 == r2) goto L18
            int r2 = r4.f23315a
            if (r1 >= r2) goto L18
            float[] r2 = r4.f23321g
            r3 = r2[r0]
            float r3 = r3 / r5
            r2[r0] = r3
            int[] r2 = r4.f23320f
            r0 = r2[r0]
            int r1 = r1 + 1
            goto L3
        L18:
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            int r0 = r5.f23322h
            java.lang.String r1 = ""
            r2 = 0
        L5:
            r3 = -1
            if (r0 == r3) goto L42
            int r3 = r5.f23315a
            if (r2 >= r3) goto L42
            java.lang.String r3 = " -> "
            java.lang.String r1 = A.c.d(r1, r3)
            java.lang.StringBuilder r1 = G3.f.c(r1)
            float[] r3 = r5.f23321g
            r3 = r3[r0]
            r1.append(r3)
            java.lang.String r3 = " : "
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = G3.f.c(r1)
            V1.c r3 = r5.f23317c
            V1.g[] r3 = r3.f23332c
            int[] r4 = r5.f23319e
            r4 = r4[r0]
            r3 = r3[r4]
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            int[] r3 = r5.f23320f
            r0 = r3[r0]
            int r2 = r2 + 1
            goto L5
        L42:
            return r1
    }
}
