package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {
    public static final p088dk.e a(p088dk.e r3, ik.c r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r4, r0)
            dk.i r0 = r3.getKind()
            dk.i$a r1 = dk.i.a.f56974a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L33
            vi.d r0 = M5.C1643c.e(r3)
            r1 = 0
            if (r0 == 0) goto L29
            bi.x r2 = p042bi.x.f36258a
            bk.c r0 = r4.Q0(r0, r2)
            if (r0 == 0) goto L29
            dk.e r1 = r0.getDescriptor()
        L29:
            if (r1 == 0) goto L42
            dk.e r4 = a(r1, r4)
            if (r4 != 0) goto L32
            goto L42
        L32:
            return r4
        L33:
            boolean r0 = r3.isInline()
            if (r0 == 0) goto L42
            r0 = 0
            dk.e r3 = r3.g(r0)
            dk.e r3 = a(r3, r4)
        L42:
            return r3
    }

    public static final hk.a0 b(p088dk.e r2, gk.AbstractC5005c r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.i r0 = r2.getKind()
            boolean r1 = r0 instanceof p088dk.c
            if (r1 == 0) goto L15
            hk.a0 r2 = hk.a0.POLY_OBJ
            return r2
        L15:
            dk.j$b r1 = dk.j.b.f56977a
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L20
            hk.a0 r2 = hk.a0.LIST
            return r2
        L20:
            dk.j$c r1 = dk.j.c.f56978a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L4c
            r0 = 0
            dk.e r2 = r2.g(r0)
            ik.c r3 = r3.f58901b
            dk.e r2 = a(r2, r3)
            dk.i r3 = r2.getKind()
            boolean r0 = r3 instanceof p088dk.d
            if (r0 != 0) goto L49
            dk.i$b r0 = dk.i.b.f56975a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L44
            goto L49
        L44:
            hk.w r2 = O1.q.c(r2)
            throw r2
        L49:
            hk.a0 r2 = hk.a0.MAP
            return r2
        L4c:
            hk.a0 r2 = hk.a0.OBJ
            return r2
    }
}
