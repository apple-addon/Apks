package Re;

/* JADX INFO: renamed from: Re.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1896c extends Re.AbstractC1901d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4645m1 f17731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Re.s4 f17732h;

    public C1896c(Re.s4 r1, java.lang.String r2, int r3, com.google.android.gms.internal.measurement.C4645m1 r4) {
            r0 = this;
            r0.f17732h = r1
            r0.<init>(r2, r3)
            r0.f17731g = r4
            return
    }

    @Override // Re.AbstractC1901d
    public final int a() {
            r0 = this;
            com.google.android.gms.internal.measurement.m1 r0 = r0.f17731g
            int r0 = r0.t()
            return r0
    }

    @Override // Re.AbstractC1901d
    public final boolean f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Re.AbstractC1901d
    public final boolean g() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean h(java.lang.Long r15, java.lang.Long r16, com.google.android.gms.internal.measurement.T1 r17, boolean r18) {
            r14 = this;
            com.google.android.gms.internal.measurement.Z4.a()
            Re.s4 r0 = r14.f17732h
            Re.R0 r1 = r0.f18141a
            Re.j r1 = r1.f17595g
            java.lang.String r2 = r14.f17790a
            Re.S<java.lang.Boolean> r3 = Re.I.f17299B0
            boolean r1 = r1.r(r2, r3)
            com.google.android.gms.internal.measurement.m1 r2 = r14.f17731g
            boolean r3 = r2.z()
            boolean r4 = r2.A()
            boolean r5 = r2.B()
            r6 = 0
            r7 = 1
            if (r3 != 0) goto L2a
            if (r4 != 0) goto L2a
            if (r5 == 0) goto L28
            goto L2a
        L28:
            r3 = r6
            goto L2b
        L2a:
            r3 = r7
        L2b:
            r4 = 0
            if (r18 == 0) goto L50
            if (r3 != 0) goto L50
            Re.m0 r0 = r0.j()
            int r14 = r14.f17791b
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            boolean r1 = r2.C()
            if (r1 == 0) goto L48
            int r1 = r2.t()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
        L48:
            Re.o0 r0 = r0.f17987H
            java.lang.String r1 = "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"
            r0.c(r1, r14, r4)
            return r7
        L50:
            com.google.android.gms.internal.measurement.k1 r8 = r2.v()
            boolean r9 = r8.z()
            boolean r10 = r17.L()
            if (r10 == 0) goto L8f
            boolean r10 = r8.B()
            if (r10 != 0) goto L7d
            Re.m0 r8 = r0.j()
            Re.R0 r9 = r0.f18141a
            Re.f0 r9 = r9.f17603y
            java.lang.String r10 = r17.H()
            java.lang.String r9 = r9.g(r10)
            Re.o0 r8 = r8.f17994j
            java.lang.String r10 = "No number filter for long property. property"
            r8.a(r9, r10)
            goto L16a
        L7d:
            long r10 = r17.C()
            com.google.android.gms.internal.measurement.l1 r4 = r8.w()
            java.lang.Boolean r4 = Re.AbstractC1901d.b(r10, r4)
            java.lang.Boolean r4 = Re.AbstractC1901d.c(r4, r9)
            goto L16a
        L8f:
            boolean r10 = r17.J()
            if (r10 == 0) goto Lcf
            boolean r10 = r8.B()
            if (r10 != 0) goto Lb4
            Re.m0 r8 = r0.j()
            Re.R0 r9 = r0.f18141a
            Re.f0 r9 = r9.f17603y
            java.lang.String r10 = r17.H()
            java.lang.String r9 = r9.g(r10)
            Re.o0 r8 = r8.f17994j
            java.lang.String r10 = "No number filter for double property. property"
            r8.a(r9, r10)
            goto L16a
        Lb4:
            double r10 = r17.t()
            com.google.android.gms.internal.measurement.l1 r8 = r8.w()
            java.math.BigDecimal r12 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> Lc9
            r12.<init>(r10)     // Catch: java.lang.NumberFormatException -> Lc9
            double r10 = java.lang.Math.ulp(r10)     // Catch: java.lang.NumberFormatException -> Lc9
            java.lang.Boolean r4 = Re.AbstractC1901d.e(r12, r8, r10)     // Catch: java.lang.NumberFormatException -> Lc9
        Lc9:
            java.lang.Boolean r4 = Re.AbstractC1901d.c(r4, r9)
            goto L16a
        Lcf:
            boolean r10 = r17.N()
            if (r10 == 0) goto L153
            boolean r10 = r8.D()
            if (r10 != 0) goto L13e
            boolean r10 = r8.B()
            if (r10 != 0) goto Lf9
            Re.m0 r8 = r0.j()
            Re.R0 r9 = r0.f18141a
            Re.f0 r9 = r9.f17603y
            java.lang.String r10 = r17.H()
            java.lang.String r9 = r9.g(r10)
            Re.o0 r8 = r8.f17994j
            java.lang.String r10 = "No string or number filter defined. property"
            r8.a(r9, r10)
            goto L16a
        Lf9:
            java.lang.String r10 = r17.I()
            boolean r10 = Re.j4.S(r10)
            if (r10 == 0) goto L122
            java.lang.String r10 = r17.I()
            com.google.android.gms.internal.measurement.l1 r8 = r8.w()
            boolean r11 = Re.j4.S(r10)
            if (r11 != 0) goto L112
            goto L11d
        L112:
            java.math.BigDecimal r11 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L11d
            r11.<init>(r10)     // Catch: java.lang.NumberFormatException -> L11d
            r12 = 0
            java.lang.Boolean r4 = Re.AbstractC1901d.e(r11, r8, r12)     // Catch: java.lang.NumberFormatException -> L11d
        L11d:
            java.lang.Boolean r4 = Re.AbstractC1901d.c(r4, r9)
            goto L16a
        L122:
            Re.m0 r8 = r0.j()
            Re.R0 r9 = r0.f18141a
            Re.f0 r9 = r9.f17603y
            java.lang.String r10 = r17.H()
            java.lang.String r9 = r9.g(r10)
            java.lang.String r10 = r17.I()
            Re.o0 r8 = r8.f17994j
            java.lang.String r11 = "Invalid user property value for Numeric number filter. property, value"
            r8.c(r11, r9, r10)
            goto L16a
        L13e:
            java.lang.String r4 = r17.I()
            com.google.android.gms.internal.measurement.n1 r8 = r8.x()
            Re.m0 r10 = r0.j()
            java.lang.Boolean r4 = Re.AbstractC1901d.d(r4, r8, r10)
            java.lang.Boolean r4 = Re.AbstractC1901d.c(r4, r9)
            goto L16a
        L153:
            Re.m0 r8 = r0.j()
            Re.R0 r9 = r0.f18141a
            Re.f0 r9 = r9.f17603y
            java.lang.String r10 = r17.H()
            java.lang.String r9 = r9.g(r10)
            Re.o0 r8 = r8.f17994j
            java.lang.String r10 = "User property has no value, property"
            r8.a(r9, r10)
        L16a:
            Re.m0 r0 = r0.j()
            if (r4 != 0) goto L173
            java.lang.String r8 = "null"
            goto L174
        L173:
            r8 = r4
        L174:
            Re.o0 r0 = r0.f17987H
            java.lang.String r9 = "Property filter result"
            r0.a(r8, r9)
            if (r4 != 0) goto L17e
            return r6
        L17e:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r14.f17792c = r0
            if (r5 == 0) goto L18b
            boolean r0 = r4.booleanValue()
            if (r0 != 0) goto L18b
            goto L1d4
        L18b:
            if (r18 == 0) goto L193
            boolean r0 = r2.z()
            if (r0 == 0) goto L195
        L193:
            r14.f17793d = r4
        L195:
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L1d4
            if (r3 == 0) goto L1d4
            boolean r0 = r17.M()
            if (r0 == 0) goto L1d4
            long r3 = r17.E()
            if (r15 == 0) goto L1ad
            long r3 = r15.longValue()
        L1ad:
            if (r1 == 0) goto L1c1
            boolean r0 = r2.z()
            if (r0 == 0) goto L1c1
            boolean r0 = r2.A()
            if (r0 != 0) goto L1c1
            if (r16 == 0) goto L1c1
            long r3 = r16.longValue()
        L1c1:
            boolean r0 = r2.A()
            if (r0 == 0) goto L1ce
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r14.f17795f = r0
            goto L1d4
        L1ce:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r14.f17794e = r0
        L1d4:
            return r7
    }
}
