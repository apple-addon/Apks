package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f1456b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1455a = r2
            r0.f1456b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r6.f1456b
            int r6 = r6.f1455a
            switch(r6) {
                case 0: goto L4e;
                case 1: goto L3f;
                default: goto L9;
            }
        L9:
            yi.p r2 = (p503yi.AbstractC6943p) r2
            java.util.List r6 = r2.getParameters()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L1f
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1f
            goto L3a
        L1f:
            java.util.Iterator r6 = r6.iterator()
        L23:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r6.next()
            vi.k r2 = (p445vi.k) r2
            yi.e0 r2 = r2.getType()
            boolean r2 = p503yi.p0.h(r2)
            if (r2 == 0) goto L23
            r0 = r1
        L3a:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            return r6
        L3f:
            Ri.v r2 = (Ri.C2042v) r2
            Ui.g r6 = r2.f18434o
            java.util.Collection r6 = r6.t()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Set r6 = p042bi.v.R0(r6)
            return r6
        L4e:
            Bi.m r2 = (Bi.m) r2
            Hi.N r6 = r2.l()
            dj.c r3 = Bi.s.l
            Ei.P r6 = r6.o0(r3)
            Hi.N r3 = r2.l()
            dj.c r4 = Bi.s.f1489n
            Ei.P r3 = r3.o0(r4)
            Hi.N r4 = r2.l()
            dj.c r5 = Bi.s.f1490o
            Ei.P r4 = r4.o0(r5)
            Hi.N r2 = r2.l()
            dj.c r5 = Bi.s.f1488m
            Ei.P r2 = r2.o0(r5)
            r5 = 4
            Ei.P[] r5 = new Ei.P[r5]
            r5[r0] = r6
            r5[r1] = r3
            r6 = 2
            r5[r6] = r4
            r6 = 3
            r5[r6] = r2
            java.util.List r6 = java.util.Arrays.asList(r5)
            return r6
    }
}
