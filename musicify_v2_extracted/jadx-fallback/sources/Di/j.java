package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f2933b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2932a = r2
            r0.f2933b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f2933b
            int r3 = r3.f2932a
            switch(r3) {
                case 0: goto L2a;
                case 1: goto Le;
                default: goto L7;
            }
        L7:
            yi.Y r0 = (p503yi.Y) r0
            java.lang.reflect.Member r3 = r0.v()
            return r3
        Le:
            nj.q r0 = (p288nj.q) r0
            sj.j r3 = r0.f66138b
            Hi.X r3 = p151gj.g.f(r3)
            sj.j r0 = r0.f66138b
            Hi.X r0 = p151gj.g.g(r0)
            r1 = 2
            Ei.a0[] r1 = new Ei.a0[r1]
            r2 = 0
            r1[r2] = r3
            r3 = 1
            r1[r3] = r0
            java.util.List r3 = p042bi.o.t(r1)
            return r3
        L2a:
            Di.k r0 = (Di.k) r0
            Di.i r3 = r0.f2935f
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r3.invoke()
            Di.k$b r3 = (Di.k.b) r3
            r1 = 0
            r0.f2935f = r1
            return r3
        L3a:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.String r0 = "JvmBuiltins instance has not been initialized properly"
            r3.<init>(r0)
            throw r3
    }
}
