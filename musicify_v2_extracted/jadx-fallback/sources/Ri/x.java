package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18444b;

    public /* synthetic */ x(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18443a = r2
            r0.f18444b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f18443a
            switch(r0) {
                case 0: goto L35;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f18444b
            yi.y$a r4 = (p503yi.C6951y.a) r4
            r4.getClass()
            vi.l<java.lang.Object>[] r0 = p503yi.C6951y.a.f85801n
            r1 = 10
            r1 = r0[r1]
            yi.j0$a r1 = r4.f85808i
            java.lang.Object r1 = r1.invoke()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.Collection r1 = (java.util.Collection) r1
            r3 = 12
            r0 = r0[r3]
            yi.j0$a r4 = r4.f85810k
            java.lang.Object r4 = r4.invoke()
            kotlin.jvm.internal.l.f(r4, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r4 = p042bi.v.u0(r4, r1)
            return r4
        L35:
            java.lang.Object r4 = r4.f18444b
            Ri.z r4 = (Ri.z) r4
            Ui.t r4 = r4.f18448g
            r4.getClass()
            bi.x r4 = p042bi.x.f36258a
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L4f:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L63
            java.lang.Object r1 = r4.next()
            Ui.t r1 = (Ui.t) r1
            dj.c r1 = r1.c()
            r0.add(r1)
            goto L4f
        L63:
            return r0
    }
}
