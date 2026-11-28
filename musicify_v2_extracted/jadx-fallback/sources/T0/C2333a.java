package T0;

/* JADX INFO: renamed from: T0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2333a {
    public static final <T> T a(T0.J r10, int r11, p308oi.l<? super p252m1.InterfaceC5445g.a, ? extends T> r12) {
            O0.i$c r0 = r10.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            O0.i$c r0 = r10.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r1 = p291o1.C5571k.g(r10)
        L13:
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L82
            o1.b0 r4 = r1.f66494i0
            O0.i$c r4 = r4.f66680f
            int r4 = r4.f14370d
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L73
        L21:
            if (r0 == 0) goto L73
            int r4 = r0.f14369c
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L70
            r4 = r0
            r5 = r3
        L2b:
            if (r4 == 0) goto L70
            boolean r6 = r4 instanceof T0.J
            if (r6 == 0) goto L32
            goto L83
        L32:
            int r6 = r4.f14369c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L6b
            boolean r6 = r4 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L6b
            r6 = r4
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L43:
            if (r6 == 0) goto L68
            int r9 = r6.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L65
            int r8 = r8 + 1
            if (r8 != r2) goto L51
            r4 = r6
            goto L65
        L51:
            if (r5 != 0) goto L5c
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L5c:
            if (r4 == 0) goto L62
            r5.e(r4)
            r4 = r3
        L62:
            r5.e(r6)
        L65:
            O0.i$c r6 = r6.f14372f
            goto L43
        L68:
            if (r8 != r2) goto L6b
            goto L2b
        L6b:
            O0.i$c r4 = p291o1.C5571k.b(r5)
            goto L2b
        L70:
            O0.i$c r0 = r0.f14371e
            goto L21
        L73:
            o1.E r1 = r1.H()
            if (r1 == 0) goto L80
            o1.b0 r0 = r1.f66494i0
            if (r0 == 0) goto L80
            o1.I0 r0 = r0.f66679e
            goto L13
        L80:
            r0 = r3
            goto L13
        L82:
            r4 = r3
        L83:
            T0.J r4 = (T0.J) r4
            if (r4 == 0) goto L96
            m1.g r0 = r4.v2()
            m1.g r1 = r10.v2()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L96
            goto Lc0
        L96:
            m1.g r10 = r10.v2()
            if (r10 == 0) goto Lc0
            r0 = 5
            if (r11 != r0) goto La1
        L9f:
            r2 = r0
            goto Lb3
        La1:
            r0 = 6
            if (r11 != r0) goto La5
            goto L9f
        La5:
            r0 = 3
            if (r11 != r0) goto La9
            goto L9f
        La9:
            r0 = 4
            if (r11 != r0) goto Lad
            goto L9f
        Lad:
            r0 = 2
            if (r11 != r2) goto Lb1
            goto L9f
        Lb1:
            if (r11 != r0) goto Lb8
        Lb3:
            java.lang.Object r10 = r10.X0(r12, r2)
            return r10
        Lb8:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Unsupported direction for beyond bounds layout"
            r10.<init>(r11)
            throw r10
        Lc0:
            return r3
    }
}
