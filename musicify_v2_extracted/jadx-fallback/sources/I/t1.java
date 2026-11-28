package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t1<V extends I.AbstractC1262s> implements I.n1<V> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public I.C1266u f6860H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.A f6861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.B f6862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I.C f6865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f6866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f6867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V f6868h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public V f6869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V f6870k;
    public V l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float[] f6871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float[] f6872y;

    public t1(F.A r1, F.B r2, int r3, int r4, I.C r5) {
            r0 = this;
            r0.<init>()
            r0.f6861a = r1
            r0.f6862b = r2
            r0.f6863c = r3
            r0.f6864d = r4
            r0.f6865e = r5
            int[] r1 = I.m1.f6799a
            r0.f6866f = r1
            float[] r1 = I.m1.f6800b
            r0.f6867g = r1
            r0.f6871x = r1
            r0.f6872y = r1
            I.u r1 = I.m1.f6801c
            r0.f6860H = r1
            return
    }

    public final float c(int r5, int r6, boolean r7) {
            r4 = this;
            F.A r0 = r4.f6861a
            int r1 = r0.f3637b
            int r1 = r1 + (-1)
            r2 = 1000(0x3e8, double:4.94E-321)
            if (r5 < r1) goto Le
            float r4 = (float) r6
        Lb:
            float r5 = (float) r2
            float r4 = r4 / r5
            return r4
        Le:
            int r1 = r0.b(r5)
            int r5 = r5 + 1
            int r5 = r0.b(r5)
            if (r6 != r1) goto L1c
            float r4 = (float) r1
            goto Lb
        L1c:
            int r5 = r5 - r1
            F.B r0 = r4.f6862b
            java.lang.Object r0 = r0.b(r1)
            I.s1 r0 = (I.s1) r0
            if (r0 == 0) goto L2b
            I.B r0 = r0.f6857b
            if (r0 != 0) goto L2d
        L2b:
            I.C r0 = r4.f6865e
        L2d:
            int r6 = r6 - r1
            float r4 = (float) r6
            float r5 = (float) r5
            float r4 = r4 / r5
            float r4 = r0.a(r4)
            if (r7 == 0) goto L38
            return r4
        L38:
            float r5 = r5 * r4
            float r4 = (float) r1
            float r5 = r5 + r4
            float r4 = (float) r2
            float r5 = r5 / r4
            return r5
    }

    @Override // I.n1
    public final int e() {
            r0 = this;
            int r0 = r0.f6864d
            return r0
    }

    public final void f(V r11, V r12, V r13) {
            r10 = this;
            I.u r0 = r10.f6860H
            I.u r1 = I.m1.f6801c
            r2 = 0
            if (r0 == r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = r2
        La:
            V extends I.s r1 = r10.f6868h
            F.B r3 = r10.f6862b
            F.A r4 = r10.f6861a
            if (r1 != 0) goto L4d
            I.s r1 = r11.c()
            r10.f6868h = r1
            I.s r13 = r13.c()
            r10.f6869j = r13
            int r13 = r4.f3637b
            float[] r1 = new float[r13]
            r5 = r2
        L23:
            if (r5 >= r13) goto L33
            int r6 = r4.b(r5)
            float r6 = (float) r6
            r7 = 1000(0x3e8, double:4.94E-321)
            float r7 = (float) r7
            float r6 = r6 / r7
            r1[r5] = r6
            int r5 = r5 + 1
            goto L23
        L33:
            r10.f6867g = r1
            int r13 = r4.f3637b
            int[] r1 = new int[r13]
            r5 = r2
        L3a:
            if (r5 >= r13) goto L4b
            int r6 = r4.b(r5)
            java.lang.Object r6 = r3.b(r6)
            I.s1 r6 = (I.s1) r6
            r1[r5] = r2
            int r5 = r5 + 1
            goto L3a
        L4b:
            r10.f6866f = r1
        L4d:
            if (r0 != 0) goto L50
            goto L67
        L50:
            I.u r13 = r10.f6860H
            I.u r0 = I.m1.f6801c
            if (r13 == r0) goto L68
            V extends I.s r13 = r10.f6870k
            boolean r13 = kotlin.jvm.internal.l.c(r13, r11)
            if (r13 == 0) goto L68
            V extends I.s r13 = r10.l
            boolean r13 = kotlin.jvm.internal.l.c(r13, r12)
            if (r13 != 0) goto L67
            goto L68
        L67:
            return
        L68:
            r10.f6870k = r11
            r10.l = r12
            int r13 = r11.b()
            int r13 = r13 % 2
            int r0 = r11.b()
            int r0 = r0 + r13
            float[] r13 = new float[r0]
            r10.f6871x = r13
            float[] r13 = new float[r0]
            r10.f6872y = r13
            int r13 = r4.f3637b
            float[][] r1 = new float[r13][]
            r5 = r2
        L84:
            if (r5 >= r13) goto Lce
            int r6 = r4.b(r5)
            java.lang.Object r7 = r3.b(r6)
            I.s1 r7 = (I.s1) r7
            if (r6 != 0) goto La2
            if (r7 != 0) goto La2
            float[] r6 = new float[r0]
            r7 = r2
        L97:
            if (r7 >= r0) goto Lc9
            float r8 = r11.a(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto L97
        La2:
            int r8 = r10.f6863c
            if (r6 != r8) goto Lb6
            if (r7 != 0) goto Lb6
            float[] r6 = new float[r0]
            r7 = r2
        Lab:
            if (r7 >= r0) goto Lc9
            float r8 = r12.a(r7)
            r6[r7] = r8
            int r7 = r7 + 1
            goto Lab
        Lb6:
            kotlin.jvm.internal.l.d(r7)
            float[] r6 = new float[r0]
            r8 = r2
        Lbc:
            if (r8 >= r0) goto Lc9
            V extends I.s r9 = r7.f6856a
            float r9 = r9.a(r8)
            r6[r8] = r9
            int r8 = r8 + 1
            goto Lbc
        Lc9:
            r1[r5] = r6
            int r5 = r5 + 1
            goto L84
        Lce:
            I.u r11 = new I.u
            int[] r12 = r10.f6866f
            float[] r13 = r10.f6867g
            r11.<init>(r12, r13, r1)
            r10.f6860H = r11
            return
    }

    @Override // I.n1
    public final int g() {
            r0 = this;
            int r0 = r0.f6863c
            return r0
    }

    @Override // I.j1
    public final V h(long r17, V r19, V r20, V r21) {
            r16 = this;
            r0 = r16
            r1 = r19
            r2 = r20
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r17 / r3
            long r3 = I.m1.a(r0, r3)
            int r3 = (int) r3
            F.B r4 = r0.f6862b
            java.lang.Object r5 = r4.b(r3)
            I.s1 r5 = (I.s1) r5
            if (r5 == 0) goto L1d
            V extends I.s r0 = r5.f6856a
            return r0
        L1d:
            int r5 = r0.f6863c
            if (r3 < r5) goto L22
            return r2
        L22:
            if (r3 > 0) goto L25
            return r1
        L25:
            r5 = r21
            r0.f(r1, r2, r5)
            V extends I.s r5 = r0.f6868h
            kotlin.jvm.internal.l.d(r5)
            I.u r6 = r0.f6860H
            I.u r7 = I.m1.f6801c
            r8 = -1
            r9 = 0
            F.A r10 = r0.f6861a
            r11 = 1
            if (r6 == r7) goto L13f
            int r1 = F.AbstractC1101i.a(r10, r3)
            if (r1 >= r8) goto L43
            int r1 = r1 + 2
            int r1 = -r1
        L43:
            float r1 = r0.c(r1, r3, r9)
            float[] r2 = r0.f6871x
            I.u r0 = r0.f6860H
            I.u$a[][] r0 = r0.f6873a
            int r3 = r0.length
            int r3 = r3 - r11
            r4 = r0[r9]
            r4 = r4[r9]
            float r4 = r4.f6874a
            r6 = r0[r3]
            r6 = r6[r9]
            float r6 = r6.f6875b
            int r7 = r2.length
            int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r8 < 0) goto Lc7
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r8 <= 0) goto L65
            goto Lc7
        L65:
            int r3 = r0.length
            r4 = r9
            r6 = r4
        L68:
            if (r4 >= r3) goto L133
            r8 = r9
            r10 = r8
        L6c:
            int r12 = r7 + (-1)
            if (r8 >= r12) goto Lbf
            r12 = r0[r4]
            r12 = r12[r10]
            float r13 = r12.f6875b
            int r13 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r13 > 0) goto Lb9
            boolean r6 = r12.f6888p
            if (r6 == 0) goto L9f
            float r6 = r12.f6874a
            float r13 = r1 - r6
            float r14 = r12.f6884k
            float r13 = r13 * r14
            float r15 = r12.f6878e
            float r9 = r12.f6876c
            float r9 = I6.P.a(r15, r9, r13, r9)
            r2[r8] = r9
            int r9 = r8 + 1
            float r6 = r1 - r6
            float r6 = r6 * r14
            float r13 = r12.f6879f
            float r12 = r12.f6877d
            float r6 = I6.P.a(r13, r12, r6, r12)
            r2[r9] = r6
            goto Lb8
        L9f:
            r12.c(r1)
            float r6 = r12.f6881h
            float r9 = r12.f6886n
            float r9 = r9 * r6
            float r6 = r12.f6889q
            float r9 = r9 + r6
            r2[r8] = r9
            int r6 = r8 + 1
            float r9 = r12.f6882i
            float r13 = r12.f6887o
            float r13 = r13 * r9
            float r9 = r12.f6890r
            float r13 = r13 + r9
            r2[r6] = r13
        Lb8:
            r6 = r11
        Lb9:
            int r8 = r8 + 2
            int r10 = r10 + 1
            r9 = 0
            goto L6c
        Lbf:
            if (r6 == 0) goto Lc3
            goto L133
        Lc3:
            int r4 = r4 + 1
            r9 = 0
            goto L68
        Lc7:
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r8 <= 0) goto Lcd
            r4 = r6
            goto Lce
        Lcd:
            r3 = 0
        Lce:
            float r1 = r1 - r4
            r6 = 0
            r8 = 0
        Ld1:
            int r9 = r7 + (-1)
            if (r6 >= r9) goto L133
            r9 = r0[r3]
            r9 = r9[r8]
            boolean r10 = r9.f6888p
            float r12 = r9.f6890r
            float r13 = r9.f6889q
            if (r10 == 0) goto L108
            float r10 = r9.f6874a
            float r14 = r4 - r10
            float r15 = r9.f6884k
            float r14 = r14 * r15
            float r11 = r9.f6878e
            r16 = r0
            float r0 = r9.f6876c
            float r0 = I6.P.a(r11, r0, r14, r0)
            float r13 = r13 * r1
            float r13 = r13 + r0
            r2[r6] = r13
            int r0 = r6 + 1
            float r10 = r4 - r10
            float r10 = r10 * r15
            float r11 = r9.f6879f
            float r9 = r9.f6877d
            float r9 = I6.P.a(r11, r9, r10, r9)
            float r12 = r12 * r1
            float r12 = r12 + r9
            r2[r0] = r12
            goto L12b
        L108:
            r16 = r0
            r9.c(r4)
            float r0 = r9.f6881h
            float r10 = r9.f6886n
            float r10 = r10 * r0
            float r10 = r10 + r13
            float r0 = r9.a()
            float r0 = r0 * r1
            float r0 = r0 + r10
            r2[r6] = r0
            int r0 = r6 + 1
            float r10 = r9.f6882i
            float r11 = r9.f6887o
            float r11 = r11 * r10
            float r11 = r11 + r12
            float r9 = r9.b()
            float r9 = r9 * r1
            float r9 = r9 + r11
            r2[r0] = r9
        L12b:
            int r6 = r6 + 2
            int r8 = r8 + 1
            r11 = 1
            r0 = r16
            goto Ld1
        L133:
            int r0 = r2.length
            r9 = 0
        L135:
            if (r9 >= r0) goto L18d
            r1 = r2[r9]
            r5.e(r1, r9)
            int r9 = r9 + 1
            goto L135
        L13f:
            int r6 = F.AbstractC1101i.a(r10, r3)
            if (r6 >= r8) goto L148
            int r6 = r6 + 2
            int r6 = -r6
        L148:
            r7 = 1
            float r0 = r0.c(r6, r3, r7)
            int r3 = r10.b(r6)
            java.lang.Object r3 = r4.b(r3)
            I.s1 r3 = (I.s1) r3
            if (r3 == 0) goto L15f
            V extends I.s r3 = r3.f6856a
            if (r3 != 0) goto L15e
            goto L15f
        L15e:
            r1 = r3
        L15f:
            int r6 = r6 + r7
            int r3 = r10.b(r6)
            java.lang.Object r3 = r4.b(r3)
            I.s1 r3 = (I.s1) r3
            if (r3 == 0) goto L172
            V extends I.s r3 = r3.f6856a
            if (r3 != 0) goto L171
            goto L172
        L171:
            r2 = r3
        L172:
            int r3 = r5.b()
            r9 = 0
        L177:
            if (r9 >= r3) goto L18d
            float r4 = r1.a(r9)
            float r6 = r2.a(r9)
            r7 = 1
            float r8 = (float) r7
            float r8 = r8 - r0
            float r8 = r8 * r4
            float r6 = r6 * r0
            float r6 = r6 + r8
            r5.e(r6, r9)
            int r9 = r9 + 1
            goto L177
        L18d:
            return r5
    }

    @Override // I.j1
    public final V i(long r14, V r16, V r17, V r18) {
            r13 = this;
            r5 = r18
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r14 / r6
            long r8 = I.m1.a(r13, r0)
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 >= 0) goto L12
            return r5
        L12:
            r3 = r16
            r4 = r17
            r13.f(r3, r4, r5)
            V extends I.s r10 = r13.f6869j
            kotlin.jvm.internal.l.d(r10)
            I.u r0 = r13.f6860H
            I.u r1 = I.m1.f6801c
            r11 = 0
            if (r0 == r1) goto La3
            int r0 = (int) r8
            F.A r1 = r13.f6861a
            int r1 = F.AbstractC1101i.a(r1, r0)
            r2 = -1
            if (r1 >= r2) goto L32
            int r1 = r1 + 2
            int r1 = -r1
        L32:
            float r0 = r13.c(r1, r0, r11)
            float[] r1 = r13.f6872y
            I.u r13 = r13.f6860H
            I.u$a[][] r13 = r13.f6873a
            r2 = r13[r11]
            r2 = r2[r11]
            float r2 = r2.f6874a
            int r3 = r13.length
            r4 = 1
            int r3 = r3 - r4
            r3 = r13[r3]
            r3 = r3[r11]
            float r3 = r3.f6875b
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 >= 0) goto L50
            r0 = r2
        L50:
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 <= 0) goto L55
            goto L56
        L55:
            r3 = r0
        L56:
            int r0 = r1.length
            int r2 = r13.length
            r5 = r11
            r6 = r5
        L5a:
            if (r5 >= r2) goto L98
            r7 = r11
            r8 = r7
        L5e:
            int r9 = r0 + (-1)
            if (r7 >= r9) goto L92
            r9 = r13[r5]
            r9 = r9[r8]
            float r12 = r9.f6875b
            int r12 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r12 > 0) goto L8d
            boolean r6 = r9.f6888p
            if (r6 == 0) goto L7b
            float r6 = r9.f6889q
            r1[r7] = r6
            int r6 = r7 + 1
            float r9 = r9.f6890r
            r1[r6] = r9
            goto L8c
        L7b:
            r9.c(r3)
            float r6 = r9.a()
            r1[r7] = r6
            int r6 = r7 + 1
            float r9 = r9.b()
            r1[r6] = r9
        L8c:
            r6 = r4
        L8d:
            int r7 = r7 + 2
            int r8 = r8 + 1
            goto L5e
        L92:
            if (r6 == 0) goto L95
            goto L98
        L95:
            int r5 = r5 + 1
            goto L5a
        L98:
            int r13 = r1.length
        L99:
            if (r11 >= r13) goto Ld3
            r0 = r1[r11]
            r10.e(r0, r11)
            int r11 = r11 + 1
            goto L99
        La3:
            r0 = 1
            long r0 = r8 - r0
            long r1 = r0 * r6
            r0 = r13
            I.s r12 = r0.h(r1, r3, r4, r5)
            long r1 = r8 * r6
            r0 = r13
            r3 = r16
            r4 = r17
            r5 = r18
            I.s r13 = r0.h(r1, r3, r4, r5)
            int r0 = r12.b()
        Lbf:
            if (r11 >= r0) goto Ld3
            float r1 = r12.a(r11)
            float r2 = r13.a(r11)
            float r1 = r1 - r2
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 * r2
            r10.e(r1, r11)
            int r11 = r11 + 1
            goto Lbf
        Ld3:
            return r10
    }
}
