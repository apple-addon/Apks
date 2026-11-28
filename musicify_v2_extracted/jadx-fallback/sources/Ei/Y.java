package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3424b;

    public /* synthetic */ Y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3423a = r2
            r0.f3424b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f3423a
            switch(r0) {
                case 0: goto L2a;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f3424b
            yi.y$a r1 = (p503yi.C6951y.a) r1
            Ei.e r1 = r1.b()
            java.util.ArrayList r1 = p503yi.p0.d(r1)
            return r1
        L12:
            java.lang.Object r1 = r1.f3424b
            Hi.H r1 = (Hi.H) r1
            Hi.N r0 = r1.f6388c
            r0.L0()
            ai.t r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            Hi.r r0 = (Hi.r) r0
            dj.c r1 = r1.f6389d
            java.util.ArrayList r1 = Ei.N.g(r0, r1)
            return r1
        L2a:
            java.lang.Object r1 = r1.f3424b
            Ei.Z r1 = (Ei.Z) r1
            oi.l<vj.g, T extends nj.l> r0 = r1.f3428b
            vj.g r1 = r1.f3429c
            java.lang.Object r1 = r0.invoke(r1)
            nj.l r1 = (p288nj.l) r1
            return r1
    }
}
