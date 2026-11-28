package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22904a;

    public /* synthetic */ B(int r1) {
            r0 = this;
            r0.f22904a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f22904a
            switch(r2) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            z1.a0 r4 = (p507z1.a0) r4
            java.lang.String r2 = r4.f86336a
            return r2
        Lc:
            Uj.H r3 = (Uj.H) r3
            ei.e$a r4 = (ei.e.a) r4
            boolean r2 = r4 instanceof Nj.M0
            if (r2 == 0) goto L2a
            Nj.M0 r4 = (Nj.M0) r4
            ei.e r2 = r3.f22915a
            java.lang.Object r2 = r4.f0(r2)
            int r0 = r3.f22918d
            java.lang.Object[] r1 = r3.f22916b
            r1[r0] = r2
            int r2 = r0 + 1
            r3.f22918d = r2
            Nj.M0<java.lang.Object>[] r2 = r3.f22917c
            r2[r0] = r4
        L2a:
            return r3
    }
}
