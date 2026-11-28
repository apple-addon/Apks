package p503yi;

/* JADX INFO: renamed from: yi.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6948v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.C6951y.a f85793a;

    public C6948v(p503yi.C6951y.a r1) {
            r0 = this;
            r0.<init>()
            r0.f85793a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            yi.y$a r4 = r4.f85793a
            Ei.e r4 = r4.b()
            nj.l r4 = r4.S()
            r0 = 0
            r1 = 3
            java.util.Collection r4 = nj.o.a.a(r4, r0, r1)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L1b:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r4.next()
            r3 = r2
            Ei.k r3 = (Ei.InterfaceC1078k) r3
            boolean r3 = p151gj.h.m(r3)
            if (r3 != 0) goto L1b
            r1.add(r2)
            goto L1b
        L32:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L3b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L66
            java.lang.Object r2 = r1.next()
            Ei.k r2 = (Ei.InterfaceC1078k) r2
            boolean r3 = r2 instanceof Ei.InterfaceC1072e
            if (r3 == 0) goto L4e
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            goto L4f
        L4e:
            r2 = r0
        L4f:
            if (r2 == 0) goto L56
            java.lang.Class r2 = p503yi.p0.k(r2)
            goto L57
        L56:
            r2 = r0
        L57:
            if (r2 == 0) goto L5f
            yi.y r3 = new yi.y
            r3.<init>(r2)
            goto L60
        L5f:
            r3 = r0
        L60:
            if (r3 == 0) goto L3b
            r4.add(r3)
            goto L3b
        L66:
            return r4
    }
}
