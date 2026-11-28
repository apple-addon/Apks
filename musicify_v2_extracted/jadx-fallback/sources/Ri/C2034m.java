package Ri;

/* JADX INFO: renamed from: Ri.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2034m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18403b;

    public /* synthetic */ C2034m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18402a = r2
            r0.f18403b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f18402a
            switch(r0) {
                case 0: goto L9c;
                case 1: goto L40;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f18403b
            yi.p r4 = (p503yi.AbstractC6943p) r4
            Ei.b r0 = r4.r()
            java.util.List r0 = r0.getTypeParameters()
            java.lang.String r1 = "getTypeParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L27:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            Ei.g0 r2 = (Ei.g0) r2
            yi.f0 r3 = new yi.f0
            kotlin.jvm.internal.l.d(r2)
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L27
        L3f:
            return r1
        L40:
            java.lang.Object r4 = r4.f18403b
            qj.p r4 = (p348qj.p) r4
            qj.G r4 = r4.f74472j
            java.util.LinkedHashMap r4 = r4.f74391d
            java.util.Set r4 = r4.keySet()
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L59:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L78
            java.lang.Object r1 = r4.next()
            r2 = r1
            dj.b r2 = (p087dj.b) r2
            boolean r3 = r2.g()
            if (r3 != 0) goto L59
            java.util.Set<dj.b> r3 = p348qj.C6247j.f74435c
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L59
            r0.add(r1)
            goto L59
        L78:
            java.util.ArrayList r4 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r0, r1)
            r4.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L87:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r0.next()
            dj.b r1 = (p087dj.b) r1
            dj.f r1 = r1.f()
            r4.add(r1)
            goto L87
        L9b:
            return r4
        L9c:
            java.lang.Object r4 = r4.f18403b
            Ri.n r4 = (Ri.C2035n) r4
            java.util.List r4 = Ei.k0.g(r4)
            return r4
    }
}
