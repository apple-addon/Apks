package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f68976a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f68977b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I.R0<java.lang.Float> f68978c = null;

    static {
            r0 = 56
            float r0 = (float) r0
            p331q0.L.f68976a = r0
            r0 = 400(0x190, float:5.6E-43)
            float r0 = (float) r0
            p331q0.L.f68977b = r0
            I.R0 r0 = new I.R0
            r1 = 256(0x100, float:3.59E-43)
            r2 = 0
            r3 = 6
            r0.<init>(r1, r2, r3)
            p331q0.L.f68978c = r0
            return
    }

    public static final p331q0.M a(p331q0.N r7, p506z0.InterfaceC6988n r8) {
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.Object r1 = r8.A()
            if (r1 != r0) goto L12
            Bc.b r1 = new Bc.b
            r2 = 9
            r1.<init>(r2)
            r8.t(r1)
        L12:
            oi.l r1 = (p308oi.l) r1
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            S.d r4 = new S.d
            r5 = 2
            r6 = 0
            r4.<init>(r5, r6)
            Ck.j0 r5 = new Ck.j0
            r6 = 5
            r5.<init>(r1, r6)
            L0.u r6 = new L0.u
            r6.<init>(r4, r5)
            boolean r4 = r8.O(r1)
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L35
            if (r5 != r0) goto L3e
        L35:
            cb.H0 r5 = new cb.H0
            r0 = 3
            r5.<init>(r7, r0, r1)
            r8.t(r5)
        L3e:
            oi.a r5 = (p308oi.a) r5
            java.lang.Object r7 = L0.d.b(r3, r6, r5, r8, r2)
            q0.M r7 = (p331q0.M) r7
            return r7
    }
}
