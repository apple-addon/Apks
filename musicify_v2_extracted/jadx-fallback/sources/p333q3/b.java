package p333q3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final p506z0.InterfaceC7000t0 a(Qj.InterfaceC1832g r5, java.lang.Object r6, androidx.lifecycle.AbstractC2922u r7, androidx.lifecycle.AbstractC2922u.b r8, p506z0.InterfaceC6988n r9, int r10) {
            ei.f r0 = p108ei.f.f57341a
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r7, r8, r0}
            boolean r2 = r9.C(r7)
            r3 = r10 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 ^ 3072(0xc00, float:4.305E-42)
            r4 = 2048(0x800, float:2.87E-42)
            if (r3 <= r4) goto L1c
            int r3 = r8.ordinal()
            boolean r3 = r9.e(r3)
            if (r3 != 0) goto L20
        L1c:
            r10 = r10 & 3072(0xc00, float:4.305E-42)
            if (r10 != r4) goto L22
        L20:
            r10 = 1
            goto L23
        L22:
            r10 = 0
        L23:
            r10 = r10 | r2
            boolean r0 = r9.C(r0)
            r10 = r10 | r0
            boolean r0 = r9.C(r5)
            r10 = r10 | r0
            java.lang.Object r0 = r9.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            r3 = 0
            if (r10 != 0) goto L39
            if (r0 != r2) goto L41
        L39:
            q3.a r0 = new q3.a
            r0.<init>(r7, r8, r5, r3)
            r9.t(r0)
        L41:
            oi.p r0 = (p308oi.p) r0
            java.lang.Object r5 = r9.A()
            if (r5 != r2) goto L50
            z0.C0 r5 = C4.f.h(r6)
            r9.t(r5)
        L50:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r6 = 4
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r1, r6)
            boolean r7 = r9.C(r0)
            java.lang.Object r8 = r9.A()
            if (r7 != 0) goto L63
            if (r8 != r2) goto L6b
        L63:
            z0.y1 r8 = new z0.y1
            r8.<init>(r0, r5, r3)
            r9.t(r8)
        L6b:
            oi.p r8 = (p308oi.p) r8
            p506z0.V.h(r6, r8, r9)
            return r5
    }

    public static final p506z0.InterfaceC7000t0 b(Qj.InterfaceC1832g r7, java.lang.Object r8, p506z0.InterfaceC6988n r9, int r10) {
            z0.O0<androidx.lifecycle.C> r0 = p333q3.c.f69365a
            java.lang.Object r0 = r9.y(r0)
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
            androidx.lifecycle.u r3 = r0.getLifecycle()
            r6 = r10 & 112(0x70, float:1.57E-43)
            r1 = r7
            r2 = r8
            r5 = r9
            z0.t0 r7 = a(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static final p506z0.InterfaceC7000t0 c(Qj.x0 r7, p506z0.InterfaceC6988n r8) {
            z0.O0<androidx.lifecycle.C> r0 = p333q3.c.f69365a
            java.lang.Object r0 = r8.y(r0)
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
            java.lang.Object r2 = r7.getValue()
            androidx.lifecycle.u r3 = r0.getLifecycle()
            r6 = 0
            r1 = r7
            r5 = r8
            z0.t0 r7 = a(r1, r2, r3, r4, r5, r6)
            return r7
    }
}
