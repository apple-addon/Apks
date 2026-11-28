package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4625j2 implements Re.Q, com.airbnb.epoxy.b0, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.google.android.gms.internal.measurement.C4632k2 f53784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ com.google.android.gms.internal.measurement.C4625j2 f53785c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p280nb.c f53786d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53787a;

    static {
            com.google.android.gms.internal.measurement.j2 r0 = new com.google.android.gms.internal.measurement.j2
            r1 = 6
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.C4625j2.f53785c = r0
            return
    }

    public /* synthetic */ C4625j2(int r1) {
            r0 = this;
            r0.f53787a = r1
            r0.<init>()
            return
    }

    public static final fk.F b(p044bk.c r2, java.lang.String r3) {
            fk.F r0 = new fk.F
            fk.G r1 = new fk.G
            r1.<init>(r2)
            r0.<init>(r3, r1)
            return r0
    }

    public static final java.lang.Object c(Qj.E0 r4, p308oi.q r5, java.lang.Throwable r6, p150gi.c r7) {
            boolean r0 = r7 instanceof Qj.C1845u
            if (r0 == 0) goto L13
            r0 = r7
            Qj.u r0 = (Qj.C1845u) r0
            int r1 = r0.f16217c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16217c = r1
            goto L18
        L13:
            Qj.u r0 = new Qj.u
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f16216b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16217c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Throwable r6 = r0.f16215a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r7)
            r0.f16215a = r6     // Catch: java.lang.Throwable -> L29
            r0.f16217c = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L44:
            if (r6 == 0) goto L4b
            if (r6 == r4) goto L4b
            L0.a.g(r4, r6)
        L4b:
            throw r4
    }

    public static byte[] d(byte[] r59, byte[] r60) {
            r0 = r59
            r1 = r60
            int r2 = r0.length
            r3 = 32
            if (r2 != r3) goto L221
            r2 = 0
            long r4 = f(r2, r0)
            r6 = 67108863(0x3ffffff, double:3.31561837E-316)
            long r4 = r4 & r6
            r8 = 3
            long r9 = f(r8, r0)
            r11 = 2
            long r9 = r9 >> r11
            r12 = 67108611(0x3ffff03, double:3.3156059E-316)
            long r9 = r9 & r12
            r12 = 6
            long r13 = f(r12, r0)
            r15 = 4
            long r13 = r13 >> r15
            r16 = 67092735(0x3ffc0ff, double:3.31482154E-316)
            long r13 = r13 & r16
            r16 = r3
            r3 = 9
            long r17 = f(r3, r0)
            long r17 = r17 >> r12
            r19 = 66076671(0x3f03fff, double:3.2646213E-316)
            long r17 = r17 & r19
            r19 = r6
            r6 = 12
            long r21 = f(r6, r0)
            r7 = 8
            long r21 = r21 >> r7
            r23 = 1048575(0xfffff, double:5.18065E-318)
            long r21 = r21 & r23
            r23 = 5
            long r25 = r9 * r23
            long r27 = r13 * r23
            long r29 = r17 * r23
            long r31 = r21 * r23
            r33 = r11
            r11 = 17
            r34 = r7
            byte[] r7 = new byte[r11]
            r35 = 0
            r45 = r15
            r37 = r35
            r39 = r37
            r41 = r39
            r43 = r41
            r15 = r2
        L68:
            int r6 = r1.length
            r3 = 16
            r12 = 24
            r48 = 26
            if (r15 >= r6) goto L156
            int r6 = r1.length
            int r6 = r6 - r15
            int r6 = java.lang.Math.min(r3, r6)
            java.lang.System.arraycopy(r1, r15, r7, r2, r6)
            r49 = 1
            r7[r6] = r49
            if (r6 == r3) goto L85
            int r6 = r6 + 1
            java.util.Arrays.fill(r7, r6, r11, r2)
        L85:
            long r49 = f(r2, r7)
            long r49 = r49 & r19
            long r43 = r43 + r49
            long r49 = f(r8, r7)
            long r49 = r49 >> r33
            long r49 = r49 & r19
            long r35 = r35 + r49
            r6 = 6
            long r49 = f(r6, r7)
            long r49 = r49 >> r45
            long r49 = r49 & r19
            long r37 = r37 + r49
            r47 = r6
            r6 = 9
            long r49 = f(r6, r7)
            long r49 = r49 >> r47
            long r49 = r49 & r19
            long r39 = r39 + r49
            r6 = 12
            long r49 = f(r6, r7)
            long r49 = r49 >> r34
            long r49 = r49 & r19
            r3 = r7[r3]
            int r3 = r3 << r12
            r51 = r9
            long r8 = (long) r3
            long r8 = r49 | r8
            long r41 = r41 + r8
            long r8 = r43 * r4
            long r49 = r35 * r31
            long r49 = r49 + r8
            long r8 = r37 * r29
            long r8 = r8 + r49
            long r49 = r39 * r27
            long r49 = r49 + r8
            long r8 = r41 * r25
            long r8 = r8 + r49
            long r49 = r43 * r51
            long r53 = r35 * r4
            long r53 = r53 + r49
            long r49 = r37 * r31
            long r49 = r49 + r53
            long r53 = r39 * r29
            long r53 = r53 + r49
            long r49 = r41 * r27
            long r49 = r49 + r53
            long r53 = r43 * r13
            long r55 = r35 * r51
            long r55 = r55 + r53
            long r53 = r37 * r4
            long r53 = r53 + r55
            long r55 = r39 * r31
            long r55 = r55 + r53
            long r53 = r41 * r29
            long r53 = r53 + r55
            long r55 = r43 * r17
            long r57 = r35 * r13
            long r57 = r57 + r55
            long r55 = r37 * r51
            long r55 = r55 + r57
            long r57 = r39 * r4
            long r57 = r57 + r55
            long r55 = r41 * r31
            long r55 = r55 + r57
            long r43 = r43 * r21
            long r35 = r35 * r17
            long r35 = r35 + r43
            long r37 = r37 * r13
            long r37 = r37 + r35
            long r39 = r39 * r51
            long r39 = r39 + r37
            long r41 = r41 * r4
            long r41 = r41 + r39
            long r35 = r8 >> r48
            long r8 = r8 & r19
            long r49 = r49 + r35
            long r35 = r49 >> r48
            long r37 = r49 & r19
            long r53 = r53 + r35
            long r35 = r53 >> r48
            long r39 = r53 & r19
            long r55 = r55 + r35
            long r35 = r55 >> r48
            long r43 = r55 & r19
            long r41 = r41 + r35
            long r35 = r41 >> r48
            long r41 = r41 & r19
            long r35 = r35 * r23
            long r35 = r35 + r8
            long r8 = r35 >> r48
            long r35 = r35 & r19
            long r8 = r37 + r8
            int r15 = r15 + 16
            r37 = r39
            r39 = r43
            r3 = 9
            r12 = 6
            r43 = r35
            r35 = r8
            r9 = r51
            r8 = 3
            goto L68
        L156:
            long r4 = r35 >> r48
            long r6 = r35 & r19
            long r37 = r37 + r4
            long r4 = r37 >> r48
            long r8 = r37 & r19
            long r39 = r39 + r4
            long r4 = r39 >> r48
            long r10 = r39 & r19
            long r41 = r41 + r4
            long r4 = r41 >> r48
            long r13 = r41 & r19
            long r4 = r4 * r23
            long r4 = r4 + r43
            long r17 = r4 >> r48
            long r4 = r4 & r19
            long r6 = r6 + r17
            long r23 = r4 + r23
            long r17 = r23 >> r48
            long r21 = r23 & r19
            long r17 = r6 + r17
            long r23 = r17 >> r48
            long r17 = r17 & r19
            long r23 = r8 + r23
            long r25 = r23 >> r48
            long r23 = r23 & r19
            long r25 = r10 + r25
            long r27 = r25 >> r48
            long r19 = r25 & r19
            long r27 = r13 + r27
            r25 = 67108864(0x4000000, double:3.3156184E-316)
            long r27 = r27 - r25
            r1 = 63
            r25 = r13
            long r12 = r27 >> r1
            long r4 = r4 & r12
            long r6 = r6 & r12
            long r8 = r8 & r12
            long r10 = r10 & r12
            long r25 = r25 & r12
            long r12 = ~r12
            long r21 = r21 & r12
            long r4 = r4 | r21
            long r17 = r17 & r12
            long r6 = r6 | r17
            long r17 = r23 & r12
            long r8 = r8 | r17
            long r17 = r19 & r12
            long r10 = r10 | r17
            long r12 = r27 & r12
            long r12 = r25 | r12
            long r17 = r6 << r48
            long r4 = r4 | r17
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r17
            r47 = 6
            long r6 = r6 >> r47
            r1 = 20
            long r19 = r8 << r1
            long r6 = r6 | r19
            long r6 = r6 & r17
            r46 = 12
            long r8 = r8 >> r46
            r14 = 14
            long r19 = r10 << r14
            long r8 = r8 | r19
            long r8 = r8 & r17
            r14 = 18
            long r10 = r10 >> r14
            long r12 = r12 << r34
            long r10 = r10 | r12
            long r10 = r10 & r17
            long r12 = f(r3, r0)
            long r12 = r12 + r4
            long r4 = r12 & r17
            long r19 = f(r1, r0)
            long r19 = r19 + r6
            long r6 = r12 >> r16
            long r19 = r19 + r6
            long r6 = r19 & r17
            r15 = 24
            long r12 = f(r15, r0)
            long r12 = r12 + r8
            long r8 = r19 >> r16
            long r12 = r12 + r8
            long r8 = r12 & r17
            r1 = 28
            long r0 = f(r1, r0)
            long r0 = r0 + r10
            long r10 = r12 >> r16
            long r0 = r0 + r10
            long r0 = r0 & r17
            byte[] r3 = new byte[r3]
            h(r4, r3, r2)
            r2 = r45
            h(r6, r3, r2)
            r2 = r34
            h(r8, r3, r2)
            r6 = 12
            h(r0, r3, r6)
            return r3
        L221:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The key length in bytes must be 32."
            r0.<init>(r1)
            throw r0
    }

    public static final boolean e(p291o1.E r1) {
            o1.E r0 = r1.f66495j
            if (r0 == 0) goto L18
            o1.E r0 = r1.H()
            if (r0 == 0) goto Ld
            o1.E r0 = r0.f66495j
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L16
            o1.J r1 = r1.f66496j0
            boolean r1 = r1.f66530b
            if (r1 == 0) goto L18
        L16:
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    public static long f(int r2, byte[] r3) {
            r0 = r3[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r1 = r2 + 1
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            int r1 = r2 + 2
            r1 = r3[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            int r2 = r2 + 3
            r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            r2 = r2 | r0
            long r2 = (long) r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            return r2
    }

    public static final O0.i g(p410u0.m r15, boolean r16) {
            O0.i$a r0 = O0.i.a.f14365a
            u0.i r1 = new u0.i
            java.lang.String r6 = "onPull$material(F)F"
            r7 = 0
            r2 = 1
            java.lang.Class<u0.m> r4 = p410u0.m.class
            java.lang.String r5 = "onPull"
            r3 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            u0.j r8 = new u0.j
            java.lang.String r13 = "onRelease$material(F)F"
            r14 = 4
            r9 = 2
            java.lang.Class<u0.m> r11 = p410u0.m.class
            java.lang.String r12 = "onRelease"
            r10 = r15
            r8.<init>(r9, r10, r11, r12, r13, r14)
            u0.k r15 = new u0.k
            r2 = r16
            r15.<init>(r1, r8, r2)
            r1 = 0
            O0.i r15 = p154h1.f.a(r0, r15, r1)
            return r15
    }

    public static void h(long r4, byte[] r6, int r7) {
            r0 = 0
        L1:
            r1 = 4
            if (r0 >= r1) goto L13
            int r1 = r7 + r0
            r2 = 255(0xff, double:1.26E-321)
            long r2 = r2 & r4
            int r2 = (int) r2
            byte r2 = (byte) r2
            r6[r1] = r2
            int r0 = r0 + 1
            r1 = 8
            long r4 = r4 >> r1
            goto L1
        L13:
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f53787a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.K5 r2 = com.google.android.gms.internal.measurement.K5.f53543b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.J5 r2 = (com.google.android.gms.internal.measurement.J5) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            Ve.l r3 = (Ve.l) r3
            ge.K r2 = (p146ge.K) r2
            ge.b r1 = p038be.Q.f35930H
            android.os.IInterface r1 = r2.z()
            ge.j r1 = (p146ge.C5001j) r1
            ke.c r2 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            r2 = 1
            r1.M3(r0, r2)
            r1 = 0
            r3.b(r1)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public /* bridge */ /* synthetic */ void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            return
    }
}
