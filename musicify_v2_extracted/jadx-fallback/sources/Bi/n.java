package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f1468b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1467a = r2
            r0.f1468b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f1467a
            switch(r0) {
                case 0: goto L64;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f1468b
            Ei.X r3 = (Ei.X) r3
            return r3
        La:
            java.lang.Object r3 = r3.f1468b
            Ri.v r3 = (Ri.C2042v) r3
            Ui.g r3 = r3.f18434o
            java.util.Collection r3 = r3.q()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r3.next()
            r2 = r1
            Ui.n r2 = (Ui.n) r2
            boolean r2 = r2.C()
            if (r2 == 0) goto L1f
            r0.add(r1)
            goto L1f
        L36:
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            int r3 = p042bi.G.n(r3)
            r1 = 16
            if (r3 >= r1) goto L45
            r3 = r1
        L45:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r3)
            java.util.Iterator r3 = r0.iterator()
        L4e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.next()
            r2 = r0
            Ui.n r2 = (Ui.n) r2
            dj.f r2 = r2.getName()
            r1.put(r2, r0)
            goto L4e
        L63:
            return r1
        L64:
            java.lang.Object r3 = r3.f1468b
            Bi.p r3 = (Bi.p) r3
            dj.c r3 = Bi.p.a(r3)
            return r3
    }
}
