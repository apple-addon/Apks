package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Re.Q, com.google.android.gms.internal.measurement.R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10981a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.f10981a = r1
            r0.<init>()
            return
    }

    public static final void d(p397t7.i r16, U4.e r17, U.L r18, int r19, p506z0.InterfaceC6988n r20, int r21) {
            r1 = r16
            r2 = r17
            r3 = r18
            r10 = r21
            java.lang.String r0 = "pagingItems"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1730700411(0xffffffff98d79b85, float:-5.5733232E-24)
            r4 = r20
            z0.q r11 = r4.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L25
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r10
            goto L26
        L25:
            r0 = r10
        L26:
            r5 = r10 & 48
            if (r5 != 0) goto L3f
            r5 = r10 & 64
            if (r5 != 0) goto L33
            boolean r5 = r11.O(r2)
            goto L37
        L33:
            boolean r5 = r11.C(r2)
        L37:
            if (r5 == 0) goto L3c
            r5 = 32
            goto L3e
        L3c:
            r5 = 16
        L3e:
            r0 = r0 | r5
        L3f:
            r5 = r10 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4f
            boolean r5 = r11.O(r3)
            if (r5 == 0) goto L4c
            r5 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r5 = 128(0x80, float:1.8E-43)
        L4e:
            r0 = r0 | r5
        L4f:
            r5 = r10 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L62
            r5 = r19
            boolean r9 = r11.e(r5)
            if (r9 == 0) goto L5e
            r9 = 2048(0x800, float:2.87E-42)
            goto L60
        L5e:
            r9 = 1024(0x400, float:1.435E-42)
        L60:
            r0 = r0 | r9
            goto L64
        L62:
            r5 = r19
        L64:
            r9 = r0 & 1171(0x493, float:1.641E-42)
            r12 = 1170(0x492, float:1.64E-42)
            if (r9 != r12) goto L76
            boolean r9 = r11.j()
            if (r9 != 0) goto L71
            goto L76
        L71:
            r11.I()
            goto L135
        L76:
            z0.E1 r9 = p312p1.C5675o0.f67966h
            java.lang.Object r9 = r11.y(r9)
            O1.c r9 = (O1.c) r9
            float r12 = r1.f76156b
            int r9 = r9.x0(r12)
            int r9 = -r9
            r12 = 1157581125(0x44ff4945, float:2042.2897)
            r11.P(r12)
            java.lang.Object r12 = r11.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r13) goto La1
            N5.B r12 = new N5.B
            r14 = 15
            r12.<init>(r3, r14)
            z0.M r12 = C4.f.f(r12)
            r11.t(r12)
        La1:
            z0.D1 r12 = (p506z0.D1) r12
            r14 = 0
            r11.Y(r14)
            oi.a<kotlin.Unit> r15 = r1.f76158d
            z0.t0 r15 = C4.f.j(r15, r11)
            oi.a<kotlin.Unit> r14 = r1.f76159e
            z0.t0 r14 = C4.f.j(r14, r11)
            boolean r7 = r1.f76157c
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.String r4 = r1.f76155a
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r7, r8, r6}
            r6 = 1157594397(0x44ff7d1d, float:2043.9098)
            r11.P(r6)
            r6 = r0 & 14
            r8 = 4
            if (r6 != r8) goto Ld4
            r6 = 1
            goto Ld5
        Ld4:
            r6 = 0
        Ld5:
            r8 = r0 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r8 == r7) goto Le8
            r7 = r0 & 64
            if (r7 == 0) goto Le6
            boolean r7 = r11.C(r2)
            if (r7 == 0) goto Le6
            goto Le8
        Le6:
            r7 = 0
            goto Le9
        Le8:
            r7 = 1
        Le9:
            r6 = r6 | r7
            r7 = r0 & 7168(0x1c00, float:1.0045E-41)
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 != r8) goto Lf2
            r7 = 1
            goto Lf3
        Lf2:
            r7 = 0
        Lf3:
            r6 = r6 | r7
            boolean r7 = r11.e(r9)
            r6 = r6 | r7
            r0 = r0 & 896(0x380, float:1.256E-42)
            r7 = 256(0x100, float:3.59E-43)
            if (r0 != r7) goto L101
            r7 = 1
            goto L102
        L101:
            r7 = 0
        L102:
            r0 = r6 | r7
            boolean r6 = r11.O(r15)
            r0 = r0 | r6
            boolean r6 = r11.O(r14)
            r0 = r0 | r6
            java.lang.Object r6 = r11.A()
            if (r0 != 0) goto L119
            if (r6 != r13) goto L117
            goto L119
        L117:
            r12 = r4
            goto L12c
        L119:
            t7.h r0 = new t7.h
            r5 = r9
            r9 = 0
            r6 = r12
            r12 = r4
            r4 = r6
            r6 = r3
            r8 = r14
            r7 = r15
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.t(r0)
            r6 = r0
        L12c:
            oi.p r6 = (p308oi.p) r6
            r0 = 0
            r11.Y(r0)
            p506z0.V.h(r12, r6, r11)
        L135:
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto L14b
            t7.f r0 = new t7.f
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L14b:
            return
    }

    public static final O0.i f(O0.i r8, V0.f0 r9) {
            r4 = 0
            r6 = 1
            r1 = 0
            r2 = 0
            r3 = 0
            r7 = 518143(0x7e7ff, float:7.26073E-40)
            r0 = r8
            r5 = r9
            O0.i r8 = V0.L.c(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static final O0.i g(O0.i r8) {
            r5 = 0
            r6 = 1
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = 520191(0x7efff, float:7.28943E-40)
            r0 = r8
            O0.i r8 = V0.L.c(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static long h(double r3) {
            boolean r0 = i(r3)
            java.lang.String r1 = "not a normal value"
            F3.m.m(r1, r0)
            int r0 = java.lang.Math.getExponent(r3)
            long r3 = java.lang.Double.doubleToRawLongBits(r3)
            r1 = 4503599627370495(0xfffffffffffff, double:2.225073858507201E-308)
            long r3 = r3 & r1
            r1 = -1023(0xfffffffffffffc01, float:NaN)
            if (r0 != r1) goto L1e
            r0 = 1
            long r3 = r3 << r0
            return r3
        L1e:
            r0 = 4503599627370496(0x10000000000000, double:2.2250738585072014E-308)
            long r3 = r3 | r0
            return r3
    }

    public static boolean i(double r0) {
            int r0 = java.lang.Math.getExponent(r0)
            r1 = 1023(0x3ff, float:1.434E-42)
            if (r0 > r1) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public static final java.lang.Object j(java.lang.Object r5) {
            if (r5 == 0) goto L4f
            java.lang.Class r0 = r5.getClass()
            java.lang.annotation.Annotation[] r0 = r0.getAnnotations()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r1) goto L4f
            r4 = r0[r3]
            boolean r4 = r4 instanceof p287ni.b
            if (r4 == 0) goto L4c
            java.lang.Class r0 = r5.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            int r1 = r0.length
        L1e:
            if (r2 >= r1) goto L44
            r3 = r0[r2]
            java.lang.Class r4 = r3.getType()
            boolean r4 = r4.isPrimitive()
            if (r4 == 0) goto L41
            java.lang.String r0 = r3.getName()
            java.lang.Class r1 = r5.getClass()
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)
            r1 = 1
            r0.setAccessible(r1)
            java.lang.Object r5 = r0.get(r5)
            return r5
        L41:
            int r2 = r2 + 1
            goto L1e
        L44:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r0 = "Array contains no element matching the predicate."
            r5.<init>(r0)
            throw r5
        L4c:
            int r3 = r3 + 1
            goto Ld
        L4f:
            return r5
    }

    public static final int k(float r3, float[] r4, int r5) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L6
            goto L7
        L6:
            r0 = r3
        L7:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto Le
            r0 = r1
        Le:
            float r3 = r0 - r3
            float r3 = java.lang.Math.abs(r3)
            r1 = 898428346(0x358cedba, float:1.05E-6)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 <= 0) goto L1d
            r0 = 2143289344(0x7fc00000, float:NaN)
        L1d:
            r4[r5] = r0
            boolean r3 = java.lang.Float.isNaN(r0)
            r3 = r3 ^ 1
            return r3
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f10981a
            switch(r2) {
                case 3: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.p()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public boolean b(java.lang.Class r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.R3
    public com.google.android.gms.internal.measurement.S3 c(java.lang.Class r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This should never be called."
            r0.<init>(r1)
            throw r0
    }

    public Mf.a e(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r2 = "error"
            int r2 = r3.getInt(r2)
            r0 = 0
            if (r2 != 0) goto La
            return r0
        La:
            java.lang.String r1 = "is.error.remediable"
            r3.getBoolean(r1)
            Mf.a r3 = new Mf.a
            r3.<init>(r2, r0)
            return r3
    }
}
