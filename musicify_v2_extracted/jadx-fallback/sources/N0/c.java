package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final java.util.List a(p506z0.o1 r5, java.lang.Integer r6, int r7, java.lang.Integer r8) {
            boolean r0 = r5.w
            if (r0 != 0) goto L9b
            int r0 = r5.p()
            if (r0 == 0) goto L9b
            N0.q r0 = new N0.q
            r0.<init>()
            if (r8 == 0) goto L16
            int r8 = r8.intValue()
            goto L20
        L16:
            int r8 = r5.f86107v
            if (r8 >= 0) goto L20
            int[] r8 = r5.f86088b
            int r8 = r5.G(r7, r8)
        L20:
            if (r6 != 0) goto L44
            int r6 = r5.f86095i
            int[] r1 = r5.f86088b
            int r2 = r5.r(r7)
            int r1 = r5.P(r2, r1)
            int r6 = r6 - r1
            F.B<F.H<java.lang.Object>> r1 = r5.f86104s
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r1.b(r7)
            F.H r1 = (F.H) r1
            if (r1 == 0) goto L3e
            int r1 = r1.f3527b
            goto L3f
        L3e:
            r1 = 0
        L3f:
            int r6 = r6 + r1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
        L44:
            int r1 = r5.r(r7)
            int r1 = r1 * 5
            int[] r2 = r5.f86088b
            int r3 = r2.length
            if (r1 >= r3) goto L54
            int r1 = r5.s(r7)
            goto L61
        L54:
            if (r8 < 0) goto L5b
            int r7 = r5.G(r8, r2)
            goto L5c
        L5b:
            r7 = r8
        L5c:
            int r1 = r5.s(r8)
            goto L92
        L61:
            if (r7 < 0) goto L98
            int r2 = r5.r(r7)
            int[] r3 = r5.f86088b
            int r2 = r2 * 5
            int r2 = r2 + 1
            r2 = r3[r2]
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r3
            if (r2 == 0) goto L79
            java.lang.Object r2 = r5.t(r7)
            goto L7b
        L79:
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
        L7b:
            z0.a0 r3 = r5.Q(r7)
            r0.c(r1, r2, r3, r6)
            z0.a r6 = r5.b(r7)
            if (r8 < 0) goto L96
            int[] r7 = r5.f86088b
            int r7 = r5.G(r8, r7)
            int r1 = r5.s(r8)
        L92:
            r4 = r8
            r8 = r7
            r7 = r4
            goto L61
        L96:
            r7 = r8
            goto L61
        L98:
            java.util.ArrayList r5 = r0.f12644a
            return r5
        L9b:
            bi.x r5 = p042bi.x.f36258a
            return r5
    }

    public static final java.lang.Integer b(p506z0.k1 r5, p506z0.AbstractC7007x r6, int r7, int r8) {
        L0:
            r0 = 0
            if (r7 >= r8) goto L68
            int[] r1 = r5.f86050b
            int r2 = r7 * 5
            int r2 = r2 + 3
            r2 = r1[r2]
            int r2 = r2 + r7
            boolean r3 = r5.j(r7)
            if (r3 == 0) goto L4f
            int r3 = r5.i(r7)
            r4 = 206(0xce, float:2.89E-43)
            if (r3 != r4) goto L4f
            java.lang.Object r1 = r5.p(r7, r1)
            z0.y0 r3 = p506z0.C7003v.f86193e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L4f
            r1 = 0
            java.lang.Object r1 = r5.h(r7, r1)
            boolean r3 = r1 instanceof p506z0.C6964d1
            if (r3 == 0) goto L32
            z0.d1 r1 = (p506z0.C6964d1) r1
            goto L33
        L32:
            r1 = r0
        L33:
            if (r1 == 0) goto L38
            z0.c1 r1 = r1.f86007a
            goto L39
        L38:
            r1 = r0
        L39:
            boolean r3 = r1 instanceof p506z0.C6994q.a
            if (r3 == 0) goto L40
            r0 = r1
            z0.q$a r0 = (p506z0.C6994q.a) r0
        L40:
            if (r0 == 0) goto L4f
            z0.q$b r0 = r0.f86166a
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L4f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            return r5
        L4f:
            boolean r0 = r5.d(r7)
            if (r0 == 0) goto L66
            int r7 = r7 + 1
            java.lang.Integer r7 = b(r5, r6, r7, r2)
            if (r7 == 0) goto L66
            int r5 = r7.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            return r5
        L66:
            r7 = r2
            goto L0
        L68:
            return r0
    }

    public static final java.util.ArrayList c(p506z0.k1 r7, int r8, java.lang.Integer r9) {
            N0.p r0 = new N0.p
            r0.<init>(r7)
            int r1 = r7.q(r8)
            z0.a r2 = r7.a(r8)
        Ld:
            if (r8 < 0) goto L3e
            boolean r3 = r7.k(r8)
            if (r3 == 0) goto L1c
            int[] r3 = r7.f86050b
            java.lang.Object r3 = r7.p(r8, r3)
            goto L1e
        L1c:
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
        L1e:
            int r4 = r7.i(r8)
            z0.l1 r5 = r7.f86049a
            z0.a0 r8 = r5.s(r8)
            r0.c(r4, r3, r8, r9)
            if (r1 < 0) goto L3b
            z0.a r8 = r7.a(r1)
            int r9 = r7.q(r1)
            r6 = r2
            r2 = r8
            r8 = r1
            r1 = r9
            r9 = r6
            goto Ld
        L3b:
            r8 = r1
            r9 = r2
            goto Ld
        L3e:
            java.util.ArrayList r7 = r0.f12644a
            return r7
    }
}
