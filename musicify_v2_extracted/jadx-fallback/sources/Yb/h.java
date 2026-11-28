package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Yb.f f26939a;

    public h(Yb.f r1) {
            r0 = this;
            r0.<init>()
            r0.f26939a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            r0 = 2
            if (r5 != r0) goto L18
            boolean r5 = r4.j()
            if (r5 != 0) goto L14
            goto L18
        L14:
            r4.I()
            goto L31
        L18:
            Yb.f r3 = r3.f26939a
            r5 = 0
            boolean r0 = r3.isDarkTheme(r4, r5)
            Yb.g r1 = new Yb.g
            r1.<init>(r3)
            r3 = 1653012775(0x6286f927, float:1.2449085E21)
            r2 = 1
            H0.h r3 = H0.i.c(r3, r2, r1, r4)
            r1 = 48
            p036bc.e.b(r0, r3, r4, r1, r5)
        L31:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
