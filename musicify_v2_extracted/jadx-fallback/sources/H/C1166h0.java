package H;

/* JADX INFO: renamed from: H.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1166h0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f5804b;

    public /* synthetic */ C1166h0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5803a = r2
            r0.f5804b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.lang.Object r0 = r4.f5804b
            int r1 = r4.f5803a
            switch(r1) {
                case 0: goto L54;
                case 1: goto L28;
                case 2: goto L1c;
                default: goto L7;
            }
        L7:
            yi.y r0 = (p503yi.C6951y) r0
            Ei.e r4 = r0.B()
            uj.H r4 = r4.m()
            nj.l r4 = r4.l()
            yi.E$c r1 = yi.E.c.DECLARED
            java.util.Collection r4 = r0.r(r4, r1)
            return r4
        L1c:
            uj.d0 r0 = (p426uj.d0) r0
            uj.z r4 = r0.getType()
            java.lang.String r0 = "getType(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
        L28:
            Hi.d r0 = (Hi.AbstractC1205d) r0
            nj.l r1 = r0.W()
            Hi.a r2 = new Hi.a
            r3 = 0
            r2.<init>(r4, r3)
            wj.i r4 = p426uj.m0.f77065a
            boolean r4 = wj.l.f(r0)
            if (r4 == 0) goto L4b
            wj.k r4 = wj.k.UNABLE_TO_SUBSTITUTE_TYPE
            java.lang.String r0 = r0.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            wj.i r4 = wj.l.c(r4, r0)
            goto L53
        L4b:
            uj.Y r4 = r0.i()
            uj.H r4 = p426uj.m0.l(r4, r1, r2)
        L53:
            return r4
        L54:
            I.C0 r0 = (I.C0) r0
            z0.C0 r4 = r0.f6561d
            java.lang.Object r4 = r4.getValue()
            return r4
    }
}
