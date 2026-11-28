package p391t1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final java.lang.Object a(p291o1.InterfaceC5569j r11, p308oi.a r12, p150gi.c r13) {
            O0.i$c r0 = r11.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lb:
            O0.i$c r0 = r11.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L18
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L18:
            O0.i$c r0 = r11.g()
            O0.i$c r0 = r0.f14371e
            o1.E r1 = p291o1.C5571k.g(r11)
        L22:
            r2 = 0
            if (r1 == 0) goto L90
            o1.b0 r3 = r1.f66494i0
            O0.i$c r3 = r3.f66680f
            int r3 = r3.f14370d
            r4 = 524288(0x80000, float:7.34684E-40)
            r3 = r3 & r4
            if (r3 == 0) goto L81
        L30:
            if (r0 == 0) goto L81
            int r3 = r0.f14369c
            r3 = r3 & r4
            if (r3 == 0) goto L7e
            r3 = r0
            r5 = r2
        L39:
            if (r3 == 0) goto L7e
            boolean r6 = r3 instanceof p391t1.a
            if (r6 == 0) goto L41
            r2 = r3
            goto L90
        L41:
            int r6 = r3.f14369c
            r6 = r6 & r4
            if (r6 == 0) goto L79
            boolean r6 = r3 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L79
            r6 = r3
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r7 = 0
            r8 = r7
        L51:
            r9 = 1
            if (r6 == 0) goto L76
            int r10 = r6.f14369c
            r10 = r10 & r4
            if (r10 == 0) goto L73
            int r8 = r8 + 1
            if (r8 != r9) goto L5f
            r3 = r6
            goto L73
        L5f:
            if (r5 != 0) goto L6a
            B0.c r5 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r5.<init>(r7, r9)
        L6a:
            if (r3 == 0) goto L70
            r5.e(r3)
            r3 = r2
        L70:
            r5.e(r6)
        L73:
            O0.i$c r6 = r6.f14372f
            goto L51
        L76:
            if (r8 != r9) goto L79
            goto L39
        L79:
            O0.i$c r3 = p291o1.C5571k.b(r5)
            goto L39
        L7e:
            O0.i$c r0 = r0.f14371e
            goto L30
        L81:
            o1.E r1 = r1.H()
            if (r1 == 0) goto L8e
            o1.b0 r0 = r1.f66494i0
            if (r0 == 0) goto L8e
            o1.I0 r0 = r0.f66679e
            goto L22
        L8e:
            r0 = r2
            goto L22
        L90:
            t1.a r2 = (p391t1.a) r2
            if (r2 != 0) goto L97
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L97:
            o1.d0 r11 = p291o1.C5571k.f(r11)
            t1.b r0 = new t1.b
            r0.<init>(r12, r11)
            java.lang.Object r11 = r2.Y1(r11, r0, r13)
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            if (r11 != r12) goto La9
            return r11
        La9:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
