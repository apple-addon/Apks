package Ri;

/* JADX INFO: renamed from: Ri.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2025d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18375b;

    public /* synthetic */ C2025d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18374a = r2
            r0.f18375b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            int r0 = r6.f18374a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r6.f18375b
            sj.j r6 = (p388sj.j) r6
            java.util.List r6 = Ei.k0.g(r6)
            return r6
        Le:
            java.lang.Object r6 = r6.f18375b
            Ri.e r6 = (Ri.C2026e) r6
            Ri.z r0 = r6.f18378c
            r0.getClass()
            vi.l<java.lang.Object>[] r1 = Ri.z.f18447H
            r2 = 0
            r1 = r1[r2]
            tj.i r0 = r0.f18451k
            java.lang.Object r0 = D1.v.f(r0, r1)
            java.util.Map r0 = (java.util.Map) r0
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L33:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L51
            java.lang.Object r3 = r0.next()
            Wi.u r3 = (Wi.u) r3
            Qi.i r4 = r6.f18377b
            Qi.c r4 = r4.f15907a
            Ri.z r5 = r6.f18378c
            Wi.m r4 = r4.f15877d
            sj.t r3 = r4.a(r5, r3)
            if (r3 == 0) goto L33
            r1.add(r3)
            goto L33
        L51:
            Dj.d r6 = Cj.a.b(r1)
            nj.l[] r0 = new p288nj.l[r2]
            java.lang.Object[] r6 = r6.toArray(r0)
            nj.l[] r6 = (p288nj.l[]) r6
            return r6
    }
}
