package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q implements V0.f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.List<java.lang.Float> f19703d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.List<java.lang.Float> f19704e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f19705f = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19708c;

    static {
            r0 = 1059481190(0x3f266666, float:0.65)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            r3 = 1058642330(0x3f19999a, float:0.6)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r4 = 1064514355(0x3f733333, float:0.95)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Float[] r0 = new java.lang.Float[]{r0, r2, r3, r4}
            java.util.List r0 = p042bi.o.t(r0)
            Sb.Q.f19703d = r0
            r0 = 1057249821(0x3f045a1d, float:0.517)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2 = 1059917398(0x3f2d0e56, float:0.676)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Float[] r0 = new java.lang.Float[]{r0, r1, r2, r3}
            java.util.List r0 = p042bi.o.t(r0)
            Sb.Q.f19704e = r0
            r0 = 1073741824(0x40000000, float:2.0)
            double r0 = (double) r0
            double r0 = java.lang.Math.sqrt(r0)
            float r0 = (float) r0
            Sb.Q.f19705f = r0
            return
    }

    public Q(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.f19706a = r1
            r0.f19707b = r2
            r0.f19708c = r3
            return
    }

    public static final void b(V0.C2545k r13, float r14, float r15, float r16, float r17, float r18, float r19, float r20, float r21, float r22, float r23) {
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            float r11 = I6.P.a(r4, r2, r14, r0)
            float r12 = I6.P.a(r5, r3, r14, r1)
            float r14 = r2 + r4
            float r6 = Sb.Q.f19705f
            float r14 = r14 / r6
            float r7 = r3 + r5
            float r7 = r7 / r6
            float r2 = r2 * r15
            float r2 = r0 - r2
            float r3 = r3 * r15
            float r8 = r1 - r3
            float r14 = r14 * r16
            float r9 = r11 - r14
            float r3 = r16 * r7
            float r10 = r12 - r3
            r6 = r13
            r7 = r2
            r6.K(r7, r8, r9, r10, r11, r12)
            float r11 = r11 + r14
            float r12 = r12 + r3
            float r14 = r15 * r4
            float r14 = r14 + r0
            float r2 = r15 * r5
            float r2 = r2 + r1
            float r3 = r17 * r4
            float r3 = r3 + r0
            float r0 = r17 * r5
            float r0 = r0 + r1
            r15 = r13
            r18 = r14
            r21 = r0
            r19 = r2
            r20 = r3
            r16 = r11
            r17 = r12
            r15.K(r16, r17, r18, r19, r20, r21)
            return
    }

    @Override // V0.f0
    public final V0.U a(long r23, O1.n r25, O1.c r26) {
            r22 = this;
            r0 = r22
            r1 = r26
            java.lang.String r2 = "layoutDirection"
            r3 = r25
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "density"
            kotlin.jvm.internal.l.g(r1, r2)
            float r2 = r0.f19707b
            float r9 = r1.A1(r2)
            float r2 = r0.f19708c
            float r1 = r1.A1(r2)
            V0.k r2 = V0.C2547m.a()
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r23 & r3
            int r3 = (int) r3
            float r16 = java.lang.Float.intBitsToFloat(r3)
            r3 = 32
            long r3 = r23 >> r3
            int r14 = (int) r3
            float r15 = java.lang.Float.intBitsToFloat(r14)
            r3 = 1069916619(0x3fc5a1cb, float:1.544)
            float r1 = r1 * r3
            float r3 = r16 - r9
            float r3 = java.lang.Math.min(r15, r3)
            r21 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r21
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L49
            r7 = r3
            goto L4a
        L49:
            r7 = r1
        L4a:
            r1 = 1044616577(0x3e439581, float:0.191)
            float r11 = r7 * r1
            r1 = 1055152669(0x3ee45a1d, float:0.446)
            float r1 = r1 * r7
            float r12 = r7 - r1
            float r1 = Sb.Q.f19705f
            float r13 = r11 * r1
            V0.k r3 = V0.C2547m.a()
            r3.J(r7, r9)
            float r1 = r15 - r7
            r3.M(r1, r9)
            r5 = r12
            r12 = 0
            r6 = r13
            r13 = 1065353216(0x3f800000, float:1.0)
            r10 = 1065353216(0x3f800000, float:1.0)
            r4 = r11
            r11 = 0
            r8 = r15
            b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            float r1 = r16 - r7
            r3.M(r15, r1)
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r17 = 0
            r18 = 1065353216(0x3f800000, float:1.0)
            r10 = r3
            r11 = r4
            r12 = r5
            r13 = r6
            r1 = r14
            r14 = r7
            b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3 = r16
            r10.M(r7, r3)
            r19 = 0
            r20 = -1082130432(0xffffffffbf800000, float:-1.0)
            r15 = 0
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = 0
            b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3 = r10
            float r8 = r9 + r7
            r14 = 0
            r3.M(r14, r8)
            r12 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            r8 = 0
            r10 = 0
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r10 = r3
            r10.close()
            r3 = 0
            java.util.List<java.lang.Float> r4 = Sb.Q.f19704e
            java.lang.Object r3 = r4.get(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r5 = 1
            java.lang.Object r5 = r4.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r11 = 2
            java.lang.Object r6 = r4.get(r11)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r7 = 3
            java.lang.Object r4 = r4.get(r7)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r7 = 1069673349(0x3fc1eb85, float:1.515)
            float r7 = r7 * r9
            float r0 = r0.f19706a
            int r8 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r8 >= 0) goto Lec
            float r0 = java.lang.Float.intBitsToFloat(r1)
            float r0 = r0 / r21
        Lec:
            r17 = r0
            float r0 = r17 - r7
            float r8 = r17 + r7
            V0.k r12 = V0.C2547m.a()
            r12.J(r0, r9)
            float r1 = r17 - r0
            r18 = 0
            float r7 = r18 - r9
            float r13 = r3 * r1
            float r13 = r13 + r0
            float r5 = r5 * r7
            float r14 = r5 + r9
            float r1 = r1 * r6
            float r15 = r1 + r0
            float r4 = r4 * r7
            float r16 = r4 + r9
            r12.K(r13, r14, r15, r16, r17, r18)
            float r0 = r8 - r17
            float r6 = r6 * r0
            float r1 = -r6
            float r4 = r1 + r8
            float r3 = r3 * r0
            float r0 = -r3
            float r6 = r0 + r8
            r3 = r12
            r7 = r14
            r5 = r16
            r3.K(r4, r5, r6, r7, r8, r9)
            r12.close()
            r2.b(r10, r12, r11)
            V0.U$a r0 = new V0.U$a
            r0.<init>(r2)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Sb.Q
            if (r1 != 0) goto L9
            goto L2b
        L9:
            Sb.Q r4 = (Sb.Q) r4
            float r1 = r4.f19706a
            float r2 = r3.f19706a
            int r1 = java.lang.Float.compare(r2, r1)
            if (r1 == 0) goto L16
            goto L2b
        L16:
            float r1 = r3.f19707b
            float r2 = r4.f19707b
            boolean r1 = O1.f.e(r1, r2)
            if (r1 != 0) goto L21
            goto L2b
        L21:
            float r3 = r3.f19708c
            float r4 = r4.f19708c
            boolean r3 = O1.f.e(r3, r4)
            if (r3 != 0) goto L2d
        L2b:
            r3 = 0
            return r3
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f19706a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f19707b
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f19708c
            int r3 = F9.g.b(r3, r0, r1)
            r0 = 1
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            float r0 = r4.f19707b
            java.lang.String r0 = O1.f.g(r0)
            float r1 = r4.f19708c
            java.lang.String r1 = O1.f.g(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "BubbleTipPointerShape(pointerCenterXPx="
            r2.<init>(r3)
            float r4 = r4.f19706a
            r2.append(r4)
            java.lang.String r4 = ", pointerHeight="
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = ", cornerRadius="
            r2.append(r4)
            java.lang.String r4 = ", useWidePointer=true)"
            java.lang.String r4 = J3.B.a(r2, r1, r4)
            return r4
    }
}
