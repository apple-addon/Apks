package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.L f19092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f19093b;

    public y(S1.L r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.f19092a = r1
            r0.f19093b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r0 = r5 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r5 = r5 & r2
            boolean r5 = r4.s(r5, r0)
            if (r5 == 0) goto L36
            z0.T r5 = S1.C2116k.f19055b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.P0 r5 = r5.b(r0)
            S1.x r0 = new S1.x
            S1.L r1 = r3.f19092a
            z0.t0 r3 = r3.f19093b
            r0.<init>(r1, r3)
            r3 = 1022273628(0x3ceea85c, float:0.029133014)
            H0.h r3 = H0.i.c(r3, r2, r0, r4)
            r0 = 56
            p506z0.F.a(r5, r3, r4, r0)
            goto L39
        L36:
            r4.I()
        L39:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
