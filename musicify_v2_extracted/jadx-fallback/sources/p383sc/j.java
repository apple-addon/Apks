package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final void a(java.lang.String r9, java.lang.String r10, java.lang.String r11, O0.i.a r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 1622378975(0x60b389df, float:1.0349693E20)
            z0.q r6 = r13.i(r0)
            boolean r13 = r6.O(r9)
            if (r13 == 0) goto L14
            r13 = 4
            goto L15
        L14:
            r13 = 2
        L15:
            r13 = r13 | r14
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L1f
            r0 = 32
            goto L21
        L1f:
            r0 = 16
        L21:
            r13 = r13 | r0
            boolean r0 = r6.O(r11)
            if (r0 == 0) goto L2b
            r0 = 256(0x100, float:3.59E-43)
            goto L2d
        L2b:
            r0 = 128(0x80, float:1.8E-43)
        L2d:
            r13 = r13 | r0
            r13 = r13 | 3072(0xc00, float:4.305E-42)
            r13 = r13 & 1171(0x493, float:1.641E-42)
            r0 = 1170(0x492, float:1.64E-42)
            if (r13 != r0) goto L42
            boolean r13 = r6.j()
            if (r13 != 0) goto L3d
            goto L42
        L3d:
            r6.I()
        L40:
            r4 = r12
            goto L66
        L42:
            O0.i$a r12 = O0.i.a.f14365a
            z0.T r13 = p383sc.A.f75595a
            java.lang.Object r13 = r6.y(r13)
            sc.q r13 = (p383sc.q) r13
            sc.i r0 = new sc.i
            r0.<init>(r11, r13, r9, r10)
            r13 = 1231988927(0x496ea8bf, float:977547.94)
            r1 = 1
            H0.h r5 = H0.i.c(r13, r1, r0, r6)
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r7 = 196998(0x30186, float:2.76053E-40)
            r8 = 26
            p383sc.y.b(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L40
        L66:
            z0.S0 r12 = r6.a0()
            if (r12 == 0) goto L77
            sc.h r0 = new sc.h
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r12.f85921d = r0
        L77:
            return
    }
}
