package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static p274n4.a a(C3.K r5) {
            int r0 = r5.m()
            int r1 = r5.m()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            r3 = 0
            if (r1 != r2) goto L42
            int r1 = r5.m()
            byte[] r2 = p394t4.b.f75874a
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = r1 & r2
            r2 = 13
            if (r1 != r2) goto L1f
            java.lang.String r2 = "image/jpeg"
            goto L27
        L1f:
            r2 = 14
            if (r1 != r2) goto L26
            java.lang.String r2 = "image/png"
            goto L27
        L26:
            r2 = r3
        L27:
            if (r2 != 0) goto L2f
            java.lang.String r5 = "Unrecognized cover art flags: "
            A3.f.f(r1, r5)
            return r3
        L2f:
            r1 = 4
            r5.O(r1)
            int r0 = r0 + (-16)
            byte[] r1 = new byte[r0]
            r4 = 0
            r5.k(r1, r4, r0)
            n4.a r5 = new n4.a
            r0 = 3
            r5.<init>(r2, r3, r0, r1)
            return r5
        L42:
            java.lang.String r5 = "Failed to parse cover art attribute"
            C3.C1005x.g(r5)
            return r3
    }

    public static p274n4.m b(int r4, C3.K r5, java.lang.String r6) {
            int r0 = r5.m()
            int r1 = r5.m()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            r3 = 0
            if (r1 != r2) goto L47
            r1 = 22
            if (r0 < r1) goto L47
            r0 = 10
            r5.O(r0)
            int r0 = r5.H()
            if (r0 <= 0) goto L47
            java.lang.String r4 = ""
            java.lang.String r4 = F9.c.a(r0, r4)
            int r5 = r5.H()
            if (r5 <= 0) goto L3d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = "/"
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
        L3d:
            n4.m r5 = new n4.m
            Uf.l0 r4 = Uf.E.E(r4)
            r5.<init>(r6, r3, r4)
            return r5
        L47:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to parse index/count attribute: "
            r5.<init>(r6)
            java.lang.String r4 = D3.d.a(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            C3.C1005x.g(r4)
            return r3
    }

    public static int c(C3.K r3) {
            int r0 = r3.m()
            int r1 = r3.m()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            if (r1 != r2) goto L3d
            r1 = 8
            r3.O(r1)
            int r0 = r0 + (-16)
            r1 = 1
            if (r0 == r1) goto L38
            r1 = 2
            if (r0 == r1) goto L33
            r1 = 3
            if (r0 == r1) goto L2e
            r1 = 4
            if (r0 == r1) goto L21
            goto L3d
        L21:
            int r0 = r3.j()
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto L3d
            int r3 = r3.E()
            return r3
        L2e:
            int r3 = r3.D()
            return r3
        L33:
            int r3 = r3.H()
            return r3
        L38:
            int r3 = r3.A()
            return r3
        L3d:
            java.lang.String r3 = "Failed to parse data atom to int"
            C3.C1005x.g(r3)
            r3 = -1
            return r3
    }

    public static p274n4.h d(int r0, java.lang.String r1, C3.K r2, boolean r3, boolean r4) {
            int r2 = c(r2)
            if (r4 == 0) goto Lb
            r4 = 1
            int r2 = java.lang.Math.min(r4, r2)
        Lb:
            r4 = 0
            if (r2 < 0) goto L2a
            if (r3 == 0) goto L1e
            n4.m r0 = new n4.m
            java.lang.String r2 = java.lang.Integer.toString(r2)
            Uf.l0 r2 = Uf.E.E(r2)
            r0.<init>(r1, r4, r2)
            return r0
        L1e:
            n4.e r0 = new n4.e
            java.lang.String r3 = "und"
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r0.<init>(r3, r1, r2)
            return r0
        L2a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to parse uint8 attribute: "
            r1.<init>(r2)
            java.lang.String r0 = D3.d.a(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            C3.C1005x.g(r0)
            return r4
    }

    public static p274n4.m e(int r4, C3.K r5, java.lang.String r6) {
            int r0 = r5.m()
            int r1 = r5.m()
            r2 = 1684108385(0x64617461, float:1.6635614E22)
            r3 = 0
            if (r1 != r2) goto L23
            r4 = 8
            r5.O(r4)
            int r0 = r0 + (-16)
            java.lang.String r4 = r5.w(r0)
            n4.m r5 = new n4.m
            Uf.l0 r4 = Uf.E.E(r4)
            r5.<init>(r6, r3, r4)
            return r5
        L23:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to parse text attribute: "
            r5.<init>(r6)
            java.lang.String r4 = D3.d.a(r4)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            C3.C1005x.g(r4)
            return r3
    }

    public static void f(int r8, p509z3.z r9, z3.r.a r10, p509z3.z r11, p509z3.z... r12) {
            r0 = 1
            r1 = 0
            if (r11 == 0) goto L5
            goto Lc
        L5:
            z3.z r11 = new z3.z
            z3.z$a[] r2 = new z3.z.a[r1]
            r11.<init>(r2)
        Lc:
            if (r9 == 0) goto L5e
            Uf.E$b r2 = Uf.E.f22670b
            Uf.E$a r2 = new Uf.E$a
            r2.<init>()
            z3.z$a[] r9 = r9.f87227a
            int r3 = r9.length
            r4 = r1
        L19:
            if (r4 >= r3) goto L34
            r5 = r9[r4]
            java.lang.Class r6 = r5.getClass()
            java.lang.Class<D3.b> r7 = D3.b.class
            boolean r6 = r7.isAssignableFrom(r6)
            if (r6 == 0) goto L32
            java.lang.Object r5 = r7.cast(r5)
            z3.z$a r5 = (z3.z.a) r5
            r2.c(r5)
        L32:
            int r4 = r4 + r0
            goto L19
        L34:
            Uf.l0 r9 = r2.g()
            Uf.E$b r9 = r9.B(r1)
        L3c:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L5e
            java.lang.Object r2 = r9.next()
            D3.b r2 = (D3.b) r2
            java.lang.String r3 = r2.f2542a
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L55
            r3 = 2
            if (r8 != r3) goto L3c
        L55:
            z3.z$a[] r3 = new z3.z.a[r0]
            r3[r1] = r2
            z3.z r11 = r11.a(r3)
            goto L3c
        L5e:
            int r8 = r12.length
        L5f:
            if (r1 >= r8) goto L69
            r9 = r12[r1]
            z3.z r11 = r11.b(r9)
            int r1 = r1 + r0
            goto L5f
        L69:
            z3.z$a[] r8 = r11.f87227a
            int r8 = r8.length
            if (r8 <= 0) goto L70
            r10.f86957k = r11
        L70:
            return
    }
}
