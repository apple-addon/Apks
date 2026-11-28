package Ni;

/* JADX INFO: renamed from: Ni.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1677c extends Ni.AbstractC1675a<Fi.b> {
    public static java.util.List k(p190ij.g r2) {
            boolean r0 = r2 instanceof p190ij.C5079b
            if (r0 == 0) goto L2a
            ij.b r2 = (p190ij.C5079b) r2
            T r2 = r2.f59905a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L13:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r2.next()
            ij.g r1 = (p190ij.g) r1
            java.util.List r1 = k(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            p042bi.s.D(r1, r0)
            goto L13
        L29:
            return r0
        L2a:
            boolean r0 = r2 instanceof p190ij.j
            if (r0 == 0) goto L3b
            ij.j r2 = (p190ij.j) r2
            dj.f r2 = r2.f59908c
            java.lang.String r2 = r2.g()
            java.util.List r2 = Bd.c.l(r2)
            return r2
        L3b:
            bi.x r2 = p042bi.x.f36258a
            return r2
    }

    @Override // Ni.AbstractC1675a
    public final java.util.ArrayList a(java.lang.Object r4, boolean r5) {
            r3 = this;
            Fi.b r4 = (Fi.b) r4
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r4, r3)
            java.util.Map r3 = r4.a()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L18:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            dj.f r1 = (p087dj.f) r1
            java.lang.Object r0 = r0.getValue()
            ij.g r0 = (p190ij.g) r0
            if (r5 == 0) goto L3e
            dj.f r2 = Ni.B.f13454b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L3b
            goto L3e
        L3b:
            bi.x r0 = p042bi.x.f36258a
            goto L42
        L3e:
            java.util.List r0 = k(r0)
        L42:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            p042bi.s.D(r0, r4)
            goto L18
        L48:
            return r4
    }

    @Override // Ni.AbstractC1675a
    public final p087dj.c d(Fi.b r1) {
            r0 = this;
            Fi.b r1 = (Fi.b) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            dj.c r0 = r1.c()
            return r0
    }

    @Override // Ni.AbstractC1675a
    public final Ei.InterfaceC1072e e(java.lang.Object r1) {
            r0 = this;
            Fi.b r1 = (Fi.b) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Ei.e r0 = p232kj.d.d(r1)
            kotlin.jvm.internal.l.d(r0)
            return r0
    }

    @Override // Ni.AbstractC1675a
    public final java.lang.Iterable<Fi.b> f(Fi.b r1) {
            r0 = this;
            Fi.b r1 = (Fi.b) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Ei.e r0 = p232kj.d.d(r1)
            if (r0 == 0) goto L14
            Fi.g r0 = r0.getAnnotations()
            if (r0 == 0) goto L14
            return r0
        L14:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }
}
