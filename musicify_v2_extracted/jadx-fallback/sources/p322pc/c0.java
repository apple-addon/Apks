package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 {
    public static final void a(java.util.List r11, X2.s r12, O1.f r13, p308oi.q r14, p506z0.InterfaceC6988n r15, int r16) {
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "itemContentProvider"
            kotlin.jvm.internal.l.g(r14, r0)
            r0 = 374239596(0x164e716c, float:1.6676337E-25)
            z0.q r4 = r15.i(r0)
            boolean r15 = r4.C(r11)
            if (r15 == 0) goto L19
            r15 = 4
            goto L1a
        L19:
            r15 = 2
        L1a:
            r15 = r16 | r15
            r15 = r15 | 3248(0xcb0, float:4.551E-42)
            r15 = r15 & 9363(0x2493, float:1.312E-41)
            r0 = 9362(0x2492, float:1.3119E-41)
            if (r15 != r0) goto L31
            boolean r15 = r4.j()
            if (r15 != 0) goto L2b
            goto L31
        L2b:
            r4.I()
        L2e:
            r7 = r12
            r8 = r13
            goto L69
        L31:
            r4.z0()
            r15 = r16 & 1
            if (r15 == 0) goto L43
            boolean r15 = r4.g0()
            if (r15 == 0) goto L3f
            goto L43
        L3f:
            r4.I()
            goto L4d
        L43:
            X2.s$a r12 = X2.s.a.f25535a
            r13 = 0
            float r13 = (float) r13
            O1.f r15 = new O1.f
            r15.<init>(r13)
            r13 = r15
        L4d:
            r4.Z()
            X2.s r1 = p135g3.B.c(r12)
            pc.b0 r15 = new pc.b0
            r15.<init>(r11, r14, r13)
            r0 = -1828837174(0xffffffff92fe28ca, float:-1.6039709E-27)
            r2 = 1
            H0.h r3 = H0.i.c(r0, r2, r15, r4)
            r6 = 2
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            p135g3.f.a(r1, r2, r3, r4, r5, r6)
            goto L2e
        L69:
            z0.S0 r12 = r4.a0()
            if (r12 == 0) goto L7a
            pc.X r5 = new pc.X
            r6 = r11
            r9 = r14
            r10 = r16
            r5.<init>(r6, r7, r8, r9, r10)
            r12.f85921d = r5
        L7a:
            return
    }
}
