package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K2.F f9982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K2.g0<java.lang.Object> f9983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2.G f9984c;

    public e0(K2.F r1, K2.g0 r2, K2.G r3) {
            r0 = this;
            r0.f9982a = r1
            r0.f9983b = r2
            r0.f9984c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r4) {
            r3 = this;
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            K2.F r0 = r3.f9982a
            r0.invoke(r4)
            K2.g0<java.lang.Object> r0 = r3.f9983b
            Pj.c r1 = r0.f9997c
            r2 = 0
            r1.h(r4, r2)
        Lf:
            Pj.c r1 = r0.f9997c
            java.lang.Object r1 = r1.B()
            java.lang.Object r1 = Pj.l.b(r1)
            if (r1 == 0) goto L23
            K2.G r2 = r3.f9984c
            r2.invoke(r1, r4)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L24
        L23:
            r1 = 0
        L24:
            if (r1 != 0) goto Lf
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
