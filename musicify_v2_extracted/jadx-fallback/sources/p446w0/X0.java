package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U.L f78749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Long, kotlin.Unit> f78750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p466x0.M f78751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p425ui.f f78752d;

    public X0(U.L r1, p308oi.l<? super java.lang.Long, kotlin.Unit> r2, p466x0.M r3, p425ui.f r4) {
            r0 = this;
            r0.<init>()
            r0.f78749a = r1
            r0.f78750b = r2
            r0.f78751c = r3
            r0.f78752d = r4
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            U.L r2 = r1.f78749a
            int r3 = r2.h()
            int r3 = r3 / 12
            int r2 = r2.h()
            int r2 = r2 % 12
            int r2 = r2 + 1
            ui.f r0 = r1.f78752d
            int r0 = r0.f76976a
            int r0 = r0 + r3
            x0.M r3 = r1.f78751c
            x0.P r2 = r3.e(r0, r2)
            long r2 = r2.f82556e
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r2)
            oi.l<java.lang.Long, kotlin.Unit> r1 = r1.f78750b
            r1.invoke(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
