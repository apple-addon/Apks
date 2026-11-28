package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements O.InterfaceC1749f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I.InterfaceC1274y<java.lang.Float> f13712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.R0.a f13713b;

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C(I.InterfaceC1274y r2) {
            r1 = this;
            O.R0$a r0 = O.R0.f13848c
            r1.<init>()
            r1.f13712a = r2
            r1.f13713b = r0
            return
    }

    @Override // O.InterfaceC1749f0
    public final java.lang.Object a(O.i1.a r3, float r4, kotlin.coroutines.Continuation r5) {
            r2 = this;
            O.B r0 = new O.B
            r1 = 0
            r0.<init>(r4, r2, r3, r1)
            O.R0$a r2 = r2.f13713b
            java.lang.Object r2 = Nj.C1699g.f(r2, r0, r5)
            return r2
    }
}
