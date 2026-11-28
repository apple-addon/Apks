package Oi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f15185b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f15184a = r2
            r0.f15185b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            java.lang.Object r0 = r4.f15185b
            int r4 = r4.f15184a
            switch(r4) {
                case 0: goto L34;
                default: goto L7;
            }
        L7:
            yi.y r0 = (p503yi.C6951y) r0
            java.util.Collection r4 = r0.n()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r4, r2)
            r1.<init>(r2)
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r4.next()
            Ei.j r2 = (Ei.InterfaceC1077j) r2
            yi.H r3 = new yi.H
            r3.<init>(r0, r2)
            r1.add(r3)
            goto L1e
        L33:
            return r1
        L34:
            Oi.m r0 = (Oi.m) r0
            Ui.b r4 = r0.f15168d
            boolean r0 = r4 instanceof Ui.e
            r1 = 0
            if (r0 == 0) goto L4a
            java.lang.Object r0 = Oi.f.f15175a
            Ui.e r4 = (Ui.e) r4
            java.util.ArrayList r4 = r4.b()
            ij.b r4 = Oi.f.a(r4)
            goto L5a
        L4a:
            boolean r0 = r4 instanceof Ui.m
            if (r0 == 0) goto L59
            java.lang.Object r0 = Oi.f.f15175a
            java.util.List r4 = Bd.c.l(r4)
            ij.b r4 = Oi.f.a(r4)
            goto L5a
        L59:
            r4 = r1
        L5a:
            if (r4 == 0) goto L67
            dj.f r0 = Oi.d.f15171b
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r4)
            java.util.Map r1 = p042bi.G.o(r1)
        L67:
            if (r1 != 0) goto L6b
            bi.y r1 = p042bi.y.f36259a
        L6b:
            return r1
    }
}
