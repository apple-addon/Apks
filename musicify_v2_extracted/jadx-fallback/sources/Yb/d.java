package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Yb.e f26923a;

    public d(Yb.e r1) {
            r0 = this;
            r0.<init>()
            r0.f26923a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r2 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L18
            boolean r4 = r3.j()
            if (r4 != 0) goto L14
            goto L18
        L14:
            r3.I()
            goto L32
        L18:
            z0.E1 r4 = Rb.n.f17014i
            Yb.e r2 = r2.f26923a
            z0.P0 r4 = r4.b(r2)
            Yb.c r0 = new Yb.c
            r0.<init>(r2)
            r2 = 1018071229(0x3cae88bd, float:0.021305436)
            r1 = 1
            H0.h r2 = H0.i.c(r2, r1, r0, r3)
            r0 = 56
            p506z0.F.a(r4, r2, r3, r0)
        L32:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
