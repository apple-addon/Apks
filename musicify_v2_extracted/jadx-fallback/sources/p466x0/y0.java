package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f82730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.F0 f82731b;

    public y0(H0.h r1, p466x0.F0 r2) {
            r0 = this;
            r0.<init>()
            r0.f82730a = r1
            r0.f82731b = r2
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
            if (r5 == 0) goto L25
            r5 = 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            H0.h r0 = r3.f82730a
            x0.F0 r3 = r3.f82731b
            r0.invoke(r3, r4, r5)
            goto L28
        L25:
            r4.I()
        L28:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
