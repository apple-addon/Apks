package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 {
    public static final void a(O0.i.a r16, java.lang.String r17, p308oi.a r18, p506z0.InterfaceC6988n r19, int r20) {
            r2 = r17
            r3 = r18
            java.lang.String r0 = "onLinkClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 926358368(0x37371b60, float:1.0914024E-5)
            r1 = r19
            z0.q r12 = r1.i(r0)
            r0 = r20 | 6
            boolean r1 = r12.O(r2)
            if (r1 == 0) goto L1d
            r1 = 32
            goto L1f
        L1d:
            r1 = 16
        L1f:
            r0 = r0 | r1
            boolean r1 = r12.C(r3)
            if (r1 == 0) goto L29
            r1 = 256(0x100, float:3.59E-43)
            goto L2b
        L29:
            r1 = 128(0x80, float:1.8E-43)
        L2b:
            r0 = r0 | r1
            r1 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r1 != r4) goto L40
            boolean r1 = r12.j()
            if (r1 != 0) goto L39
            goto L40
        L39:
            r12.I()
            r1 = r16
            goto Lbd
        L40:
            O0.i$a r1 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r1, r4)
            float r5 = p221k8.g2.f62365a
            r6 = 0
            r7 = 2
            O0.i r4 = S.C2062f1.h(r4, r5, r6, r7)
            java.lang.String r5 = "ticket_link"
            O0.i r4 = com.apple.android.music.utils.ExtensionsKt.b(r4, r5, r12)
            r5 = 2131166736(0x7f070610, float:1.7947726E38)
            float r5 = E1.M.f(r12, r5)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r7 = r12.y(r6)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35629P
            z0.E1 r14 = Rb.n.f17011f
            java.lang.Object r9 = r12.y(r14)
            bc.f r9 = (p036bc.f) r9
            a0.g r9 = r9.f35685j
            O0.i r15 = K.E.a(r5, r7, r4, r9)
            S.T0 r4 = p446w0.C.f78010a
            java.lang.Object r4 = r12.y(r6)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.l
            r6 = 1025758986(0x3d23d70a, float:0.04)
            long r4 = V0.C2558y.b(r4, r6)
            r8 = 0
            r10 = 0
            r6 = 0
            r13 = 14
            w0.B r7 = p446w0.C.a(r4, r6, r8, r10, r12, r13)
            java.lang.Object r4 = r12.y(r14)
            bc.f r4 = (p036bc.f) r4
            a0.g r6 = r4.f35685j
            k8.e2 r4 = new k8.e2
            r4.<init>(r2)
            r5 = -1972972720(0xffffffff8a66d350, float:-1.1113841E-32)
            r8 = 1
            H0.h r4 = H0.i.c(r5, r8, r4, r12)
            int r0 = r0 >> 6
            r0 = r0 & 14
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r14 = r0 | r5
            r10 = 0
            r11 = 0
            r5 = 0
            r8 = 0
            r9 = 0
            r13 = r12
            r12 = r4
            r4 = r15
            r15 = 484(0x1e4, float:6.78E-43)
            p446w0.L.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r12 = r13
        Lbd:
            z0.S0 r6 = r12.a0()
            if (r6 == 0) goto Lcf
            com.apple.android.music.collection2.fragment.e r0 = new com.apple.android.music.collection2.fragment.e
            r5 = 2
            r3 = r18
            r4 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lcf:
            return
    }
}
