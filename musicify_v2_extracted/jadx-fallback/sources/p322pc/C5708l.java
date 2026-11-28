package p322pc;

/* JADX INFO: renamed from: pc.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5708l {
    public static final void a(boolean r16, java.lang.String r17, boolean r18, boolean r19, float r20, java.lang.String r21, H0.h r22, p506z0.InterfaceC6988n r23, int r24, int r25) {
            r1 = r16
            r12 = r24
            r0 = -573705854(0xffffffffddcdf182, float:-1.8549731E18)
            r2 = r23
            z0.q r13 = r2.i(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L1c
            boolean r0 = r13.c(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r12
            goto L1d
        L1c:
            r0 = r12
        L1d:
            r2 = r25 & 2
            if (r2 == 0) goto L26
            r0 = r0 | 48
        L23:
            r3 = r17
            goto L38
        L26:
            r3 = r12 & 48
            if (r3 != 0) goto L23
            r3 = r17
            boolean r4 = r13.O(r3)
            if (r4 == 0) goto L35
            r4 = 32
            goto L37
        L35:
            r4 = 16
        L37:
            r0 = r0 | r4
        L38:
            r4 = r25 & 4
            if (r4 == 0) goto L41
            r0 = r0 | 384(0x180, float:5.38E-43)
        L3e:
            r5 = r18
            goto L53
        L41:
            r5 = r12 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L3e
            r5 = r18
            boolean r6 = r13.c(r5)
            if (r6 == 0) goto L50
            r6 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r6 = 128(0x80, float:1.8E-43)
        L52:
            r0 = r0 | r6
        L53:
            r6 = r25 & 8
            if (r6 == 0) goto L5c
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L59:
            r7 = r19
            goto L6e
        L5c:
            r7 = r12 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L59
            r7 = r19
            boolean r8 = r13.c(r7)
            if (r8 == 0) goto L6b
            r8 = 2048(0x800, float:2.87E-42)
            goto L6d
        L6b:
            r8 = 1024(0x400, float:1.435E-42)
        L6d:
            r0 = r0 | r8
        L6e:
            r8 = r25 & 16
            if (r8 == 0) goto L77
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L74:
            r9 = r20
            goto L89
        L77:
            r9 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L74
            r9 = r20
            boolean r10 = r13.d(r9)
            if (r10 == 0) goto L86
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L88
        L86:
            r10 = 8192(0x2000, float:1.148E-41)
        L88:
            r0 = r0 | r10
        L89:
            r10 = r25 & 32
            r11 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto L93
            r0 = r0 | r11
        L90:
            r11 = r21
            goto La4
        L93:
            r11 = r11 & r12
            if (r11 != 0) goto L90
            r11 = r21
            boolean r14 = r13.O(r11)
            if (r14 == 0) goto La1
            r14 = 131072(0x20000, float:1.83671E-40)
            goto La3
        La1:
            r14 = 65536(0x10000, float:9.1835E-41)
        La3:
            r0 = r0 | r14
        La4:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r12
            if (r14 != 0) goto Lb8
            r14 = r22
            boolean r15 = r13.C(r14)
            if (r15 == 0) goto Lb4
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Lb6
        Lb4:
            r15 = 524288(0x80000, float:7.34684E-40)
        Lb6:
            r0 = r0 | r15
            goto Lba
        Lb8:
            r14 = r22
        Lba:
            r15 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r15
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r15) goto Ld4
            boolean r0 = r13.j()
            if (r0 != 0) goto Lca
            goto Ld4
        Lca:
            r13.I()
            r2 = r3
            r3 = r5
            r4 = r7
            r5 = r9
            r6 = r11
            goto L15e
        Ld4:
            r0 = 0
            if (r2 == 0) goto Ld8
            r3 = r0
        Ld8:
            if (r4 == 0) goto Ldb
            r5 = 1
        Ldb:
            if (r6 == 0) goto Ldf
            r6 = 1
            goto Le0
        Ldf:
            r6 = r7
        Le0:
            if (r8 == 0) goto Le6
            float r2 = p302oc.b.f67348r
            r8 = r2
            goto Le7
        Le6:
            r8 = r9
        Le7:
            if (r10 == 0) goto Leb
            r7 = r0
            goto Lec
        Leb:
            r7 = r11
        Lec:
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r0 = r13.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qj.l0 r2 = p263mc.O.f65276o
            z0.t0 r4 = C4.f.c(r2, r13)
            Qj.l0 r2 = p263mc.O.f65273k
            z0.t0 r2 = C4.f.c(r2, r13)
            Qj.l0 r9 = p263mc.O.f65274m
            z0.t0 r9 = C4.f.c(r9, r13)
            java.lang.Object r10 = r9.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            java.lang.Object r11 = r4.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r15 = 993623414(0x3b397d76, float:0.002830354)
            r13.P(r15)
            if (r10 == 0) goto L12d
            if (r1 == 0) goto L12d
            f3.b r10 = p302oc.a.f67304b
        L12b:
            r15 = r10
            goto L13b
        L12d:
            if (r11 == 0) goto L138
            z0.E1 r10 = X2.j.f25520e
            java.lang.Object r10 = r13.y(r10)
            f3.a r10 = (p114f3.a) r10
            goto L12b
        L138:
            f3.b r10 = p302oc.a.f67303a
            goto L12b
        L13b:
            r10 = 0
            r13.Y(r10)
            r1 = r0
            pc.k r0 = new pc.k
            r10 = r3
            r3 = r9
            r11 = r14
            r9 = r5
            r5 = r2
            r2 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1 = -1515928327(0xffffffffa5a4c4f9, float:-2.858294E-16)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r13)
            r1 = 48
            H1.n.d(r15, r0, r13, r1)
            r4 = r6
            r6 = r7
            r5 = r8
            r3 = r9
            r2 = r10
        L15e:
            z0.S0 r10 = r13.a0()
            if (r10 == 0) goto L172
            pc.d r0 = new pc.d
            r1 = r16
            r7 = r22
            r9 = r25
            r8 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L172:
            return
    }

    public static final X2.C2704f b(boolean r2, p506z0.InterfaceC6988n r3) {
            r0 = -1756140002(0xffffffff97536e1e, float:-6.8316764E-25)
            r3.P(r0)
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            Qj.l0 r0 = p263mc.O.f65276o
            z0.t0 r0 = C4.f.c(r0, r3)
            Qj.l0 r1 = p263mc.O.f65274m
            z0.t0 r1 = C4.f.c(r1, r3)
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L27
            if (r2 == 0) goto L27
            r2 = 1
            goto L28
        L27:
            r2 = 0
        L28:
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4b
            if (r2 != 0) goto L4b
            z0.E1 r2 = X2.j.f25520e
            java.lang.Object r2 = r3.y(r2)
            f3.a r2 = (p114f3.a) r2
            m3.a r2 = r2.f57849e
            X2.f r0 = new X2.f
            X2.F r1 = new X2.F
            r1.<init>(r2)
            r0.<init>(r1)
            goto L4c
        L4b:
            r0 = 0
        L4c:
            r3.J()
            return r0
    }
}
