package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends p288nj.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p288nj.l f66127b;

    public h(p288nj.l r2) {
            r1 = this;
            java.lang.String r0 = "workerScope"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f66127b = r2
            return
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r0 = this;
            nj.l r0 = r0.f66127b
            java.util.Set r0 = r0.a()
            return r0
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r0 = this;
            nj.l r0 = r0.f66127b
            java.util.Set r0 = r0.c()
            return r0
    }

    @Override // p288nj.m, p288nj.o
    public final java.util.Collection d(p288nj.d r3, p308oi.l r4) {
            r2 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = p288nj.d.l
            int r1 = r3.f66117b
            r0 = r0 & r1
            if (r0 != 0) goto Le
            r3 = 0
            goto L16
        Le:
            nj.d r1 = new nj.d
            java.util.List<nj.c> r3 = r3.f66116a
            r1.<init>(r0, r3)
            r3 = r1
        L16:
            if (r3 != 0) goto L1b
            bi.x r2 = p042bi.x.f36258a
            goto L3f
        L1b:
            nj.l r2 = r2.f66127b
            java.util.Collection r2 = r2.d(r3, r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L2c:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L3e
            java.lang.Object r4 = r2.next()
            boolean r0 = r4 instanceof Ei.InterfaceC1076i
            if (r0 == 0) goto L2c
            r3.add(r4)
            goto L2c
        L3e:
            r2 = r3
        L3f:
            java.util.Collection r2 = (java.util.Collection) r2
            return r2
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r0 = this;
            nj.l r0 = r0.f66127b
            java.util.Set r0 = r0.e()
            return r0
    }

    @Override // p288nj.m, p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            nj.l r1 = r1.f66127b
            Ei.h r1 = r1.g(r2, r3)
            r2 = 0
            if (r1 == 0) goto L26
            boolean r3 = r1 instanceof Ei.InterfaceC1072e
            if (r3 == 0) goto L1b
            r3 = r1
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            goto L1c
        L1b:
            r3 = r2
        L1c:
            if (r3 == 0) goto L1f
            return r3
        L1f:
            boolean r3 = r1 instanceof Ei.f0
            if (r3 == 0) goto L26
            Ei.f0 r1 = (Ei.f0) r1
            return r1
        L26:
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Classes from "
            r0.<init>(r1)
            nj.l r2 = r2.f66127b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
