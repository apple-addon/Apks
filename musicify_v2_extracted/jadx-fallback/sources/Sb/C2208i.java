package Sb;

/* JADX INFO: renamed from: Sb.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2208i {
    public static final void a(H0.h r14, p308oi.a r15, boolean r16, long r17, p506z0.InterfaceC6988n r19, int r20, int r21) {
            r0 = r20
            java.lang.String r3 = "onClick"
            kotlin.jvm.internal.l.g(r15, r3)
            r3 = 699477404(0x29b12d9c, float:7.868291E-14)
            r4 = r19
            z0.q r8 = r4.i(r3)
            r3 = r0 & 6
            if (r3 != 0) goto L1f
            boolean r3 = r8.C(r14)
            if (r3 == 0) goto L1c
            r3 = 4
            goto L1d
        L1c:
            r3 = 2
        L1d:
            r3 = r3 | r0
            goto L20
        L1f:
            r3 = r0
        L20:
            r4 = r0 & 48
            if (r4 != 0) goto L30
            boolean r4 = r8.C(r15)
            if (r4 == 0) goto L2d
            r4 = 32
            goto L2f
        L2d:
            r4 = 16
        L2f:
            r3 = r3 | r4
        L30:
            r4 = r21 & 4
            r5 = 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L3b
            r3 = r3 | 384(0x180, float:5.38E-43)
        L38:
            r6 = r16
            goto L4c
        L3b:
            r6 = r0 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L38
            r6 = r16
            boolean r7 = r8.c(r6)
            if (r7 == 0) goto L49
            r7 = r5
            goto L4b
        L49:
            r7 = 128(0x80, float:1.8E-43)
        L4b:
            r3 = r3 | r7
        L4c:
            r7 = r21 & 8
            if (r7 == 0) goto L55
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L52:
            r9 = r17
            goto L67
        L55:
            r9 = r0 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L52
            r9 = r17
            boolean r11 = r8.f(r9)
            if (r11 == 0) goto L64
            r11 = 2048(0x800, float:2.87E-42)
            goto L66
        L64:
            r11 = 1024(0x400, float:1.435E-42)
        L66:
            r3 = r3 | r11
        L67:
            r11 = r3 & 1171(0x493, float:1.641E-42)
            r12 = 1170(0x492, float:1.64E-42)
            if (r11 != r12) goto L7b
            boolean r11 = r8.j()
            if (r11 != 0) goto L74
            goto L7b
        L74:
            r8.I()
            r3 = r6
            r4 = r9
            goto Ldb
        L7b:
            r11 = 1
            if (r4 == 0) goto L80
            r4 = r11
            goto L81
        L80:
            r4 = r6
        L81:
            if (r7 == 0) goto L8e
            long r6 = V0.C2558y.f23310h
            r9 = 1045220557(0x3e4ccccd, float:0.2)
            long r6 = V0.C2558y.b(r6, r9)
            r12 = r6
            goto L8f
        L8e:
            r12 = r9
        L8f:
            O0.i$a r6 = O0.i.a.f14365a
            r7 = 295002225(0x11956071, float:2.3567492E-28)
            r8.P(r7)
            r7 = r3 & 896(0x380, float:1.256E-42)
            r9 = 0
            if (r7 != r5) goto L9e
            r5 = r11
            goto L9f
        L9e:
            r5 = r9
        L9f:
            java.lang.Object r10 = r8.A()
            if (r5 != 0) goto La9
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r5) goto Lb1
        La9:
            Sb.e r10 = new Sb.e
            r10.<init>(r4)
            r8.t(r10)
        Lb1:
            oi.l r10 = (p308oi.l) r10
            r8.Y(r9)
            O0.i r5 = p447w1.v.b(r6, r9, r10)
            Sb.h r6 = new Sb.h
            r6.<init>(r12, r14)
            r9 = -57779910(0xfffffffffc8e593a, float:-5.912927E36)
            H0.h r6 = H0.i.c(r9, r11, r6, r8)
            int r3 = r3 >> 3
            r3 = r3 & 14
            r9 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 | r9
            r9 = r3 | r7
            r3 = r5
            r5 = 0
            r7 = r6
            r6 = 0
            r10 = 56
            r2 = r15
            p446w0.N1.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = r4
            r4 = r12
        Ldb:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto Lee
            Sb.f r0 = new Sb.f
            r1 = r14
            r2 = r15
            r6 = r20
            r7 = r21
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r8.f85921d = r0
        Lee:
            return
    }
}
