package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 {
    public static final void a(p268mh.C5525w r20, p308oi.a r21, p506z0.InterfaceC6988n r22, int r23) {
            r2 = r20
            r5 = r21
            r7 = r23
            java.lang.String r0 = "onUpsellButtonClicked"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 40333614(0x267712e, float:1.7003681E-37)
            r1 = r22
            z0.q r8 = r1.i(r0)
            boolean r0 = r8.O(r2)
            r1 = 4
            r3 = 2
            if (r0 == 0) goto L1e
            r0 = r1
            goto L1f
        L1e:
            r0 = r3
        L1f:
            r0 = r0 | r7
            boolean r4 = r8.C(r5)
            if (r4 == 0) goto L29
            r4 = 32
            goto L2b
        L29:
            r4 = 16
        L2b:
            r0 = r0 | r4
            r4 = r0 & 19
            r9 = 18
            if (r4 != r9) goto L40
            boolean r4 = r8.j()
            if (r4 != 0) goto L39
            goto L40
        L39:
            r8.I()
            r17 = r8
            goto L122
        L40:
            ja.a1 r4 = p202ja.a1.f60659a
            r4.getClass()
            Qj.g r4 = p202ja.a1.a()
            r9 = 48
            java.lang.String r10 = ""
            z0.t0 r4 = p333q3.b.b(r4, r10, r8, r9)
            java.lang.Object r9 = r4.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r10 = 1735169463(0x676c95b7, float:1.11724024E24)
            r8.P(r10)
            boolean r9 = r8.O(r9)
            java.lang.Object r10 = r8.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            r12 = 0
            if (r9 != 0) goto L6c
            if (r10 != r11) goto L8e
        L6c:
            java.lang.Object r9 = r4.getValue()
            java.lang.String r9 = (java.lang.String) r9
            int r9 = r9.length()
            if (r9 != 0) goto L82
            com.apple.android.music.utils.x r9 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r10 = com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE
            if (r9 != r10) goto L82
            r9 = 1
            goto L83
        L82:
            r9 = r12
        L83:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            z0.C0 r10 = C4.f.h(r9)
            r8.t(r10)
        L8e:
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r8.Y(r12)
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r9 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_US
            java.lang.String r9 = r9.getStoreFrontId()
            lb.b r14 = D1.v.e()
            java.lang.String r14 = r14.k()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r14)
            if (r9 == 0) goto Lab
            r9 = 2132018721(0x7f140621, float:1.9675757E38)
            goto Lae
        Lab:
            r9 = 2132018720(0x7f140620, float:1.9675755E38)
        Lae:
            java.lang.String r9 = O1.q.s(r8, r9)
            boolean r14 = Rb.I.a(r8)
            O0.i$a r15 = O0.i.a.f14365a
            r13 = 0
            if (r2 == 0) goto Lc0
            r6 = 6
            O0.i r15 = Gj.f.k(r15, r2, r13, r6)
        Lc0:
            Sb.v r6 = Sb.C2298v.f20504a
            r6.getClass()
            r6 = 390(0x186, float:5.47E-43)
            S.T0 r13 = Sb.C2298v.e(r12, r13, r8, r6, r3)
            r3 = 1735196812(0x676d008c, float:1.11921094E24)
            r8.P(r3)
            boolean r3 = r8.c(r14)
            r6 = r0 & 14
            if (r6 != r1) goto Ldb
            r1 = 1
            goto Ldc
        Ldb:
            r1 = r12
        Ldc:
            r1 = r1 | r3
            boolean r3 = r8.O(r9)
            r1 = r1 | r3
            boolean r3 = r8.O(r10)
            r1 = r1 | r3
            boolean r3 = r8.O(r4)
            r1 = r1 | r3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r3 = 32
            if (r0 != r3) goto Lf4
            r0 = 1
            goto Lf5
        Lf4:
            r0 = r12
        Lf5:
            r0 = r0 | r1
            java.lang.Object r1 = r8.A()
            if (r0 != 0) goto Lfe
            if (r1 != r11) goto L10a
        Lfe:
            com.apple.android.music.library3.e1 r0 = new com.apple.android.music.library3.e1
            r3 = r9
            r6 = r10
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.t(r0)
            r1 = r0
        L10a:
            r16 = r1
            oi.l r16 = (p308oi.l) r16
            r8.Y(r12)
            r14 = 0
            r17 = r8
            r8 = r15
            r15 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r10 = r13
            r13 = 0
            r18 = 0
            r19 = 506(0x1fa, float:7.09E-43)
            U.C2403c.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L122:
            z0.S0 r0 = r17.a0()
            if (r0 == 0) goto L12f
            Ta.b0 r1 = new Ta.b0
            r1.<init>(r2, r5, r7)
            r0.f85921d = r1
        L12f:
            return
    }
}
