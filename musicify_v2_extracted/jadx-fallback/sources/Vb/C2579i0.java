package Vb;

/* JADX INFO: renamed from: Vb.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2579i0 {
    public static final void a(O0.i r17, p003a0.g r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, V0.C2558y r22, p199j7.a r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r17
            r2 = r18
            java.lang.String r0 = "artworkShape"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 580723870(0x229d249e, float:4.2593705E-18)
            r3 = r24
            z0.q r7 = r3.i(r0)
            boolean r0 = r7.O(r1)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r25 | r0
            boolean r3 = r7.O(r2)
            if (r3 == 0) goto L26
            r3 = 32
            goto L28
        L26:
            r3 = 16
        L28:
            r0 = r0 | r3
            r10 = r19
            boolean r3 = r7.O(r10)
            if (r3 == 0) goto L34
            r3 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r3 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r3
            r11 = r20
            boolean r3 = r7.O(r11)
            if (r3 == 0) goto L42
            r3 = 2048(0x800, float:2.87E-42)
            goto L44
        L42:
            r3 = 1024(0x400, float:1.435E-42)
        L44:
            r0 = r0 | r3
            r12 = r21
            boolean r3 = r7.O(r12)
            if (r3 == 0) goto L50
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L52
        L50:
            r3 = 8192(0x2000, float:1.148E-41)
        L52:
            r0 = r0 | r3
            r13 = r22
            boolean r3 = r7.O(r13)
            if (r3 == 0) goto L5e
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L60
        L5e:
            r3 = 65536(0x10000, float:9.1835E-41)
        L60:
            r0 = r0 | r3
            r3 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 | r3
            r3 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r3
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r3) goto L7b
            boolean r0 = r7.j()
            if (r0 != 0) goto L74
            goto L7b
        L74:
            r7.I()
            r11 = r23
            goto Le1
        L7b:
            j7.a r0 = p199j7.a.SPECIFIC_RECTANGLE
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r7.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35826k
            r4 = 0
            O0.i r14 = S.J0.a(r1, r3, r4)
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r7.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r15 = r3.f35683h
            r3 = 2131165631(0x7f0701bf, float:1.7945485E38)
            float r3 = E1.M.f(r7, r3)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r7.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35629P
            K.M r16 = Bd.c.b(r5, r3)
            java.lang.Object r3 = r7.y(r4)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35665x
            r9 = 14
            r5 = 0
            r8 = 0
            w0.N r9 = p446w0.O.a(r3, r5, r7, r8, r9)
            Vb.h0 r2 = new Vb.h0
            r5 = r18
            r3 = r0
            r0 = r7
            r7 = r10
            r8 = r11
            r4 = r12
            r6 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r11 = r3
            r3 = 2086320912(0x7c5abb10, float:4.5428592E36)
            r4 = 1
            H0.h r7 = H0.i.c(r3, r4, r2, r0)
            r10 = 8
            r5 = 0
            r4 = r9
            r9 = 196608(0x30000, float:2.75506E-40)
            r8 = r0
            r2 = r14
            r3 = r15
            r6 = r16
            p446w0.T.a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r7 = r8
        Le1:
            z0.S0 r9 = r7.a0()
            if (r9 == 0) goto Lfb
            Vb.g0 r0 = new Vb.g0
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r8 = r25
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        Lfb:
            return
    }
}
