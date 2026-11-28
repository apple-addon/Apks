package p291o1;

/* JADX INFO: renamed from: o1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5571k {
    public static final void a(B0.c r2, O0.i.c r3) {
            o1.E r3 = g(r3)
            B0.c r3 = r3.K()
            int r0 = r3.f757c
            int r0 = r0 + (-1)
            T[] r3 = r3.f755a
            int r1 = r3.length
            if (r0 >= r1) goto L21
        L11:
            if (r0 < 0) goto L21
            r1 = r3[r0]
            o1.E r1 = (p291o1.E) r1
            o1.b0 r1 = r1.f66494i0
            O0.i$c r1 = r1.f66680f
            r2.e(r1)
            int r0 = r0 + (-1)
            goto L11
        L21:
            return
    }

    public static final O0.i.c b(B0.c r1) {
            if (r1 == 0) goto L10
            int r0 = r1.f757c
            if (r0 != 0) goto L7
            goto L10
        L7:
            int r0 = r0 + (-1)
            java.lang.Object r1 = r1.t(r0)
            O0.i$c r1 = (O0.i.c) r1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static final p291o1.B c(O0.i.c r2) {
            int r0 = r2.f14369c
            r0 = r0 & 2
            r1 = 0
            if (r0 == 0) goto L31
            boolean r0 = r2 instanceof p291o1.B
            if (r0 == 0) goto Le
            o1.B r2 = (p291o1.B) r2
            return r2
        Le:
            boolean r0 = r2 instanceof p291o1.AbstractC5575m
            if (r0 == 0) goto L31
            o1.m r2 = (p291o1.AbstractC5575m) r2
            O0.i$c r2 = r2.f66782M
        L16:
            if (r2 == 0) goto L31
            boolean r0 = r2 instanceof p291o1.B
            if (r0 == 0) goto L1f
            o1.B r2 = (p291o1.B) r2
            return r2
        L1f:
            boolean r0 = r2 instanceof p291o1.AbstractC5575m
            if (r0 == 0) goto L2e
            int r0 = r2.f14369c
            r0 = r0 & 2
            if (r0 == 0) goto L2e
            o1.m r2 = (p291o1.AbstractC5575m) r2
            O0.i$c r2 = r2.f66782M
            goto L16
        L2e:
            O0.i$c r2 = r2.f14372f
            goto L16
        L31:
            return r1
    }

    public static final void d(p291o1.InterfaceC5569j r4) {
            o1.E r4 = g(r4)
            boolean r0 = r4.f66474W
            if (r0 == 0) goto L9
            goto L21
        L9:
            o1.q0 r0 = p291o1.I.a(r4)
            androidx.compose.ui.platform.a r0 = (androidx.compose.ui.platform.a) r0
            P0.b r0 = r0.f30072q0
            if (r0 == 0) goto L21
            x1.d r1 = r0.f15252d
            x1.a r1 = r1.f82750a
            int r2 = r4.f66480b
            P0.d r3 = new P0.d
            r3.<init>(r0, r4)
            r1.e(r2, r3)
        L21:
            return
    }

    public static final p291o1.AbstractC5558d0 e(p291o1.InterfaceC5569j r2, int r3) {
            O0.i$c r0 = r2.g()
            o1.d0 r0 = r0.f14374h
            kotlin.jvm.internal.l.d(r0)
            O0.i$c r1 = r0.n1()
            if (r1 == r2) goto L10
            goto L1c
        L10:
            boolean r2 = p291o1.C5566h0.g(r3)
            if (r2 == 0) goto L1c
            o1.d0 r2 = r0.f66711U
            kotlin.jvm.internal.l.d(r2)
            return r2
        L1c:
            return r0
    }

    public static final p291o1.AbstractC5558d0 f(p291o1.InterfaceC5569j r1) {
            O0.i$c r0 = r1.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "Cannot get LayoutCoordinates, Modifier.Node is not attached."
            p234l1.a.b(r0)
        Ld:
            r0 = 2
            o1.d0 r1 = e(r1, r0)
            O0.i$c r0 = r1.n1()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L1f
            java.lang.String r0 = "LayoutCoordinates is not attached."
            p234l1.a.b(r0)
        L1f:
            return r1
    }

    public static final p291o1.E g(p291o1.InterfaceC5569j r0) {
            O0.i$c r0 = r0.g()
            o1.d0 r0 = r0.f14374h
            if (r0 == 0) goto Lb
            o1.E r0 = r0.f66708M
            return r0
        Lb:
            java.lang.String r0 = "Cannot obtain node coordinator. Is the Modifier.Node attached?"
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
    }

    public static final p291o1.q0 h(p291o1.InterfaceC5569j r0) {
            o1.E r0 = g(r0)
            androidx.compose.ui.platform.a r0 = r0.f66468L
            if (r0 == 0) goto L9
            return r0
        L9:
            java.lang.String r0 = "This node does not have an owner."
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
    }
}
