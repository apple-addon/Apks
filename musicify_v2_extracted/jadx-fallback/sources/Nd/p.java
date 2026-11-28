package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements Jd.b<Nd.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zh.a<java.util.concurrent.Executor> f13429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zh.a<Od.d> f13430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.S f13431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zh.a<Pd.b> f13432d;

    public p(Zh.a r1, Zh.a r2, Ei.S r3, Zh.a r4) {
            r0 = this;
            r0.<init>()
            r0.f13429a = r1
            r0.f13430b = r2
            r0.f13431c = r3
            r0.f13432d = r4
            return
    }

    @Override // Zh.a
    public final java.lang.Object get() {
            r4 = this;
            Zh.a<java.util.concurrent.Executor> r0 = r4.f13429a
            java.lang.Object r0 = r0.get()
            java.util.concurrent.Executor r0 = (java.util.concurrent.Executor) r0
            Zh.a<Od.d> r1 = r4.f13430b
            java.lang.Object r1 = r1.get()
            Od.d r1 = (Od.d) r1
            Ei.S r2 = r4.f13431c
            java.lang.Object r2 = r2.get()
            Nd.q r2 = (Nd.q) r2
            Zh.a<Pd.b> r4 = r4.f13432d
            java.lang.Object r4 = r4.get()
            Pd.b r4 = (Pd.b) r4
            Nd.o r3 = new Nd.o
            r3.<init>(r0, r1, r2, r4)
            return r3
    }
}
