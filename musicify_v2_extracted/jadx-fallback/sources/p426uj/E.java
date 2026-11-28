package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends p426uj.q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.c f76999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<p426uj.AbstractC6333z> f77000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i<p426uj.AbstractC6333z> f77001d;

    public E(p408tj.c r2, p308oi.a r3) {
            r1 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f76999b = r2
            r1.f77000c = r3
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f77001d = r0
            return
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.AbstractC6333z J0(vj.g r3) {
            r2 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.E r0 = new uj.E
            uj.D r1 = new uj.D
            r1.<init>(r3, r2)
            tj.c r2 = r2.f76999b
            r0.<init>(r2, r1)
            return r0
    }

    @Override // p426uj.q0
    public final p426uj.AbstractC6333z L0() {
            r0 = this;
            tj.i<uj.z> r0 = r0.f77001d
            java.lang.Object r0 = r0.invoke()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            return r0
    }

    @Override // p426uj.q0
    public final boolean M0() {
            r2 = this;
            tj.i<uj.z> r2 = r2.f77001d
            tj.c$f r2 = (tj.c.f) r2
            java.lang.Object r0 = r2.f76308c
            tj.c$l r1 = tj.c.l.NOT_COMPUTED
            if (r0 == r1) goto L12
            java.lang.Object r2 = r2.f76308c
            tj.c$l r0 = tj.c.l.COMPUTING
            if (r2 == r0) goto L12
            r2 = 1
            return r2
        L12:
            r2 = 0
            return r2
    }
}
