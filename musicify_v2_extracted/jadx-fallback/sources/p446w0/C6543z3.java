package p446w0;

/* JADX INFO: renamed from: w0.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6543z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f80031a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f80032b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f80033c = 0.0f;

    static {
            r0 = 2
            float r0 = (float) r0
            p446w0.C6543z3.f80031a = r0
            r1 = 12
            float r1 = (float) r1
            p446w0.C6543z3.f80032b = r1
            p446w0.C6543z3.f80033c = r0
            return
    }

    public static final void a(boolean r13, O0.i r14, boolean r15, p446w0.C6529x3 r16, p506z0.InterfaceC6988n r17, int r18, int r19) {
            r4 = r16
            r0 = 408580840(0x185a72e8, float:2.8233852E-24)
            r1 = r17
            z0.q r8 = r1.i(r0)
            boolean r0 = r8.c(r13)
            r1 = 2
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r18 | r0
            r2 = r19 & 4
            if (r2 == 0) goto L1e
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L2a
        L1e:
            boolean r3 = r8.O(r14)
            if (r3 == 0) goto L27
            r3 = 256(0x100, float:3.59E-43)
            goto L29
        L27:
            r3 = 128(0x80, float:1.8E-43)
        L29:
            r0 = r0 | r3
        L2a:
            r3 = r19 & 8
            if (r3 == 0) goto L31
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L3d
        L31:
            boolean r6 = r8.c(r15)
            if (r6 == 0) goto L3a
            r6 = 2048(0x800, float:2.87E-42)
            goto L3c
        L3a:
            r6 = 1024(0x400, float:1.435E-42)
        L3c:
            r0 = r0 | r6
        L3d:
            boolean r6 = r8.O(r4)
            if (r6 == 0) goto L46
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L48
        L46:
            r6 = 8192(0x2000, float:1.148E-41)
        L48:
            r0 = r0 | r6
            r6 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r6
            r6 = 74899(0x12493, float:1.04956E-40)
            r6 = r6 & r0
            r7 = 74898(0x12492, float:1.04954E-40)
            r9 = 1
            r11 = 0
            if (r6 == r7) goto L59
            r6 = r9
            goto L5a
        L59:
            r6 = r11
        L5a:
            r0 = r0 & r9
            boolean r0 = r8.s(r0, r6)
            if (r0 == 0) goto L116
            r8.z0()
            r0 = r18 & 1
            O0.i$a r12 = O0.i.a.f14365a
            if (r0 == 0) goto L76
            boolean r0 = r8.g0()
            if (r0 == 0) goto L71
            goto L76
        L71:
            r8.I()
            r0 = r15
            goto L7e
        L76:
            if (r2 == 0) goto L79
            r14 = r12
        L79:
            if (r3 == 0) goto L7c
            goto L7d
        L7c:
            r9 = r15
        L7d:
            r0 = r9
        L7e:
            r8.Z()
            if (r13 == 0) goto L89
            float r2 = p446w0.C6543z3.f80032b
            float r3 = (float) r1
            float r2 = r2 / r3
        L87:
            r5 = r2
            goto L8b
        L89:
            float r2 = (float) r11
            goto L87
        L8b:
            y0.A r2 = p486y0.A.FastSpatial
            I.E r6 = p446w0.U2.b(r2, r8)
            r10 = 12
            r7 = 0
            r9 = 0
            z0.D1 r2 = I.C1239g.a(r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto La0
            if (r13 == 0) goto La0
            long r5 = r4.f79963a
            goto Lb0
        La0:
            if (r0 == 0) goto La7
            if (r13 != 0) goto La7
            long r5 = r4.f79964b
            goto Lb0
        La7:
            if (r0 != 0) goto Lae
            if (r13 == 0) goto Lae
            long r5 = r4.f79965c
            goto Lb0
        Lae:
            long r5 = r4.f79966d
        Lb0:
            if (r0 == 0) goto Lc6
            r3 = 1194696477(0x47359f1d, float:46495.113)
            r8.P(r3)
            y0.A r3 = p486y0.A.DefaultEffects
            I.E r3 = p446w0.U2.b(r3, r8)
            z0.D1 r3 = H.W0.a(r5, r3, r8)
            r8.Y(r11)
            goto Ld8
        Lc6:
            r3 = 1194874138(0x4738551a, float:47189.1)
            r8.P(r3)
            V0.y r3 = new V0.y
            r3.<init>(r5)
            z0.t0 r3 = C4.f.j(r3, r8)
            r8.Y(r11)
        Ld8:
            O0.i r5 = r14.d1(r12)
            O0.i r5 = r5.d1(r12)
            O0.e r6 = O0.c.a.f14343e
            O0.i r1 = S.C2062f1.w(r5, r6, r1)
            float r5 = p446w0.C6543z3.f80031a
            O0.i r1 = S.O0.f(r1, r5)
            float r5 = p486y0.H.f84268a
            O0.i r1 = S.C2062f1.k(r1, r5)
            boolean r5 = r8.O(r3)
            boolean r6 = r8.O(r2)
            r5 = r5 | r6
            java.lang.Object r6 = r8.A()
            if (r5 != 0) goto L105
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L10e
        L105:
            o9.b r6 = new o9.b
            r5 = 1
            r6.<init>(r3, r5, r2)
            r8.t(r6)
        L10e:
            oi.l r6 = (p308oi.l) r6
            H1.n.c(r1, r6, r8, r11)
            r3 = r0
        L114:
            r2 = r14
            goto L11b
        L116:
            r8.I()
            r3 = r15
            goto L114
        L11b:
            z0.S0 r14 = r8.a0()
            if (r14 == 0) goto L12d
            w0.y3 r0 = new w0.y3
            r1 = r13
            r5 = r18
            r6 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14.f85921d = r0
        L12d:
            return
    }
}
