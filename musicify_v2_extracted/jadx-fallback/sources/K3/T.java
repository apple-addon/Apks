package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends A3.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short f10292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10293k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f10294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10296o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10297p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f10298q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10299r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f10300s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10301t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f10303v;

    public T() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f10299r = r0
            r2.f10301t = r0
            r2.f10302u = r0
            r0 = 100000(0x186a0, double:4.94066E-319)
            r2.l = r0
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            r2.f10291i = r0
            r0 = 2000000(0x1e8480, double:9.881313E-318)
            r2.f10294m = r0
            r0 = 10
            r2.f10293k = r0
            r0 = 1024(0x400, float:1.435E-42)
            r2.f10292j = r0
            byte[] r0 = C3.d0.f1725f
            r2.f10300s = r0
            r2.f10303v = r0
            return
    }

    @Override // A3.m
    public final A3.l.a d(A3.l.a r2) throws A3.l.c {
            r1 = this;
            int r1 = r2.f205c
            r0 = 2
            if (r1 != r0) goto Le
            int r1 = r2.f203a
            r0 = -1
            if (r1 != r0) goto Ld
            A3.l$a r1 = A3.l.a.f202e
            return r1
        Ld:
            return r2
        Le:
            A3.l$c r1 = new A3.l$c
            r1.<init>(r2)
            throw r1
    }

    @Override // A3.m
    public final void e() {
            r6 = this;
            boolean r0 = r6.isActive()
            if (r0 == 0) goto L2c
            A3.l$a r0 = r6.f209b
            int r1 = r0.f204b
            int r1 = r1 * 2
            r6.f10295n = r1
            int r0 = r0.f203a
            long r2 = (long) r0
            long r4 = r6.l
            long r4 = r4 * r2
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r2
            int r0 = (int) r4
            int r0 = r0 / 2
            int r0 = r0 / r1
            int r0 = r0 * r1
            int r0 = r0 * 2
            byte[] r1 = r6.f10300s
            int r1 = r1.length
            if (r1 == r0) goto L2c
            byte[] r1 = new byte[r0]
            r6.f10300s = r1
            byte[] r0 = new byte[r0]
            r6.f10303v = r0
        L2c:
            r0 = 0
            r6.f10297p = r0
            r1 = 0
            r6.f10298q = r1
            r6.f10299r = r0
            r6.f10301t = r0
            r6.f10302u = r0
            return
    }

    @Override // A3.m
    public final void f() {
            r1 = this;
            int r0 = r1.f10302u
            if (r0 <= 0) goto Lb
            r0 = 1
            r1.j(r0)
            r0 = 0
            r1.f10299r = r0
        Lb:
            return
    }

    @Override // A3.m
    public final void g() {
            r1 = this;
            r0 = 0
            r1.f10296o = r0
            byte[] r0 = C3.d0.f1725f
            r1.f10300s = r0
            r1.f10303v = r0
            return
    }

    public final int i(int r5) {
            r4 = this;
            A3.l$a r0 = r4.f209b
            int r0 = r0.f203a
            long r0 = (long) r0
            long r2 = r4.f10294m
            long r2 = r2 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 / r0
            int r0 = (int) r2
            int r1 = r4.f10299r
            int r0 = r0 - r1
            int r1 = r4.f10295n
            int r0 = r0 * r1
            byte[] r1 = r4.f10300s
            int r1 = r1.length
            int r1 = r1 / 2
            int r0 = r0 - r1
            if (r0 < 0) goto L1d
            r1 = 1
            goto L1e
        L1d:
            r1 = 0
        L1e:
            F3.m.y(r1)
            float r5 = (float) r5
            float r1 = r4.f10291i
            float r5 = r5 * r1
            r1 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 + r1
            float r0 = (float) r0
            float r5 = java.lang.Math.min(r5, r0)
            int r5 = (int) r5
            int r4 = r4.f10295n
            int r5 = r5 / r4
            int r5 = r5 * r4
            return r5
    }

    @Override // A3.m, A3.l
    public final boolean isActive() {
            r1 = this;
            boolean r0 = super.isActive()
            if (r0 == 0) goto Lc
            boolean r1 = r1.f10296o
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final void j(boolean r8) {
            r7 = this;
            int r0 = r7.f10302u
            byte[] r1 = r7.f10300s
            int r2 = r1.length
            if (r0 == r2) goto Lb
            if (r8 == 0) goto La
            goto Lb
        La:
            return
        Lb:
            int r2 = r7.f10299r
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 != 0) goto L2d
            if (r8 == 0) goto L1b
            r8 = 3
            r7.k(r0, r8)
            r8 = r0
        L19:
            r1 = r8
            goto L51
        L1b:
            int r8 = r1.length
            int r8 = r8 / r5
            if (r0 < r8) goto L21
            r8 = r4
            goto L22
        L21:
            r8 = r3
        L22:
            F3.m.y(r8)
            byte[] r8 = r7.f10300s
            int r8 = r8.length
            int r8 = r8 / r5
            r7.k(r8, r3)
            goto L19
        L2d:
            if (r8 == 0) goto L46
            int r8 = r1.length
            int r8 = r8 / r5
            int r8 = r0 - r8
            int r1 = r1.length
            int r1 = r1 / r5
            int r1 = r1 + r8
            int r8 = r7.i(r8)
            byte[] r2 = r7.f10300s
            int r2 = r2.length
            int r2 = r2 / r5
            int r8 = r8 + r2
            r7.k(r8, r5)
            r6 = r1
            r1 = r8
            r8 = r6
            goto L51
        L46:
            int r8 = r1.length
            int r8 = r8 / r5
            int r8 = r0 - r8
            int r1 = r7.i(r8)
            r7.k(r1, r4)
        L51:
            int r2 = r7.f10295n
            int r2 = r8 % r2
            if (r2 != 0) goto L59
            r2 = r4
            goto L5a
        L59:
            r2 = r3
        L5a:
            if (r2 == 0) goto L84
            if (r0 < r1) goto L5f
            r3 = r4
        L5f:
            F3.m.y(r3)
            int r0 = r7.f10302u
            int r0 = r0 - r8
            r7.f10302u = r0
            int r0 = r7.f10301t
            int r0 = r0 + r8
            r7.f10301t = r0
            byte[] r2 = r7.f10300s
            int r2 = r2.length
            int r0 = r0 % r2
            r7.f10301t = r0
            int r0 = r7.f10299r
            int r2 = r7.f10295n
            int r3 = r1 / r2
            int r3 = r3 + r0
            r7.f10299r = r3
            long r3 = r7.f10298q
            int r8 = r8 - r1
            int r8 = r8 / r2
            long r0 = (long) r8
            long r3 = r3 + r0
            r7.f10298q = r3
            return
        L84:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "bytesConsumed is not aligned to frame size: %s"
            java.lang.String r8 = Bd.c.k(r0, r8)
            r7.<init>(r8)
            throw r7
    }

    public final void k(int r11, int r12) {
            r10 = this;
            if (r11 != 0) goto L3
            return
        L3:
            int r0 = r10.f10302u
            r1 = 1
            r2 = 0
            if (r0 < r11) goto Lb
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            F3.m.n(r0)
            r0 = 2
            if (r12 != r0) goto L41
            int r3 = r10.f10301t
            int r4 = r10.f10302u
            int r5 = r3 + r4
            byte[] r6 = r10.f10300s
            int r7 = r6.length
            if (r5 > r7) goto L24
            int r5 = r5 - r11
            byte[] r3 = r10.f10303v
            java.lang.System.arraycopy(r6, r5, r3, r2, r11)
            goto L60
        L24:
            int r5 = r6.length
            int r5 = r5 - r3
            int r4 = r4 - r5
            if (r4 < r11) goto L30
            int r4 = r4 - r11
            byte[] r3 = r10.f10303v
            java.lang.System.arraycopy(r6, r4, r3, r2, r11)
            goto L60
        L30:
            int r3 = r11 - r4
            int r5 = r6.length
            int r5 = r5 - r3
            byte[] r7 = r10.f10303v
            java.lang.System.arraycopy(r6, r5, r7, r2, r3)
            byte[] r5 = r10.f10300s
            byte[] r6 = r10.f10303v
            java.lang.System.arraycopy(r5, r2, r6, r3, r4)
            goto L60
        L41:
            int r3 = r10.f10301t
            int r4 = r3 + r11
            byte[] r5 = r10.f10300s
            int r6 = r5.length
            if (r4 > r6) goto L50
            byte[] r4 = r10.f10303v
            java.lang.System.arraycopy(r5, r3, r4, r2, r11)
            goto L60
        L50:
            int r4 = r5.length
            int r4 = r4 - r3
            byte[] r6 = r10.f10303v
            java.lang.System.arraycopy(r5, r3, r6, r2, r4)
            int r3 = r11 - r4
            byte[] r5 = r10.f10300s
            byte[] r6 = r10.f10303v
            java.lang.System.arraycopy(r5, r2, r6, r4, r3)
        L60:
            int r3 = r10.f10295n
            int r3 = r11 % r3
            if (r3 != 0) goto L68
            r3 = r1
            goto L69
        L68:
            r3 = r2
        L69:
            java.lang.String r4 = "sizeToOutput is not aligned to frame size: %s"
            F3.m.k(r11, r4, r3)
            int r3 = r10.f10301t
            byte[] r4 = r10.f10300s
            int r4 = r4.length
            if (r3 >= r4) goto L77
            r3 = r1
            goto L78
        L77:
            r3 = r2
        L78:
            F3.m.y(r3)
            byte[] r3 = r10.f10303v
            int r4 = r10.f10295n
            int r4 = r11 % r4
            if (r4 != 0) goto L84
            goto L85
        L84:
            r1 = r2
        L85:
            java.lang.String r4 = "byteOutput size is not aligned to frame size %s"
            F3.m.k(r11, r4, r1)
            r1 = 3
            if (r12 != r1) goto L8e
            goto Le1
        L8e:
            r1 = r2
        L8f:
            if (r1 >= r11) goto Le1
            int r4 = r1 + 1
            r5 = r3[r4]
            r6 = r3[r1]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r5 = r5 | r6
            int r6 = r10.f10293k
            if (r12 != 0) goto Lad
            int r7 = r11 + (-1)
            int r6 = r6 + (-100)
            int r8 = r1 * 1000
            int r8 = r8 / r7
            int r8 = r8 * r6
            int r8 = r8 / 1000
            int r6 = r8 + 100
            goto Lba
        Lad:
            if (r12 != r0) goto Lba
            int r7 = r11 + (-1)
            int r8 = 100 - r6
            int r9 = r1 * 1000
            int r9 = r9 * r8
            int r9 = r9 / r7
            int r9 = r9 / 1000
            int r6 = r6 + r9
        Lba:
            int r5 = r5 * r6
            int r5 = r5 / 100
            r6 = 32767(0x7fff, float:4.5916E-41)
            if (r5 < r6) goto Lc9
            r5 = -1
            r3[r1] = r5
            r5 = 127(0x7f, float:1.78E-43)
            r3[r4] = r5
            goto Lde
        Lc9:
            r6 = -32768(0xffffffffffff8000, float:NaN)
            if (r5 > r6) goto Ld4
            r3[r1] = r2
            r5 = -128(0xffffffffffffff80, float:NaN)
            r3[r4] = r5
            goto Lde
        Ld4:
            r6 = r5 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r3[r1] = r6
            int r5 = r5 >> 8
            byte r5 = (byte) r5
            r3[r4] = r5
        Lde:
            int r1 = r1 + 2
            goto L8f
        Le1:
            java.nio.ByteBuffer r10 = r10.h(r11)
            java.nio.ByteBuffer r10 = r10.put(r3, r2, r11)
            r10.flip()
            return
    }

    @Override // A3.l
    public final void queueInput(java.nio.ByteBuffer r11) {
            r10 = this;
        L0:
            boolean r0 = r11.hasRemaining()
            if (r0 == 0) goto L117
            java.nio.ByteBuffer r0 = r10.f214g
            boolean r0 = r0.hasRemaining()
            if (r0 != 0) goto L117
            int r0 = r10.f10297p
            short r1 = r10.f10292j
            r2 = 1
            if (r0 == 0) goto Lae
            if (r0 != r2) goto La8
            int r0 = r10.f10301t
            byte[] r3 = r10.f10300s
            int r3 = r3.length
            r4 = 0
            if (r0 >= r3) goto L21
            r0 = r2
            goto L22
        L21:
            r0 = r4
        L22:
            F3.m.y(r0)
            int r0 = r11.limit()
            int r3 = r11.position()
            int r3 = r3 + r2
        L2e:
            int r5 = r11.limit()
            if (r3 >= r5) goto L51
            byte r5 = r11.get(r3)
            int r6 = r3 + (-1)
            byte r6 = r11.get(r6)
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r5 = r5 | r6
            int r5 = java.lang.Math.abs(r5)
            if (r5 <= r1) goto L4e
            int r1 = r10.f10295n
            int r3 = r3 / r1
            int r3 = r3 * r1
            goto L55
        L4e:
            int r3 = r3 + 2
            goto L2e
        L51:
            int r3 = r11.limit()
        L55:
            int r1 = r11.position()
            int r1 = r3 - r1
            int r5 = r10.f10301t
            int r6 = r10.f10302u
            int r7 = r5 + r6
            byte[] r8 = r10.f10300s
            int r9 = r8.length
            if (r7 >= r9) goto L69
            int r5 = r8.length
        L67:
            int r5 = r5 - r7
            goto L6e
        L69:
            int r7 = r8.length
            int r7 = r7 - r5
            int r7 = r6 - r7
            goto L67
        L6e:
            if (r3 >= r0) goto L72
            r3 = r2
            goto L73
        L72:
            r3 = r4
        L73:
            int r6 = java.lang.Math.min(r1, r5)
            int r8 = r11.position()
            int r8 = r8 + r6
            r11.limit(r8)
            byte[] r8 = r10.f10300s
            r11.get(r8, r7, r6)
            int r7 = r10.f10302u
            int r7 = r7 + r6
            r10.f10302u = r7
            byte[] r6 = r10.f10300s
            int r6 = r6.length
            if (r7 > r6) goto L90
            r6 = r2
            goto L91
        L90:
            r6 = r4
        L91:
            F3.m.y(r6)
            if (r3 == 0) goto L99
            if (r1 >= r5) goto L99
            goto L9a
        L99:
            r2 = r4
        L9a:
            r10.j(r2)
            if (r2 == 0) goto La3
            r10.f10297p = r4
            r10.f10299r = r4
        La3:
            r11.limit(r0)
            goto L0
        La8:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        Lae:
            int r0 = r11.limit()
            int r3 = r11.position()
            byte[] r4 = r10.f10300s
            int r4 = r4.length
            int r3 = r3 + r4
            int r3 = java.lang.Math.min(r0, r3)
            r11.limit(r3)
            int r3 = r11.limit()
            int r3 = r3 - r2
        Lc6:
            int r4 = r11.position()
            if (r3 < r4) goto Leb
            byte r4 = r11.get(r3)
            int r5 = r3 + (-1)
            byte r5 = r11.get(r5)
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r4 = r4 | r5
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r1) goto Le8
            int r1 = r10.f10295n
            int r1 = J3.J.b(r3, r1, r1, r1)
            goto Lef
        Le8:
            int r3 = r3 + (-2)
            goto Lc6
        Leb:
            int r1 = r11.position()
        Lef:
            int r3 = r11.position()
            if (r1 != r3) goto Lf8
            r10.f10297p = r2
            goto L112
        Lf8:
            int r2 = r11.capacity()
            int r1 = java.lang.Math.min(r1, r2)
            r11.limit(r1)
            int r1 = r11.remaining()
            java.nio.ByteBuffer r1 = r10.h(r1)
            java.nio.ByteBuffer r1 = r1.put(r11)
            r1.flip()
        L112:
            r11.limit(r0)
            goto L0
        L117:
            return
    }
}
