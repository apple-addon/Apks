package S;

/* JADX INFO: renamed from: S.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2093u {
    public static final void a(O0.i r10, O0.e r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = 380139498(0x16a877ea, float:2.721754E-25)
            z0.q r0 = r13.i(r0)
            r1 = r15 & 1
            if (r1 == 0) goto Le
            r2 = r14 | 6
            goto L1e
        Le:
            r2 = r14 & 6
            if (r2 != 0) goto L1d
            boolean r2 = r0.O(r10)
            if (r2 == 0) goto L1a
            r2 = 4
            goto L1b
        L1a:
            r2 = 2
        L1b:
            r2 = r2 | r14
            goto L1e
        L1d:
            r2 = r14
        L1e:
            r3 = r15 & 2
            if (r3 == 0) goto L25
            r2 = r2 | 48
            goto L35
        L25:
            r5 = r14 & 48
            if (r5 != 0) goto L35
            boolean r5 = r0.O(r11)
            if (r5 == 0) goto L32
            r5 = 32
            goto L34
        L32:
            r5 = 16
        L34:
            r2 = r2 | r5
        L35:
            r2 = r2 | 384(0x180, float:5.38E-43)
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            r6 = 2048(0x800, float:2.87E-42)
            if (r5 != 0) goto L48
            boolean r5 = r0.C(r12)
            if (r5 == 0) goto L45
            r5 = r6
            goto L47
        L45:
            r5 = 1024(0x400, float:1.435E-42)
        L47:
            r2 = r2 | r5
        L48:
            r5 = r2 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            r8 = 0
            r9 = 1
            if (r5 == r7) goto L52
            r5 = r9
            goto L53
        L52:
            r5 = r8
        L53:
            r7 = r2 & 1
            boolean r5 = r0.s(r7, r5)
            if (r5 == 0) goto L8e
            if (r1 == 0) goto L5f
            O0.i$a r10 = O0.i.a.f14365a
        L5f:
            if (r3 == 0) goto L63
            O0.e r11 = O0.c.a.f14339a
        L63:
            m1.a0 r1 = S.C2076l.d(r11, r8)
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            if (r3 != r6) goto L6c
            goto L6d
        L6c:
            r9 = r8
        L6d:
            boolean r3 = r0.O(r1)
            r3 = r3 | r9
            java.lang.Object r5 = r0.A()
            if (r3 != 0) goto L7c
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r3) goto L84
        L7c:
            S.r r5 = new S.r
            r5.<init>(r1, r12)
            r0.t(r5)
        L84:
            oi.p r5 = (p308oi.p) r5
            r1 = r2 & 14
            p252m1.K0.a(r10, r5, r0, r1, r8)
        L8b:
            r1 = r10
            r2 = r11
            goto L92
        L8e:
            r0.I()
            goto L8b
        L92:
            z0.S0 r10 = r0.a0()
            if (r10 == 0) goto La2
            S.s r0 = new S.s
            r3 = r12
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
        La2:
            return
    }
}
