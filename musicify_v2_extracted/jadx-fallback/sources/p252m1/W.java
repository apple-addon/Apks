package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1.P.b f64933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f64934b;

    public W(m1.P.b r1, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.f64933a = r1
            r0.f64934b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L41
            m1.P$b r6 = r4.f64933a
            z0.C0 r6 = r6.f64886g
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r0 = r6.booleanValue()
            r5.E(r6)
            boolean r6 = r5.c(r0)
            if (r0 == 0) goto L3a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r4 = r4.f64934b
            r4.invoke(r5, r6)
            goto L3d
        L3a:
            r5.h(r6)
        L3d:
            r5.x()
            goto L44
        L41:
            r5.I()
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
