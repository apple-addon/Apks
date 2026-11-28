package Ri;

/* JADX INFO: renamed from: Ri.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2036o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p288nj.m f18424c;

    public /* synthetic */ C2036o(java.lang.Object r1, p288nj.m r2, int r3) {
            r0 = this;
            r0.f18422a = r3
            r0.f18423b = r1
            r0.f18424c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f18422a
            switch(r0) {
                case 0: goto L1e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f18423b
            sj.q$b r0 = (sj.q.b) r0
            java.util.LinkedHashMap r0 = r0.f75761a
            java.util.Set r0 = r0.keySet()
            nj.m r2 = r2.f18424c
            sj.q r2 = (p388sj.q) r2
            java.util.Set r2 = r2.o()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.LinkedHashSet r2 = p042bi.L.u(r0, r2)
            return r2
        L1e:
            java.lang.Object r0 = r2.f18423b
            Qi.i r0 = (Qi.i) r0
            Qi.c r1 = r0.f15907a
            nj.m r2 = r2.f18424c
            Ri.v r2 = (Ri.C2042v) r2
            Ei.e r2 = r2.f18433n
            lj.d r1 = r1.f15895x
            java.util.ArrayList r2 = r1.c(r2, r0)
            java.util.Set r2 = p042bi.v.R0(r2)
            return r2
    }
}
