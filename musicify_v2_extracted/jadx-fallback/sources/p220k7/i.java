package p220k7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static final void a(U0.d r12, p308oi.a<kotlin.Unit> r13, p268mh.C5525w r14, java.lang.String r15, O0.i r16, p506z0.InterfaceC6988n r17, int r18, int r19) {
            r3 = r15
            r11 = r18
            java.lang.String r0 = "onDismiss"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r15, r0)
            r0 = 823710825(0x3118d469, float:2.2239652E-9)
            r2 = r17
            z0.q r9 = r2.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L25
            boolean r0 = r9.O(r12)
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r11
            goto L26
        L25:
            r0 = r11
        L26:
            r2 = r11 & 48
            if (r2 != 0) goto L36
            boolean r2 = r9.C(r13)
            if (r2 == 0) goto L33
            r2 = 32
            goto L35
        L33:
            r2 = 16
        L35:
            r0 = r0 | r2
        L36:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L46
            boolean r2 = r9.O(r14)
            if (r2 == 0) goto L43
            r2 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r2 = 128(0x80, float:1.8E-43)
        L45:
            r0 = r0 | r2
        L46:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L56
            boolean r2 = r9.O(r15)
            if (r2 == 0) goto L53
            r2 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r2 = 1024(0x400, float:1.435E-42)
        L55:
            r0 = r0 | r2
        L56:
            r2 = r19 & 16
            if (r2 == 0) goto L5f
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L5c:
            r4 = r16
            goto L71
        L5f:
            r4 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L5c
            r4 = r16
            boolean r5 = r9.O(r4)
            if (r5 == 0) goto L6e
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L70
        L6e:
            r5 = 8192(0x2000, float:1.148E-41)
        L70:
            r0 = r0 | r5
        L71:
            r5 = r0 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r6) goto L83
            boolean r5 = r9.j()
            if (r5 != 0) goto L7e
            goto L83
        L7e:
            r9.I()
        L81:
            r5 = r4
            goto Le0
        L83:
            if (r2 == 0) goto L88
            O0.i$a r2 = O0.i.a.f14365a
            r4 = r2
        L88:
            r2 = 2132020016(0x7f140b30, float:1.9678383E38)
            java.lang.String r2 = O1.q.s(r9, r2)
            Sb.U4 r5 = new Sb.U4
            long r6 = V0.C2558y.f23310h
            Rb.b r8 = Rb.C1874c.a(r9)
            if (r8 != 0) goto L9a
            goto La9
        L9a:
            boolean r6 = r8.f16991a
            if (r6 == 0) goto La1
            float r6 = Ba.j0.f1145c
            goto La3
        La1:
            float r6 = Ba.j0.f1144b
        La3:
            long r7 = r8.f16992b
            long r6 = V0.C2558y.b(r7, r6)
        La9:
            r5.<init>(r14, r6)
            r6 = 2131166701(0x7f0705ed, float:1.7947655E38)
            float r6 = E1.M.f(r9, r6)
            r7 = 2131166700(0x7f0705ec, float:1.7947653E38)
            float r7 = E1.M.f(r9, r7)
            long r6 = Ei.k0.b(r6, r7)
            O1.h r8 = new O1.h
            r8.<init>(r6)
            r7 = r8
            a0.g r8 = p003a0.h.f28635a
            r6 = r0 & 14
            r10 = 12607488(0xc06000, float:1.7666854E-38)
            r6 = r6 | r10
            r10 = r0 & 112(0x70, float:1.57E-43)
            r6 = r6 | r10
            r10 = r0 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r10
            int r0 = r0 << 3
            r10 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r10
            r10 = r6 | r0
            r6 = 0
            r0 = r12
            r1 = r13
            Sb.C2173d.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L81
        Le0:
            z0.S0 r8 = r9.a0()
            if (r8 == 0) goto Lf4
            k7.h r0 = new k7.h
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r7 = r19
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        Lf4:
            return
    }
}
