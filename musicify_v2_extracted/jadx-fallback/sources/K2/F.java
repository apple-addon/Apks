package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9912a;

    public F(K2.C1585m<java.lang.Object> r1) {
            r0 = this;
            r0.f9912a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            K2.m<java.lang.Object> r2 = r2.f9912a
            if (r3 == 0) goto L10
            K2.K r0 = r2.f10054h
            K2.W r1 = new K2.W
            r1.<init>(r3)
            r0.b(r1)
        L10:
            ai.t r3 = r2.f10056j
            boolean r3 = r3.isInitialized()
            if (r3 == 0) goto L23
            ai.t r2 = r2.f10056j
            java.lang.Object r2 = r2.getValue()
            K2.l0 r2 = (K2.l0) r2
            r2.close()
        L23:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
