package p039bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Bf.f implements java.lang.Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f36114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f36115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f36116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f36118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f36119f;

    @Override // Bf.f
    public final void a(float r22, float r23, float r24, Bf.m r25) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r24
            r3 = r25
            float r4 = r0.f36116c
            r9 = 0
            int r5 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r5 != 0) goto L13
            r3.e(r1, r9)
            return
        L13:
            float r5 = r0.f36115b
            r10 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 * r10
            float r5 = r5 + r4
            float r11 = r5 / r10
            float r5 = r0.f36114a
            float r12 = r2 * r5
            float r5 = r0.f36118e
            float r13 = r23 + r5
            float r5 = r0.f36117d
            float r5 = r5 * r2
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = I6.P.a(r6, r2, r11, r5)
            float r7 = r5 / r11
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 < 0) goto L36
            r3.e(r1, r9)
            return
        L36:
            float r6 = r0.f36119f
            float r14 = r6 * r2
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 == 0) goto L51
            float r6 = r6 * r10
            float r6 = r6 - r4
            float r2 = java.lang.Math.abs(r6)
            r4 = 1036831949(0x3dcccccd, float:0.1)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L4e
            goto L51
        L4e:
            r2 = 0
        L4f:
            r15 = r2
            goto L53
        L51:
            r2 = 1
            goto L4f
        L53:
            if (r15 != 0) goto L5a
            r2 = 1071644672(0x3fe00000, float:1.75)
            r16 = r9
            goto L5d
        L5a:
            r16 = r5
            r2 = r9
        L5d:
            float r4 = r11 + r12
            float r4 = r4 * r4
            float r5 = r16 + r12
            float r6 = r5 * r5
            float r4 = r4 - r6
            double r6 = (double) r4
            double r6 = java.lang.Math.sqrt(r6)
            float r4 = (float) r6
            float r6 = r13 - r4
            float r17 = r13 + r4
            float r4 = r4 / r5
            double r4 = (double) r4
            double r4 = java.lang.Math.atan(r4)
            double r4 = java.lang.Math.toDegrees(r4)
            float r8 = (float) r4
            r4 = 1119092736(0x42b40000, float:90.0)
            float r4 = r4 - r8
            float r18 = r4 + r2
            r3.e(r6, r9)
            float r3 = r6 - r12
            float r5 = r6 + r12
            float r6 = r12 * r10
            r7 = 1132920832(0x43870000, float:270.0)
            r4 = 0
            r2 = r25
            r2.a(r3, r4, r5, r6, r7, r8)
            r20 = r6
            r19 = r8
            r2 = 1127481344(0x43340000, float:180.0)
            if (r15 == 0) goto Lad
            float r3 = r13 - r11
            float r0 = -r11
            float r4 = r0 - r16
            float r5 = r13 + r11
            float r6 = r11 - r16
            float r7 = r2 - r18
            float r18 = r18 * r10
            float r8 = r18 - r2
            r2 = r25
            r2.a(r3, r4, r5, r6, r7, r8)
            goto Lea
        Lad:
            float r3 = r0.f36115b
            float r15 = r14 * r10
            float r4 = r3 + r15
            r5 = r3
            float r3 = r13 - r11
            float r6 = r14 + r5
            float r6 = -r6
            float r4 = r4 + r3
            float r5 = r5 + r14
            float r7 = r2 - r18
            float r8 = r18 * r10
            float r8 = r8 - r2
            float r8 = r8 / r10
            r2 = r5
            r5 = r4
            r4 = r6
            r6 = r2
            r2 = r25
            r2.a(r3, r4, r5, r6, r7, r8)
            float r5 = r13 + r11
            float r3 = r0.f36115b
            float r4 = r3 / r10
            float r4 = r4 + r14
            float r4 = r5 - r4
            float r3 = r3 + r14
            r2.e(r4, r3)
            float r0 = r0.f36115b
            float r15 = r15 + r0
            float r3 = r5 - r15
            float r4 = r14 + r0
            float r4 = -r4
            float r6 = r0 + r14
            r0 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r8 = r18 + r0
            r7 = 1119092736(0x42b40000, float:90.0)
            r2.a(r3, r4, r5, r6, r7, r8)
        Lea:
            float r3 = r17 - r12
            float r5 = r17 + r12
            r0 = 1132920832(0x43870000, float:270.0)
            float r7 = r0 - r19
            r4 = 0
            r2 = r25
            r8 = r19
            r6 = r20
            r2.a(r3, r4, r5, r6, r7, r8)
            r2.e(r1, r9)
            return
    }

    public final void b(float r2) {
            r1 = this;
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L8
            r1.f36117d = r2
            return
        L8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "cradleVerticalOffset must be positive."
            r1.<init>(r2)
            throw r1
    }
}
