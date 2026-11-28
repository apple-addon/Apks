package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements p308oi.l<X0.e, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.U0 f18925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p291o1.H f18926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S0.f f18927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O1.n f18928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1.c f18929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O1.n f18930f;

    public g(I.U0 r1, p291o1.H r2, S0.f r3, O1.n r4, O1.c r5, O1.n r6) {
            r0 = this;
            r0.f18925a = r1
            r0.f18926b = r2
            r0.f18927c = r3
            r0.f18928d = r4
            r0.f18929e = r5
            r0.f18930f = r6
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(X0.e r5) {
            r4 = this;
            X0.e r5 = (X0.e) r5
            O1.n r0 = r4.f18930f
            O1.c r1 = r4.f18929e
            X0.a$b r2 = r5.E1()
            S0.f r3 = r4.f18927c
            r2.f(r3)
            O1.n r3 = r4.f18928d
            r2.g(r3)
            I.U0 r2 = r4.f18925a     // Catch: java.lang.Throwable -> L28
            o1.H r4 = r4.f18926b     // Catch: java.lang.Throwable -> L28
            r2.invoke(r4)     // Catch: java.lang.Throwable -> L28
            X0.a$b r4 = r5.E1()
            r4.f(r1)
            r4.g(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L28:
            r4 = move-exception
            X0.a$b r5 = r5.E1()
            r5.f(r1)
            r5.g(r0)
            throw r4
    }
}
