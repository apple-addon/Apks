package Rb;

/* JADX INFO: renamed from: Rb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1874c {
    public static final Rb.C1873b a(p506z0.InterfaceC6988n r1) {
            z0.E1 r0 = Rb.n.l
            java.lang.Object r1 = r1.y(r0)
            Rb.b r1 = (Rb.C1873b) r1
            return r1
    }

    public static final Rb.C1875d b(p506z0.InterfaceC6988n r1) {
            z0.E1 r0 = Rb.n.l
            java.lang.Object r1 = r1.y(r0)
            boolean r0 = r1 instanceof Rb.C1875d
            if (r0 == 0) goto Ld
            Rb.d r1 = (Rb.C1875d) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 == 0) goto L11
            return r1
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "No CollectionArtworkColors provided — is this composable outside a collection page?"
            r1.<init>(r0)
            throw r1
    }

    public static final Rb.C1873b c(p242la.C5319a r8, p506z0.InterfaceC6988n r9) {
            r0 = -404423052(0xffffffffe7e4fe74, float:-2.1627868E24)
            r9.P(r0)
            r0 = 212526822(0xcaae6e6, float:2.6331614E-31)
            r9.P(r0)
            boolean r0 = r9.O(r8)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L1a
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L3a
        L1a:
            if (r8 == 0) goto L35
            Rb.b r2 = new Rb.b
            boolean r3 = r8.d()
            int r0 = r8.f65117b
            long r4 = F3.m.c(r0)
            m7.d r6 = r8.a()
            m7.d$a r7 = r8.c()
            r2.<init>(r3, r4, r6, r7)
            r1 = r2
            goto L37
        L35:
            r8 = 0
            r1 = r8
        L37:
            r9.t(r1)
        L3a:
            Rb.b r1 = (Rb.C1873b) r1
            r9.J()
            r9.J()
            return r1
    }
}
