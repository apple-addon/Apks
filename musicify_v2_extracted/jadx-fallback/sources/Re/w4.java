package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w4 extends Re.AbstractC1901d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4624j1 f18181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Re.s4 f18182h;

    public w4(Re.s4 r1, java.lang.String r2, int r3, com.google.android.gms.internal.measurement.C4624j1 r4) {
            r0 = this;
            r0.f18182h = r1
            r0.<init>(r2, r3)
            r0.f18181g = r4
            return
    }

    @Override // Re.AbstractC1901d
    public final int a() {
            r0 = this;
            com.google.android.gms.internal.measurement.j1 r0 = r0.f18181g
            int r0 = r0.x()
            return r0
    }

    @Override // Re.AbstractC1901d
    public final boolean f() {
            r0 = this;
            com.google.android.gms.internal.measurement.j1 r0 = r0.f18181g
            boolean r0 = r0.G()
            return r0
    }

    @Override // Re.AbstractC1901d
    public final boolean g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean h(java.lang.Long r19, java.lang.Long r20, com.google.android.gms.internal.measurement.J1 r21, long r22, Re.C r24, boolean r25) {
            r18 = this;
            r0 = r18
            com.google.android.gms.internal.measurement.Z4.a()
            java.lang.String r1 = r0.f17790a
            Re.s4 r2 = r0.f18182h
            Re.R0 r3 = r2.f18141a
            Re.j r3 = r3.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17303D0
            boolean r3 = r3.r(r1, r4)
            com.google.android.gms.internal.measurement.j1 r4 = r0.f18181g
            boolean r5 = r4.F()
            if (r5 == 0) goto L20
            r5 = r24
            long r5 = r5.f17199e
            goto L22
        L20:
            r5 = r22
        L22:
            Re.m0 r7 = r2.j()
            r8 = 2
            boolean r7 = r7.q(r8)
            int r9 = r0.f17791b
            r11 = 0
            Re.R0 r13 = r2.f18141a
            if (r7 == 0) goto Lf0
            Re.m0 r7 = r2.j()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r9)
            boolean r15 = r4.H()
            if (r15 == 0) goto L49
            int r15 = r4.x()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            goto L4a
        L49:
            r15 = 0
        L4a:
            Re.f0 r10 = r13.f17603y
            java.lang.String r8 = r4.B()
            java.lang.String r8 = r10.c(r8)
            Re.o0 r7 = r7.f17987H
            java.lang.String r10 = "Evaluating filter. audience, filter, event"
            r7.d(r10, r14, r15, r8)
            Re.m0 r7 = r2.j()
            Re.j4 r8 = r2.h()
            java.lang.String r10 = "\nevent_filter {\n"
            java.lang.StringBuilder r10 = G3.f.c(r10)
            boolean r14 = r4.H()
            if (r14 == 0) goto L7c
            int r14 = r4.x()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.String r15 = "filter_id"
            Re.j4.E(r11, r14, r15, r10)
        L7c:
            Re.R0 r14 = r8.f18141a
            Re.f0 r14 = r14.f17603y
            java.lang.String r15 = r4.B()
            java.lang.String r14 = r14.c(r15)
            java.lang.String r15 = "event_name"
            Re.j4.E(r11, r14, r15, r10)
            boolean r14 = r4.D()
            boolean r15 = r4.E()
            boolean r12 = r4.F()
            java.lang.String r12 = Re.j4.A(r14, r15, r12)
            boolean r14 = r12.isEmpty()
            if (r14 != 0) goto La8
            java.lang.String r14 = "filter_type"
            Re.j4.E(r11, r12, r14, r10)
        La8:
            boolean r12 = r4.G()
            if (r12 == 0) goto Lb8
            java.lang.String r12 = "event_count_filter"
            com.google.android.gms.internal.measurement.l1 r14 = r4.A()
            r15 = 1
            Re.j4.N(r10, r15, r12, r14)
        Lb8:
            int r12 = r4.t()
            if (r12 <= 0) goto Ldc
            java.lang.String r12 = "  filters {\n"
            r10.append(r12)
            com.google.android.gms.internal.measurement.C3 r12 = r4.C()
            java.util.Iterator r12 = r12.iterator()
        Lcb:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto Ldc
            java.lang.Object r14 = r12.next()
            com.google.android.gms.internal.measurement.k1 r14 = (com.google.android.gms.internal.measurement.C4631k1) r14
            r15 = 2
            r8.L(r10, r15, r14)
            goto Lcb
        Ldc:
            r15 = 1
            Re.j4.F(r15, r10)
            java.lang.String r8 = "}\n}\n"
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            Re.o0 r7 = r7.f17987H
            java.lang.String r10 = "Filter definition"
            r7.a(r8, r10)
        Lf0:
            boolean r7 = r4.H()
            if (r7 == 0) goto Lfe
            int r7 = r4.x()
            r8 = 256(0x100, float:3.59E-43)
            if (r7 <= r8) goto L102
        Lfe:
            r23 = r11
            goto L414
        L102:
            boolean r1 = r4.D()
            boolean r7 = r4.E()
            boolean r8 = r4.F()
            if (r1 != 0) goto L117
            if (r7 != 0) goto L117
            if (r8 == 0) goto L115
            goto L117
        L115:
            r15 = r11
            goto L118
        L117:
            r15 = 1
        L118:
            if (r25 == 0) goto L13d
            if (r15 != 0) goto L13d
            Re.m0 r0 = r2.j()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            boolean r2 = r4.H()
            if (r2 == 0) goto L133
            int r2 = r4.x()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            goto L134
        L133:
            r10 = 0
        L134:
            Re.o0 r0 = r0.f17987H
            java.lang.String r2 = "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"
            r0.c(r2, r1, r10)
            r15 = 1
            return r15
        L13d:
            java.lang.String r1 = r21.I()
            boolean r7 = r4.G()
            if (r7 == 0) goto L162
            com.google.android.gms.internal.measurement.l1 r7 = r4.A()
            java.lang.Boolean r5 = Re.AbstractC1901d.b(r5, r7)
            if (r5 != 0) goto L156
        L151:
            r23 = r11
        L153:
            r10 = 0
            goto L3c1
        L156:
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L162
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
        L15e:
            r23 = r11
            goto L3c1
        L162:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            com.google.android.gms.internal.measurement.C3 r6 = r4.C()
            java.util.Iterator r6 = r6.iterator()
        L16f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L19f
            java.lang.Object r7 = r6.next()
            com.google.android.gms.internal.measurement.k1 r7 = (com.google.android.gms.internal.measurement.C4631k1) r7
            java.lang.String r8 = r7.y()
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L197
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.o0 r5 = r5.f17994j
            java.lang.String r6 = "null or empty param name in filter. event"
            r5.a(r1, r6)
            goto L151
        L197:
            java.lang.String r7 = r7.y()
            r5.add(r7)
            goto L16f
        L19f:
            F.a r6 = new F.a
            r6.<init>()
            com.google.android.gms.internal.measurement.C3 r7 = r21.J()
            java.util.Iterator r7 = r7.iterator()
        L1ac:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L22d
            java.lang.Object r8 = r7.next()
            com.google.android.gms.internal.measurement.L1 r8 = (com.google.android.gms.internal.measurement.L1) r8
            java.lang.String r9 = r8.J()
            boolean r9 = r5.contains(r9)
            if (r9 == 0) goto L1ac
            boolean r9 = r8.O()
            if (r9 == 0) goto L1e0
            java.lang.String r9 = r8.J()
            boolean r10 = r8.O()
            if (r10 == 0) goto L1db
            long r16 = r8.F()
            java.lang.Long r8 = java.lang.Long.valueOf(r16)
            goto L1dc
        L1db:
            r8 = 0
        L1dc:
            r6.put(r9, r8)
            goto L1ac
        L1e0:
            boolean r9 = r8.M()
            if (r9 == 0) goto L1fe
            java.lang.String r9 = r8.J()
            boolean r10 = r8.M()
            if (r10 == 0) goto L1f9
            double r16 = r8.t()
            java.lang.Double r8 = java.lang.Double.valueOf(r16)
            goto L1fa
        L1f9:
            r8 = 0
        L1fa:
            r6.put(r9, r8)
            goto L1ac
        L1fe:
            boolean r9 = r8.Q()
            if (r9 == 0) goto L210
            java.lang.String r9 = r8.J()
            java.lang.String r8 = r8.K()
            r6.put(r9, r8)
            goto L1ac
        L210:
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r7 = r8.J()
            java.lang.String r6 = r6.f(r7)
            Re.o0 r5 = r5.f17994j
            java.lang.String r7 = "Unknown value for param. event, param"
            r5.c(r7, r1, r6)
            goto L151
        L22d:
            com.google.android.gms.internal.measurement.C3 r5 = r4.C()
            java.util.Iterator r5 = r5.iterator()
        L235:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L3bd
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.measurement.k1 r7 = (com.google.android.gms.internal.measurement.C4631k1) r7
            boolean r8 = r7.A()
            if (r8 == 0) goto L24f
            boolean r8 = r7.z()
            if (r8 == 0) goto L24f
            r8 = 1
            goto L250
        L24f:
            r8 = r11
        L250:
            java.lang.String r9 = r7.y()
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L26d
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.o0 r5 = r5.f17994j
            java.lang.String r6 = "Event has empty param name. event"
            r5.a(r1, r6)
            goto L151
        L26d:
            java.lang.Object r10 = r6.get(r9)
            boolean r12 = r10 instanceof java.lang.Long
            if (r12 == 0) goto L2b0
            boolean r12 = r7.B()
            if (r12 != 0) goto L294
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r6 = r6.f(r9)
            Re.o0 r5 = r5.f17994j
            java.lang.String r7 = "No number filter for long param. event, param"
            r5.c(r7, r1, r6)
            goto L151
        L294:
            java.lang.Long r10 = (java.lang.Long) r10
            long r9 = r10.longValue()
            com.google.android.gms.internal.measurement.l1 r7 = r7.w()
            java.lang.Boolean r7 = Re.AbstractC1901d.b(r9, r7)
            if (r7 != 0) goto L2a6
            goto L151
        L2a6:
            boolean r7 = r7.booleanValue()
            if (r7 != r8) goto L235
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            goto L15e
        L2b0:
            boolean r12 = r10 instanceof java.lang.Double
            if (r12 == 0) goto L2fa
            boolean r12 = r7.B()
            if (r12 != 0) goto L2d3
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r6 = r6.f(r9)
            Re.o0 r5 = r5.f17994j
            java.lang.String r7 = "No number filter for double param. event, param"
            r5.c(r7, r1, r6)
            goto L151
        L2d3:
            java.lang.Double r10 = (java.lang.Double) r10
            double r9 = r10.doubleValue()
            com.google.android.gms.internal.measurement.l1 r7 = r7.w()
            java.math.BigDecimal r12 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L2eb
            r12.<init>(r9)     // Catch: java.lang.NumberFormatException -> L2eb
            double r9 = java.lang.Math.ulp(r9)     // Catch: java.lang.NumberFormatException -> L2eb
            java.lang.Boolean r7 = Re.AbstractC1901d.e(r12, r7, r9)     // Catch: java.lang.NumberFormatException -> L2eb
            goto L2ec
        L2eb:
            r7 = 0
        L2ec:
            if (r7 != 0) goto L2f0
            goto L151
        L2f0:
            boolean r7 = r7.booleanValue()
            if (r7 != r8) goto L235
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            goto L15e
        L2fa:
            boolean r12 = r10 instanceof java.lang.String
            if (r12 == 0) goto L386
            boolean r12 = r7.D()
            if (r12 == 0) goto L315
            java.lang.String r10 = (java.lang.String) r10
            com.google.android.gms.internal.measurement.n1 r7 = r7.x()
            Re.m0 r9 = r2.j()
            java.lang.Boolean r7 = Re.AbstractC1901d.d(r10, r7, r9)
            r23 = r11
            goto L33e
        L315:
            boolean r12 = r7.B()
            if (r12 == 0) goto L36b
            java.lang.String r10 = (java.lang.String) r10
            boolean r12 = Re.j4.S(r10)
            if (r12 == 0) goto L350
            com.google.android.gms.internal.measurement.l1 r7 = r7.w()
            boolean r9 = Re.j4.S(r10)
            if (r9 != 0) goto L331
        L32d:
            r23 = r11
        L32f:
            r7 = 0
            goto L33e
        L331:
            java.math.BigDecimal r9 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L32d
            r9.<init>(r10)     // Catch: java.lang.NumberFormatException -> L32d
            r23 = r11
            r11 = 0
            java.lang.Boolean r7 = Re.AbstractC1901d.e(r9, r7, r11)     // Catch: java.lang.NumberFormatException -> L32f
        L33e:
            if (r7 != 0) goto L342
            goto L153
        L342:
            boolean r7 = r7.booleanValue()
            if (r7 != r8) goto L34c
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            goto L3c1
        L34c:
            r11 = r23
            goto L235
        L350:
            r23 = r11
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r6 = r6.f(r9)
            Re.o0 r5 = r5.f17994j
            java.lang.String r7 = "Invalid param value for number filter. event, param"
            r5.c(r7, r1, r6)
            goto L153
        L36b:
            r23 = r11
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r6 = r6.f(r9)
            Re.o0 r5 = r5.f17994j
            java.lang.String r7 = "No filter for String param. event, param"
            r5.c(r7, r1, r6)
            goto L153
        L386:
            r23 = r11
            if (r10 != 0) goto L3a4
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r6 = r6.f(r9)
            Re.o0 r5 = r5.f17987H
            java.lang.String r7 = "Missing param for filter. event, param"
            r5.c(r7, r1, r6)
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            goto L3c1
        L3a4:
            Re.m0 r5 = r2.j()
            Re.f0 r6 = r13.f17603y
            java.lang.String r1 = r6.c(r1)
            Re.f0 r6 = r13.f17603y
            java.lang.String r6 = r6.f(r9)
            Re.o0 r5 = r5.f17994j
            java.lang.String r7 = "Unknown param type. event, param"
            r5.c(r7, r1, r6)
            goto L153
        L3bd:
            r23 = r11
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
        L3c1:
            Re.m0 r1 = r2.j()
            if (r10 != 0) goto L3ca
            java.lang.String r2 = "null"
            goto L3cb
        L3ca:
            r2 = r10
        L3cb:
            Re.o0 r1 = r1.f17987H
            java.lang.String r5 = "Event filter result"
            r1.a(r2, r5)
            if (r10 != 0) goto L3d5
            return r23
        L3d5:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.f17792c = r1
            boolean r2 = r10.booleanValue()
            if (r2 != 0) goto L3e1
        L3df:
            r15 = 1
            goto L413
        L3e1:
            r0.f17793d = r1
            if (r15 == 0) goto L3df
            boolean r1 = r21.M()
            if (r1 == 0) goto L3df
            long r1 = r21.F()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r2 = r4.E()
            if (r2 == 0) goto L406
            if (r3 == 0) goto L403
            boolean r2 = r4.G()
            if (r2 == 0) goto L403
            r1 = r19
        L403:
            r0.f17795f = r1
            goto L3df
        L406:
            if (r3 == 0) goto L410
            boolean r2 = r4.G()
            if (r2 == 0) goto L410
            r1 = r20
        L410:
            r0.f17794e = r1
            goto L3df
        L413:
            return r15
        L414:
            Re.m0 r0 = r2.j()
            Re.n0 r1 = Re.C1947m0.m(r1)
            boolean r2 = r4.H()
            if (r2 == 0) goto L42b
            int r2 = r4.x()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            goto L42c
        L42b:
            r10 = 0
        L42c:
            java.lang.String r2 = java.lang.String.valueOf(r10)
            Re.o0 r0 = r0.f17994j
            java.lang.String r3 = "Invalid event filter ID. appId, id"
            r0.c(r3, r1, r2)
            return r23
    }
}
